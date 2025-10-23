package com.rjtmahinay.mcp.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.util.Map;

@Component
public class RiskEngineServiceTools {

        private static final String RISK_ENGINE_BASE_URL = "https://internal-risk-engine-service-git-rjtmahinay-dev.apps.rm1.0a51.p1.openshiftapps.com";

        @Autowired
        private WebClient webClient;

        @Tool(name = "assess_risk", description = "Assess risk for a loan application based on multiple factors")
        public String assessRisk(String loanId, Double loanAmount, Integer creditScore,
                        Double income, String loanPurpose, String employmentStatus) {
                Map<String, Object> riskRequest = Map.of(
                                "loanId", loanId,
                                "loanAmount", loanAmount,
                                "creditScore", creditScore,
                                "income", income,
                                "loanPurpose", loanPurpose,
                                "employmentStatus", employmentStatus);

                return webClient.post()
                                .uri(RISK_ENGINE_BASE_URL + "/api/risk/assess")
                                .bodyValue(riskRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Risk assessment for: "
                                                + riskRequest.toString())
                                .block();
        }

        @Tool(name = "calculate_risk_score", description = "Calculate risk score based on financial and employment data")
        public String calculateRiskScore(Double income, Integer creditScore, Double debtToIncomeRatio,
                        Integer yearsEmployed) {
                Map<String, Object> scoreRequest = Map.of(
                                "income", income,
                                "creditScore", creditScore,
                                "debtToIncomeRatio", debtToIncomeRatio,
                                "yearsEmployed", yearsEmployed);

                return webClient.post()
                                .uri(RISK_ENGINE_BASE_URL + "/api/risk/score")
                                .bodyValue(scoreRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Risk score calculation for: "
                                                + scoreRequest.toString())
                                .block();
        }

        @Tool(name = "analyze_fraud_risk", description = "Analyze potential fraud risk based on applicant information")
        public String analyzeFraudRisk(String ssn, String applicantName, String email,
                        String phoneNumber, String address) {
                Map<String, String> fraudRequest = Map.of(
                                "ssn", ssn,
                                "applicantName", applicantName,
                                "email", email,
                                "phoneNumber", phoneNumber,
                                "address", address);

                return webClient.post()
                                .uri(RISK_ENGINE_BASE_URL + "/api/fraud/analyze")
                                .bodyValue(fraudRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Fraud risk analysis for: "
                                                + fraudRequest.toString())
                                .block();
        }

        @Tool(name = "validate_employment", description = "Validate employment information and income")
        public String validateEmployment(String employerName, String position,
                        Double reportedIncome, String employerPhone) {
                Map<String, Object> employmentRequest = Map.of(
                                "employerName", employerName,
                                "position", position,
                                "reportedIncome", reportedIncome,
                                "employerPhone", employerPhone);

                return webClient.post()
                                .uri(RISK_ENGINE_BASE_URL + "/api/employment/validate")
                                .bodyValue(employmentRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Employment validation for: "
                                                + employmentRequest.toString())
                                .block();
        }

        @Tool(name = "get_compliance_check", description = "Check compliance requirements for loan type and jurisdiction")
        public String getComplianceCheck(String loanType, String state, Double loanAmount) {
                Map<String, Object> complianceRequest = Map.of(
                                "loanType", loanType,
                                "state", state,
                                "loanAmount", loanAmount);

                return webClient.post()
                                .uri(RISK_ENGINE_BASE_URL + "/api/compliance/check")
                                .bodyValue(complianceRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Compliance check for: "
                                                + complianceRequest.toString())
                                .block();
        }

        @Tool(name = "get_decision_recommendation", description = "Get automated decision recommendation for a loan application")
        public String getDecisionRecommendation(String loanId) {
                return webClient.get()
                                .uri(RISK_ENGINE_BASE_URL + "/api/decision/recommendation/" + loanId)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Decision recommendation for loan ID: "
                                                + loanId)
                                .block();
        }
}
