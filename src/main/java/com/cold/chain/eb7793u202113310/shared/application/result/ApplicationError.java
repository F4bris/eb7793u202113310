package com.cold.chain.eb7793u202113310.shared.application.result;

public record ApplicationError(ApplicationErrorType type, String messageKey) {

    public static ApplicationError validation(String messageKey) {
        return new ApplicationError(ApplicationErrorType.VALIDATION, messageKey);
    }

    public static ApplicationError notFound(String messageKey) {
        return new ApplicationError(ApplicationErrorType.NOT_FOUND, messageKey);
    }

    public static ApplicationError conflict(String messageKey) {
        return new ApplicationError(ApplicationErrorType.CONFLICT, messageKey);
    }

    public static ApplicationError businessRuleViolation(String messageKey) {
        return new ApplicationError(ApplicationErrorType.BUSINESS_RULE_VIOLATION, messageKey);
    }

    public static ApplicationError unexpected(String messageKey) {
        return new ApplicationError(ApplicationErrorType.UNEXPECTED, messageKey);
    }
}
