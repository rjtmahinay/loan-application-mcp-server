package com.rjtmahinay.mcp.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.util.Map;

@Component
public class CreditBureauServiceTools {

        private static final String CREDIT_BUREAU_BASE_URL = "https://credit-bureau-service-git-rjtmahinay-dev.apps.rm1.0a51.p1.openshiftapps.com";

        @Autowired
        private WebClient webClient;

        @Tool(name = "get_credit_score", description = "Get credit score for an individual using SSN and personal details")
        public String getCreditScore(String ssn, String firstName, String lastName, String dateOfBirth) {
                Map<String, String> creditRequest = Map.of(
                                "ssn", ssn,
                                "firstName", firstName,
                                "lastName", lastName,
                                "dateOfBirth", dateOfBirth);

                return webClient.post()
                                .uri(CREDIT_BUREAU_BASE_URL + "/api/credit/score")
                                .bodyValue(creditRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Credit score request for: "
                                                + creditRequest.toString())
                                .block();
        }

        @Tool(name = "get_credit_report", description = "Get detailed credit report for an individual")
        public String getCreditReport(String ssn, String firstName, String lastName) {
                Map<String, String> reportRequest = Map.of(
                                "ssn", ssn,
                                "firstName", firstName,
                                "lastName", lastName);

                return webClient.post()
                                .uri(CREDIT_BUREAU_BASE_URL + "/api/credit/report")
                                .bodyValue(reportRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Credit report request for: "
                                                + reportRequest.toString())
                                .block();
        }

        @Tool(name = "get_credit_history", description = "Get credit history for a specific account with optional time period")
        public String getCreditHistory(String accountNumber, Integer months) {
                String uri = CREDIT_BUREAU_BASE_URL + "/api/credit/history/" + accountNumber;
                if (months != null) {
                        uri += "?months=" + months;
                }

                return webClient.get()
                                .uri(uri)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Credit history for account: "
                                                + accountNumber + " (months: " + months + ")")
                                .block();
        }

        @Tool(name = "validate_identity", description = "Validate identity using personal information and address")
        public String validateIdentity(String ssn, String firstName, String lastName, String address) {
                Map<String, String> identityRequest = Map.of(
                                "ssn", ssn,
                                "firstName", firstName,
                                "lastName", lastName,
                                "address", address);

                return webClient.post()
                                .uri(CREDIT_BUREAU_BASE_URL + "/api/identity/validate")
                                .bodyValue(identityRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Identity validation for: "
                                                + identityRequest.toString())
                                .block();
        }

        @Tool(name = "check_fraud_alerts", description = "Check for fraud alerts associated with a Social Security Number")
        public String checkFraudAlerts(String ssn) {
                return webClient.get()
                                .uri(CREDIT_BUREAU_BASE_URL + "/api/fraud/alerts/" + ssn)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Fraud alerts check for SSN: " + ssn)
                                .block();
        }
}
