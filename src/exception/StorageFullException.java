package exception;

import constants.AppConstants;

public class StorageFullException extends Exception {

    private int maxCapacity;

    public StorageFullException() {
        super("Cannot add student. Storage is full (Maximum: " + AppConstants.MAX_STUDENTS + " students)");
        this.maxCapacity = AppConstants.MAX_STUDENTS;
    }
    public StorageFullException(int maxCapacity) {
        super("Cannot add student. Storage is full (Maximum: " + maxCapacity + " students)");
        this.maxCapacity = maxCapacity;
    }

    public StorageFullException(String message) {
        super(message);
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }
}