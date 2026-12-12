package remediated;

import java.util.logging.Logger;

public class LoggerService {
    private static final Logger logger = Logger.getLogger(LoggerService.class.getName());

    // Remediated: Masks National ID and redacts sensitive income figures before logging
    public void logCitizenSubmission(String nationalId, double declaredIncome, String serviceType) {
        String maskedId = maskNationalId(nationalId);
        logger.info(String.format("Service: %s | Citizen Ref: %s | Declared Income: [REDACTED]",
                serviceType, maskedId));
    }

    private String maskNationalId(String nationalId) {
        if (nationalId == null || nationalId.isBlank()) {
            return "[MISSING]";
        }
        String trimmed = nationalId.trim();
        if (trimmed.length() <= 4) {
            return "****";
        }
        return "*".repeat(trimmed.length() - 4) + trimmed.substring(trimmed.length() - 4);
    }
}
