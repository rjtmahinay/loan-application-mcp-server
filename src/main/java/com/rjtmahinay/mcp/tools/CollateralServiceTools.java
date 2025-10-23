package com.rjtmahinay.mcp.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;
import java.util.Map;

@Component
public class CollateralServiceTools {

        private static final String COLLATERAL_BASE_URL = "https://collateral-service-git-rjtmahinay-dev.apps.rm1.0a51.p1.openshiftapps.com";

        @Autowired
        private WebClient webClient;

        // ========== COLLATERAL MANAGEMENT ENDPOINTS ==========

        @Tool(name = "create_collateral", description = "Create a new collateral asset for a customer")
        public String createCollateral(String customerId, String accountId, String type, String description,
                        Double estimatedValue, String currency, String location, String legalDescription,
                        String ownershipDocuments) {
                Map<String, Object> collateralRequest = Map.of(
                                "customerId", customerId,
                                "accountId", accountId != null ? accountId : "",
                                "type", type,
                                "description", description,
                                "estimatedValue", estimatedValue,
                                "currency", currency != null ? currency : "USD",
                                "location", location != null ? location : "",
                                "legalDescription", legalDescription != null ? legalDescription : "",
                                "ownershipDocuments", ownershipDocuments != null ? ownershipDocuments : "");

                return webClient.post()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/collaterals")
                                .bodyValue(collateralRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Collateral creation for: "
                                                + collateralRequest.toString())
                                .block();
        }

        @Tool(name = "create_collateral_with_validation", description = "Create a new collateral with additional validation")
        public String createCollateralWithValidation(String customerId, String accountId, String type,
                        String description, Double estimatedValue, String currency, String location,
                        String legalDescription, String ownershipDocuments) {
                Map<String, Object> collateralRequest = Map.of(
                                "customerId", customerId,
                                "accountId", accountId != null ? accountId : "",
                                "type", type,
                                "description", description,
                                "estimatedValue", estimatedValue,
                                "currency", currency != null ? currency : "USD",
                                "location", location != null ? location : "",
                                "legalDescription", legalDescription != null ? legalDescription : "",
                                "ownershipDocuments", ownershipDocuments != null ? ownershipDocuments : "");

                return webClient.post()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/collaterals/create-with-validation")
                                .bodyValue(collateralRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Validated collateral creation for: "
                                                + collateralRequest.toString())
                                .block();
        }

        @Tool(name = "get_collateral", description = "Retrieve collateral information by collateral ID")
        public String getCollateral(String collateralId) {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/collaterals/" + collateralId)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Collateral ID: " + collateralId)
                                .block();
        }

        @Tool(name = "update_collateral", description = "Update collateral information")
        public String updateCollateral(String collateralId, String description, Double estimatedValue,
                        Double marketValue, String status, String location, String riskRating) {
                Map<String, Object> updateRequest = Map.of(
                                "description", description != null ? description : "",
                                "estimatedValue", estimatedValue != null ? estimatedValue : 0.0,
                                "marketValue", marketValue != null ? marketValue : 0.0,
                                "status", status != null ? status : "",
                                "location", location != null ? location : "",
                                "riskRating", riskRating != null ? riskRating : "");

                return webClient.put()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/collaterals/" + collateralId)
                                .bodyValue(updateRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Collateral update for: "
                                                + collateralId)
                                .block();
        }

        @Tool(name = "delete_collateral", description = "Delete a collateral")
        public String deleteCollateral(String collateralId) {
                return webClient.delete()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/collaterals/" + collateralId)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Collateral deletion for: "
                                                + collateralId)
                                .block();
        }

        @Tool(name = "update_collateral_value", description = "Update the market value of collateral")
        public String updateCollateralValue(String collateralId, Double marketValue) {
                Map<String, Object> updateRequest = Map.of("marketValue", marketValue);

                return webClient.patch()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/collaterals/" + collateralId + "/value")
                                .bodyValue(updateRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Value update for collateral: "
                                                + collateralId + " to " + marketValue)
                                .block();
        }

        @Tool(name = "get_collateral_types", description = "Get all available collateral types")
        public String getCollateralTypes() {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/collaterals/types")
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Collateral types request")
                                .block();
        }

        @Tool(name = "get_collateral_statuses", description = "Get all available collateral statuses")
        public String getCollateralStatuses() {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/collaterals/statuses")
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Collateral statuses request")
                                .block();
        }

        @Tool(name = "get_collaterals_by_status", description = "Get collaterals by status")
        public String getCollateralsByStatus(String status) {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/collaterals/status/" + status)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Collaterals by status: " + status)
                                .block();
        }

        @Tool(name = "get_encumbered_collaterals", description = "Get all collaterals that have encumbrances")
        public String getEncumberedCollaterals() {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/collaterals/encumbered")
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Encumbered collaterals request")
                                .block();
        }

        @Tool(name = "get_collaterals_by_customer", description = "Get all collaterals belonging to a specific customer")
        public String getCollateralsByCustomer(String customerId) {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/collaterals/customer/" + customerId)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Collaterals for customer: "
                                                + customerId)
                                .block();
        }

        @Tool(name = "get_available_collaterals", description = "Get available collaterals for a customer with optional minimum value filter")
        public String getAvailableCollaterals(String customerId, Double minValue) {
                String uri = COLLATERAL_BASE_URL + "/api/v1/collaterals/customer/" + customerId + "/available";
                if (minValue != null && minValue > 0) {
                        uri += "?minValue=" + minValue;
                }

                return webClient.get()
                                .uri(uri)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Available collaterals for customer: "
                                                + customerId)
                                .block();
        }

        @Tool(name = "get_collaterals_by_account", description = "Get collaterals by account ID")
        public String getCollateralsByAccount(String accountId) {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/collaterals/account/" + accountId)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Collaterals for account: " + accountId)
                                .block();
        }

        // ========== ENCUMBRANCE MANAGEMENT ENDPOINTS ==========

        @Tool(name = "create_encumbrance", description = "Create a new encumbrance on a collateral asset")
        public String createEncumbrance(String collateralId, String loanId, String customerId, Double amount,
                        String currency, String type, String description, String effectiveDate, String expiryDate,
                        Integer priority, String legalReference) {
                Map<String, Object> encumbranceRequest = Map.ofEntries(
                                Map.entry("collateralId", collateralId),
                                Map.entry("loanId", loanId != null ? loanId : ""),
                                Map.entry("customerId", customerId),
                                Map.entry("amount", amount),
                                Map.entry("currency", currency != null ? currency : "USD"),
                                Map.entry("type", type),
                                Map.entry("description", description != null ? description : ""),
                                Map.entry("effectiveDate", effectiveDate != null ? effectiveDate : ""),
                                Map.entry("expiryDate", expiryDate != null ? expiryDate : ""),
                                Map.entry("priority", priority != null ? priority : 1),
                                Map.entry("legalReference", legalReference != null ? legalReference : ""));

                return webClient.post()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/encumbrances")
                                .bodyValue(encumbranceRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Encumbrance creation for: "
                                                + encumbranceRequest.toString())
                                .block();
        }

        @Tool(name = "get_encumbrance", description = "Get encumbrance by ID")
        public String getEncumbrance(String encumbranceId) {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/encumbrances/" + encumbranceId)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Encumbrance ID: " + encumbranceId)
                                .block();
        }

        @Tool(name = "update_encumbrance", description = "Update encumbrance information")
        public String updateEncumbrance(String encumbranceId, String collateralId, String loanId, String customerId,
                        Double amount, String currency, String type, String status, String description) {
                Map<String, Object> updateRequest = Map.of(
                                "collateralId", collateralId != null ? collateralId : "",
                                "loanId", loanId != null ? loanId : "",
                                "customerId", customerId != null ? customerId : "",
                                "amount", amount != null ? amount : 0.0,
                                "currency", currency != null ? currency : "USD",
                                "type", type != null ? type : "",
                                "status", status != null ? status : "",
                                "description", description != null ? description : "");

                return webClient.put()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/encumbrances/" + encumbranceId)
                                .bodyValue(updateRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Encumbrance update for: "
                                                + encumbranceId)
                                .block();
        }

        @Tool(name = "delete_encumbrance", description = "Delete an encumbrance")
        public String deleteEncumbrance(String encumbranceId) {
                return webClient.delete()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/encumbrances/" + encumbranceId)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Encumbrance deletion for: "
                                                + encumbranceId)
                                .block();
        }

        @Tool(name = "release_encumbrance", description = "Release an encumbrance")
        public String releaseEncumbrance(String encumbranceId, String releasedBy) {
                Map<String, String> releaseRequest = Map.of("releasedBy", releasedBy);

                return webClient.patch()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/encumbrances/" + encumbranceId + "/release")
                                .bodyValue(releaseRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Encumbrance release for: "
                                                + encumbranceId)
                                .block();
        }

        @Tool(name = "partially_release_encumbrance", description = "Partially release an encumbrance")
        public String partiallyReleaseEncumbrance(String encumbranceId, Double releaseAmount, String releasedBy) {
                Map<String, Object> releaseRequest = Map.of(
                                "releaseAmount", releaseAmount,
                                "releasedBy", releasedBy);

                return webClient.patch()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/encumbrances/" + encumbranceId + "/partial-release")
                                .bodyValue(releaseRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Partial encumbrance release for: "
                                                + encumbranceId)
                                .block();
        }

        @Tool(name = "expire_encumbrances", description = "Expire all eligible encumbrances")
        public String expireEncumbrances() {
                return webClient.post()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/encumbrances/expire-encumbrances")
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Expire encumbrances request")
                                .block();
        }

        @Tool(name = "get_encumbrance_types", description = "Get all available encumbrance types")
        public String getEncumbranceTypes() {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/encumbrances/types")
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Encumbrance types request")
                                .block();
        }

        @Tool(name = "get_encumbrance_statuses", description = "Get all available encumbrance statuses")
        public String getEncumbranceStatuses() {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/encumbrances/statuses")
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Encumbrance statuses request")
                                .block();
        }

        @Tool(name = "get_encumbrances_by_status", description = "Get encumbrances by status")
        public String getEncumbrancesByStatus(String status) {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/encumbrances/status/" + status)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Encumbrances by status: " + status)
                                .block();
        }

        @Tool(name = "get_encumbrances_by_loan", description = "Get encumbrances by loan ID")
        public String getEncumbrancesByLoan(String loanId) {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/encumbrances/loan/" + loanId)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Encumbrances for loan: " + loanId)
                                .block();
        }

        @Tool(name = "get_expired_encumbrances", description = "Get all expired encumbrances")
        public String getExpiredEncumbrances() {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/encumbrances/expired")
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Expired encumbrances request")
                                .block();
        }

        @Tool(name = "get_encumbrances_by_customer", description = "Get encumbrances by customer ID")
        public String getEncumbrancesByCustomer(String customerId) {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/encumbrances/customer/" + customerId)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Encumbrances for customer: "
                                                + customerId)
                                .block();
        }

        @Tool(name = "get_encumbrances_by_collateral", description = "Get encumbrances by collateral ID")
        public String getEncumbrancesByCollateral(String collateralId) {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/encumbrances/collateral/" + collateralId)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Encumbrances for collateral: "
                                                + collateralId)
                                .block();
        }

        @Tool(name = "get_total_encumbered_amount", description = "Get total encumbered amount for a collateral")
        public String getTotalEncumberedAmount(String collateralId) {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/encumbrances/collateral/" + collateralId
                                                + "/total-amount")
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Total encumbered amount for collateral: "
                                                + collateralId)
                                .block();
        }

        @Tool(name = "get_active_encumbrances_by_collateral", description = "Get active encumbrances by collateral ID")
        public String getActiveEncumbrancesByCollateral(String collateralId) {
                return webClient.get()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/encumbrances/collateral/" + collateralId
                                                + "/active")
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Active encumbrances for collateral: "
                                                + collateralId)
                                .block();
        }

        // ========== AUTO LOAN VALUATION ENDPOINTS ==========

        @Tool(name = "appraise_vehicle", description = "Perform comprehensive appraisal of a vehicle based on VIN and other details")
        public String appraiseVehicle(String collateralId, String vin, Integer year, String make, String model,
                        String trim, Integer mileage, String condition, String zipCode) {
                Map<String, Object> appraisalRequest = Map.of(
                                "collateralId", collateralId != null ? collateralId : "",
                                "vin", vin,
                                "year", year,
                                "make", make,
                                "model", model,
                                "trim", trim != null ? trim : "",
                                "mileage", mileage,
                                "condition", condition != null ? condition : "GOOD",
                                "zipCode", zipCode);

                return webClient.post()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/auto-loan/valuation/vehicle/appraise")
                                .bodyValue(appraisalRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Vehicle appraisal for VIN: " + vin)
                                .block();
        }

        @Tool(name = "find_comparable_sales", description = "Find comparable vehicle sales for valuation purposes")
        public String findComparableSales(String collateralId, Integer year, String make, String model,
                        Integer mileage, String zipCode) {
                Map<String, Object> comparableRequest = Map.of(
                                "collateralId", collateralId != null ? collateralId : "",
                                "year", year,
                                "make", make,
                                "model", model,
                                "mileage", mileage,
                                "zipCode", zipCode);

                return webClient.post()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/auto-loan/valuation/vehicle/comparable-sales")
                                .bodyValue(comparableRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Comparable sales for: " + make + " "
                                                + model)
                                .block();
        }

        @Tool(name = "calculate_loan_to_value", description = "Calculate loan-to-value ratio for an auto loan")
        public String calculateLoanToValue(String collateralId, Double loanAmount, Double vehicleValue) {
                Map<String, Object> ltvRequest = Map.of(
                                "collateralId", collateralId != null ? collateralId : "",
                                "loanAmount", loanAmount,
                                "vehicleValue", vehicleValue);

                return webClient.post()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/auto-loan/valuation/loan-to-value/calculate")
                                .bodyValue(ltvRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. LTV calculation for loan: "
                                                + loanAmount + " vehicle: " + vehicleValue)
                                .block();
        }

        @Tool(name = "forecast_depreciation", description = "Forecast vehicle depreciation over time")
        public String forecastDepreciation(String collateralId, Integer year, String make, String model,
                        Double currentValue, Integer forecastMonths) {
                Map<String, Object> forecastRequest = Map.of(
                                "collateralId", collateralId != null ? collateralId : "",
                                "year", year,
                                "make", make,
                                "model", model,
                                "currentValue", currentValue,
                                "forecastMonths", forecastMonths);

                return webClient.post()
                                .uri(COLLATERAL_BASE_URL + "/api/v1/auto-loan/valuation/depreciation/forecast")
                                .bodyValue(forecastRequest)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Depreciation forecast for: " + make
                                                + " " + model)
                                .block();
        }

        @Tool(name = "get_vehicle_market_analysis", description = "Get vehicle market analysis for a specific make, model and year")
        public String getVehicleMarketAnalysis(String make, String model, Integer year, String zipCode) {
                String uri = COLLATERAL_BASE_URL + "/api/v1/auto-loan/valuation/vehicle/market-analysis" +
                                "?make=" + make + "&model=" + model + "&year=" + year + "&zipCode=" + zipCode;

                return webClient.get()
                                .uri(uri)
                                .retrieve()
                                .bodyToMono(String.class)
                                .onErrorReturn("Service temporarily unavailable. Market analysis for: " + make + " "
                                                + model + " " + year)
                                .block();
        }
}
