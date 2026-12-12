package vulnerable;

import java.util.logging.Logger;

public class LoggerService {
    private static final Logger logger = Logger.getLogger(LoggerService.class.getName());

    // Flaw 6: Writes plaintext citizen National ID and income directly into server logs
    public void logCitizenSubmission(String nationalId, double declaredIncome, String serviceType) {
        logger.info("Service: " + serviceType
                + " | Citizen National ID: " + nationalId
                + " | Declared Income: RM " + declaredIncome);
    }
}
