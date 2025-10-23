package com.rjtmahinay.mcp.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.util.Map;

@Component
public class LoanServiceTools {

        private static final String LOAN_SERVICE_BASE_URL = "https://loan-service-git-rjtmahinay-dev.apps.rm1.0a51.p1.openshiftapps.com";

        @Autowired
        private WebClient webClient;

        // ====== CUSTOMER MANAGEMENT ENDPOINTS ======

        @Tool(name = "create_customer", description = "Create a new customer in the system with the provided information")
        public String createCustomer(String firstName, String lastName, String email, String phoneNumber,
                        String address, String dateOfBirth, String ssn, Double annualIncome, String employmentStatus) {
                Map<String, Object> customer = Map.of(
                                "firstName", firstName,
                                "lastName", lastName,
                                "email", email,
                                "phoneNumber", phoneNumber,
                                "address", address,
                                "dateOfBirth", dateOfBirth,
                                "ssn", ssn != null ? ssn : "",
                                "annualIncome", annualIncome != null ? annualIncome : 0.0,
                                "employmentStatus", employmentStatus != null ? employmentStatus : "EMPLOYED");

                return webClient.post()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/customers")
                                .bodyValue(customer)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Customer creation: "
                                                + customer.toString())
                                .block();
        }

        @Tool(name = "get_all_customers", description = "Retrieve a list of all customers in the system")
        public String getAllCustomers() {
                return webClient.get()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/customers")
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Failed to retrieve customers")
                                .block();
        }

        @Tool(name = "get_customer_by_id", description = "Retrieve a customer by their unique identifier")
        public String getCustomerById(Long customerId) {
                return webClient.get()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/customers/" + customerId)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Requested customer ID: " + customerId)
                                .block();
        }

        @Tool(name = "update_customer", description = "Update an existing customer with the provided information")
        public String updateCustomer(Long customerId, String firstName, String lastName, String email,
                        String phoneNumber, String address, String dateOfBirth, String ssn, Double annualIncome,
                        String employmentStatus) {
                Map<String, Object> customer = Map.of(
                                "firstName", firstName,
                                "lastName", lastName,
                                "email", email,
                                "phoneNumber", phoneNumber,
                                "address", address,
                                "dateOfBirth", dateOfBirth,
                                "ssn", ssn != null ? ssn : "",
                                "annualIncome", annualIncome != null ? annualIncome : 0.0,
                                "employmentStatus", employmentStatus != null ? employmentStatus : "EMPLOYED");

                return webClient.put()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/customers/" + customerId)
                                .bodyValue(customer)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Customer update for ID: " + customerId)
                                .block();
        }

        @Tool(name = "delete_customer", description = "Delete a customer from the system")
        public String deleteCustomer(Long customerId) {
                return webClient.delete()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/customers/" + customerId)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Customer deletion for ID: "
                                                + customerId)
                                .block();
        }

        @Tool(name = "search_customers_by_name", description = "Search for customers by first name or last name")
        public String searchCustomersByName(String name) {
                return webClient.get()
                                .uri(uriBuilder -> uriBuilder
                                                .path(LOAN_SERVICE_BASE_URL + "/api/v1/customers/search")
                                                .queryParam("name", name)
                                                .build())
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Customer search for name: " + name)
                                .block();
        }

        @Tool(name = "get_customer_by_email", description = "Retrieve a customer by their email address")
        public String getCustomerByEmail(String email) {
                return webClient.get()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/customers/email/" + email)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Customer search for email: " + email)
                                .block();
        }

        // ====== LOAN APPLICATION MANAGEMENT ENDPOINTS ======

        @Tool(name = "submit_loan_application", description = "Submit a new loan application for processing")
        public String submitLoanApplication(Long customerId, Double loanAmount, String loanType,
                        Integer loanTermMonths, String purpose, Integer creditScore, Double debtToIncomeRatio) {
                Map<String, Object> loanApplication = Map.of(
                                "customerId", customerId,
                                "loanAmount", loanAmount,
                                "loanType", loanType != null ? loanType : "PERSONAL",
                                "loanTermMonths", loanTermMonths != null ? loanTermMonths : 36,
                                "purpose", purpose,
                                "creditScore", creditScore != null ? creditScore : 0,
                                "debtToIncomeRatio", debtToIncomeRatio != null ? debtToIncomeRatio : 0.0);

                return webClient.post()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/loan-applications")
                                .bodyValue(loanApplication)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Loan application: "
                                                + loanApplication.toString())
                                .block();
        }

        @Tool(name = "get_all_loan_applications", description = "Retrieve all loan applications in the system")
        public String getAllLoanApplications() {
                return webClient.get()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/loan-applications")
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Failed to retrieve loan applications")
                                .block();
        }

        @Tool(name = "get_loan_application_by_id", description = "Retrieve a loan application by its unique identifier")
        public String getLoanApplicationById(Long loanId) {
                return webClient.get()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/loan-applications/" + loanId)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Requested loan ID: " + loanId)
                                .block();
        }

        @Tool(name = "get_loan_applications_by_status", description = "Retrieve all loan applications with a specific status")
        public String getLoanApplicationsByStatus(String status) {
                return webClient.get()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/loan-applications/status/" + status)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Status filter: " + status)
                                .block();
        }

        @Tool(name = "get_pending_loan_applications", description = "Retrieve all loan applications that are pending review")
        public String getPendingLoanApplications() {
                return webClient.get()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/loan-applications/pending")
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Failed to retrieve pending applications")
                                .block();
        }

        @Tool(name = "get_loan_applications_by_customer", description = "Retrieve all loan applications for a specific customer")
        public String getLoanApplicationsByCustomerId(Long customerId) {
                return webClient.get()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/loan-applications/customer/" + customerId)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Customer ID: " + customerId)
                                .block();
        }

        @Tool(name = "review_loan_application", description = "Start loan application review - changes status to under review")
        public String reviewLoanApplication(Long loanId) {
                return webClient.put()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/loan-applications/" + loanId + "/review")
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Review for loan ID: " + loanId)
                                .block();
        }

        @Tool(name = "approve_loan_application", description = "Approve a loan application with specified amount and interest rate")
        public String approveLoanApplication(Long loanId, Double approvedAmount, Double interestRate) {
                Map<String, Object> approvalRequest = Map.of(
                                "approvedAmount", approvedAmount,
                                "interestRate", interestRate);

                return webClient.put()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/loan-applications/" + loanId + "/approve")
                                .bodyValue(approvalRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Approval for loan ID: " + loanId)
                                .block();
        }

        @Tool(name = "reject_loan_application", description = "Reject a loan application with a specified reason")
        public String rejectLoanApplication(Long loanId, String rejectionReason) {
                Map<String, Object> rejectionRequest = Map.of("rejectionReason", rejectionReason);

                return webClient.put()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/loan-applications/" + loanId + "/reject")
                                .bodyValue(rejectionRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Rejection for loan ID: " + loanId)
                                .block();
        }

        @Tool(name = "disburse_loan", description = "Disburse an approved loan to the customer")
        public String disburseLoan(Long loanId) {
                return webClient.put()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/loan-applications/" + loanId + "/disburse")
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Disbursement for loan ID: " + loanId)
                                .block();
        }

        @Tool(name = "get_total_loan_value", description = "Retrieve the total value of all loan applications in the system")
        public String getTotalLoanValue() {
                return webClient.get()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/loan-applications/total-value")
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Failed to calculate total loan value")
                                .block();
        }

        @Tool(name = "get_total_loan_value_by_status", description = "Retrieve the total value of loan applications filtered by status")
        public String getTotalLoanValueByStatus(String status) {
                return webClient.get()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/v1/loan-applications/total-value/status/" + status)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Total value calculation for status: "
                                                + status)
                                .block();
        }

        // ====== LEGACY ENDPOINTS (backward compatibility) ======

        @Tool(name = "create_loan_application", description = "Legacy method - Create a new loan application with applicant details, loan amount, and purpose")
        public String createLoanApplication(String applicantName, String applicantEmail,
                        Double loanAmount, String loanPurpose, Double income, Integer creditScore) {
                Map<String, Object> loanApplication = Map.of(
                                "applicantName", applicantName,
                                "applicantEmail", applicantEmail,
                                "loanAmount", loanAmount,
                                "loanPurpose", loanPurpose,
                                "income", income,
                                "creditScore", creditScore != null ? creditScore : 0,
                                "status", "PENDING");

                return webClient.post()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/loans")
                                .bodyValue(loanApplication)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Loan application: "
                                                + loanApplication.toString())
                                .block();
        }

        @Tool(name = "get_loan_application", description = "Legacy method - Retrieve a loan application by ID")
        public String getLoanApplication(String loanId) {
                return webClient.get()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/loans/" + loanId)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Requested loan ID: " + loanId)
                                .block();
        }

        @Tool(name = "update_loan_status", description = "Legacy method - Update the status of a loan application")
        public String updateLoanStatus(String loanId, String status) {
                Map<String, String> statusUpdate = Map.of("status", status);

                return webClient.put()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/loans/" + loanId + "/status")
                                .bodyValue(statusUpdate)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Status update for loan " + loanId
                                                + " to " + status)
                                .block();
        }

        @Tool(name = "list_loan_applications", description = "Legacy method - List all loan applications with optional filtering")
        public String listLoanApplications(String status, String applicantEmail) {
                String uri = LOAN_SERVICE_BASE_URL + "/api/loans";
                if (status != null || applicantEmail != null) {
                        uri += "?";
                        if (status != null) {
                                uri += "status=" + status;
                        }
                        if (applicantEmail != null) {
                                uri += (status != null ? "&" : "") + "applicantEmail=" + applicantEmail;
                        }
                }

                return webClient.get()
                                .uri(uri)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Query parameters: status=" + status
                                                + ", applicantEmail=" + applicantEmail)
                                .block();
        }

        @Tool(name = "calculate_loan_eligibility", description = "Legacy method - Calculate loan eligibility based on income and requested amount")
        public String calculateLoanEligibility(Double income, Double requestedAmount, Integer creditScore) {
                Map<String, Object> eligibilityRequest = Map.of(
                                "income", income,
                                "requestedAmount", requestedAmount,
                                "creditScore", creditScore != null ? creditScore : 0);

                return webClient.post()
                                .uri(LOAN_SERVICE_BASE_URL + "/api/loans/eligibility")
                                .bodyValue(eligibilityRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Eligibility calculation for: "
                                                + eligibilityRequest.toString())
                                .block();
        }
}
