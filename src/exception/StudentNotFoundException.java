package exception;

public class StudentNotFoundException extends Exception {

    private int studentId;

    public StudentNotFoundException(int studentId) {
        super("Student with ID " + studentId + " not found!");
        this.studentId = studentId;
    }

    public StudentNotFoundException(String message) {
        super(message);
    }

    public StudentNotFoundException(int studentId, String message) {
        super(message);
        this.studentId = studentId;
    }

    public int getStudentId() {
        return studentId;
    }
}
