package com.onclass.ms_bootcamp.domain.exception;

public enum ErrorCode {
    BOOTCAMP_ALREADY_EXISTS("SE_001", "Capability name already exists", 409),
    INVALID_CAPABILITIES_COUNT("SE_002", "A capability must have between 1 and 4 capabilities", 400),
    DUPLICATE_CAPABILITIES("SE_003", "Capabilities list cannot contain duplicate IDs", 400),
    ASSOCIATE_CAPABILITY_ERROR("SE004", "Error associating capabilities in capability service", 409),
    INTERNAL_SERVER_ERROR("SE005", "Unexpected internal server error", 500),
    VALIDATION_ERROR("SE_006", "Validation error", 400),
    CAPABILITY_SERVICE_UNAVAILABLE("SE007", "Capability service is currently unavailable", 503),
    INVALID_PAGINATION_PARAMS("SE008", "Page must be >= 0 and size must be > 0", 400),
    INVALID_SORT_PARAMS("SE009", "Invalid sortBy value(name, capabilityCount) or sortDirection(ASC, DESC)", 400),
    BOOTCAMP_NOT_FOUND("SE010", "Bootcamp no exists", 404),
    DELETE_CAPABILITIES_ERROR("SE011", "Error deleting capabilities in capability service", 409);


    private final String code;
    private final String message;
    private final int statusCode;

    ErrorCode(String code, String message, int statusCode) {
        this.code = code;
        this.message = message;
        this.statusCode = statusCode;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public int getStatusCode() {
        return statusCode;
    }
}