package constants;
public final class AppConstants {

    public static final int MAX_STUDENTS = 50;

    public static final int MIN_AGE = 15;
    public static final int MAX_AGE = 100;
    public static final double MIN_MARKS = 0.0;
    public static final double MAX_MARKS = 100.0;
    public static final int MIN_NAME_LENGTH = 2;
    public static final int MAX_NAME_LENGTH = 50;

    public static final String[] VALID_COURSES = {
            "Java", "Python", "DSA", "Web Development",
            "Machine Learning", "Database Management",
            "Android Development", "Cloud Computing"
    };

    public static final String MENU_HEADER =
            "\n╔════════════════════════════════════════════╗\n" +
                    "║   STUDENT MANAGEMENT SYSTEM - MAIN MENU   ║\n" +
                    "╚════════════════════════════════════════════╝";

    public static final String MENU_OPTIONS =
            "\n1. Add Student" +
                    "\n2. View All Students" +
                    "\n3. Search Student by ID" +
                    "\n4. Update Student Details" +
                    "\n5. Delete Student" +
                    "\n6. Exit Application" +
                    "\n\nEnter your choice: ";

    public static final String SUCCESS_ADD = "✓ Student added successfully!";
    public static final String SUCCESS_UPDATE = "✓ Student updated successfully!";
    public static final String SUCCESS_DELETE = "✓ Student deleted successfully!";

    public static final String ERROR_STORAGE_FULL =
            "✗ Cannot add student. Storage is full (Maximum: " + MAX_STUDENTS + " students)";
    public static final String ERROR_STUDENT_NOT_FOUND = "✗ Student with ID %d not found!";
    public static final String ERROR_DUPLICATE_ID = "✗ Student with ID %d already exists!";
    public static final String ERROR_INVALID_CHOICE = "✗ Invalid choice! Please select from menu options.";
    public static final String ERROR_INVALID_INPUT = "✗ Invalid input! Please enter correct data type.";

    public static final String INFO_NO_STUDENTS = "ℹ No students found in the system.";
    public static final String INFO_EXIT = "Thank you for using Student Management System. Goodbye!";

    public static final String TABLE_SEPARATOR = "+------+----------------------+-----+----------------------+--------+";
    public static final String TABLE_HEADER =
            TABLE_SEPARATOR + "\n" +
                    "| ID   | Name                 | Age | Course               | Marks  |\n" +
                    TABLE_SEPARATOR;


    public static final String NAME_PATTERN = "^[a-zA-Z ]+$";

    public static boolean isValidCourse(String courseName) {
        if (courseName == null || courseName.isBlank()) return false;
        for (String course : VALID_COURSES) {
            if (course.equalsIgnoreCase(courseName.trim())) return true;
        }
        return false;
    }

    public static String getValidCoursesString() {
        return "Valid Courses: " + String.join(", ", VALID_COURSES);
    }

    private AppConstants() {
        throw new AssertionError("Cannot instantiate constants class");
    }
}
