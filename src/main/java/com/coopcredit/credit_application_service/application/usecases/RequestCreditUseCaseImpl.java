package com.coopcredit.credit_application_service.application.usecases;

import com.coopcredit.credit_application_service.domain.exception.BusinessException;
import com.coopcredit.credit_application_service.domain.exception.NotFoundException; // Crearemos esta excepción abajo
import com.coopcredit.credit_application_service.domain.model.Affiliate;
import com.coopcredit.credit_application_service.domain.model.CreditApplication;
import com.coopcredit.credit_application_service.domain.model.RiskEvaluation;
import com.coopcredit.credit_application_service.domain.ports.in.RequestCreditUseCase;
import com.coopcredit.credit_application_service.domain.ports.out.AffiliateRepositoryPort;
import com.coopcredit.credit_application_service.domain.ports.out.CreditApplicationRepositoryPort;
import com.coopcredit.credit_application_service.domain.ports.out.RiskCentralPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RequestCreditUseCaseImpl implements RequestCreditUseCase {

    private final AffiliateRepositoryPort affiliateRepositoryPort;
    private final CreditApplicationRepositoryPort creditApplicationRepositoryPort;
    private final RiskCentralPort riskCentralPort;

    @Override
    @Transactional
    public CreditApplication requestCredit(Long affiliateId, Double amount, Integer termInMonths) {

        // 1. Search Affiliate
        Affiliate affiliate = affiliateRepositoryPort.findById(affiliateId)
                .orElseThrow(() -> new NotFoundException("Affiliate not found with ID: " + affiliateId));

        // 2. Verify that it is ACTIVE (Req 1)
        if (!Boolean.TRUE.equals(affiliate.getIsActive())) {
            throw new BusinessException("Affiliate is not ACTIVE. Cannot request credit.");
        }

        // 3. Consult External Risk Service (Req 2.2)
        RiskEvaluation riskEvaluation = riskCentralPort.evaluateRisk(
                affiliate.getDocumentNumber(), amount, termInMonths
        );

        //4. Create the base request
        CreditApplication application = CreditApplication.builder()
                .affiliate(affiliate)
                .amount(amount)
                .termInMonths(termInMonths)
                .submissionDate(LocalDateTime.now())
                .riskEvaluation(riskEvaluation)
                .build();

        // 5. Apply Internal Approval Policies (Req 2.4 and 2.5)
        applyApprovalPolicies(application, affiliate, riskEvaluation);

        // 6. Save and return
        return creditApplicationRepositoryPort.save(application);
    }

    private void applyApprovalPolicies(CreditApplication app, Affiliate affiliate, RiskEvaluation risk) {
        // Policy A: Very low score (Example: < 500 is High Risk)
        if (risk.getScore() < 500) {
            app.setStatus("REJECTED");
            app.setRejectionReason("Risk Score too low (" + risk.getScore() + ")");
            return;
        }

        // Policy B: 50% Salary Rule (Simplified Example)
        // Estimated Installment = Amount / Term
        double estimatedQuota = app.getAmount() / app.getTermInMonths();
        if (estimatedQuota > (affiliate.getSalary() * 0.5)) {
            app.setStatus("REJECTED");
            app.setRejectionReason("Estimated quota exceeds 50% of monthly salary.");
            return;
        }

        // Si pasa todo
        app.setStatus("APPROVED");
    }
}