package exception;

public class DuplicateStudentException extends Exception {

    private int studentId;

    public DuplicateStudentException(int studentId) {
        super("Student with ID " + studentId + " already exists!");
        this.studentId = studentId;
    }

    public DuplicateStudentException(String message) {
        super(message);
    }

    public DuplicateStudentException(int studentId, String message) {
        super(message);
        this.studentId = studentId;
    }

    public int getStudentId() {
        return studentId;
    }
}
