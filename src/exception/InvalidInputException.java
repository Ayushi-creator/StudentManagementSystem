package exception;

public class InvalidInputException extends Exception {

    private String fieldName;
    private String reason;

    public InvalidInputException(String fieldName, String reason) {
        super("Invalid " + fieldName + ": " + reason);
        this.fieldName = fieldName;
        this.reason = reason;
    }
    public InvalidInputException(String message) {
        super(message);
    }

    public String getFieldName() {
        return fieldName;
    }

    public String getReason() {
        return reason;
    }
}