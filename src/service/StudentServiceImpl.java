package service;

import model.Student;
import exception.*;
import constants.AppConstants;

public class StudentServiceImpl implements IStudentService {

    private Student[] students;
    private int currentSize;

    public StudentServiceImpl() {
        this.students = new Student[AppConstants.MAX_STUDENTS];
        this.currentSize = 0;
    }

    @Override
    public void addStudent(Student student) throws DuplicateStudentException, StorageFullException, InvalidInputException {
    if(isStorageFull()){
        throw new StorageFullException(AppConstants.MAX_STUDENTS);
    }
    if(isDuplicateId(student.getStudentId())){
        throw new DuplicateStudentException(student.getStudentId());
    }
    students[currentSize]=student;
    currentSize++;
        System.out.println("Student added successfully!");
        System.out.println("   Total students: " + currentSize + "/" + AppConstants.MAX_STUDENTS);


    }

    @Override
    public Student[] viewAllStudents() {
        Student[]activeStudents=new Student[currentSize];
        for (int i = 0; i < currentSize; i++) {
            activeStudents[i] = students[i];
        }
        return activeStudents;
    }

    @Override
    public Student searchStudentById(int id) throws StudentNotFoundException {
        for (int i = 0; i < currentSize; i++) {
            if (students[i].getStudentId() == id) {
                return students[i];
            }
        }
        throw new StudentNotFoundException(id);
    }

    @Override
    public void updateStudent(int id, Student updatedStudent) throws StudentNotFoundException, InvalidInputException,DuplicateStudentException {
        int index = findStudentIndex(id);

        if (index == -1) {
            throw new StudentNotFoundException(id);
        }

        if (updatedStudent.getStudentId() != id) {
            if (isDuplicateId(updatedStudent.getStudentId())) {
                throw new DuplicateStudentException(updatedStudent.getStudentId());
            }
        }

        students[index] = updatedStudent;

        System.out.println(" Student updated successfully!");
    }

    @Override
    public void deleteStudent(int id) throws StudentNotFoundException {
        int index = findStudentIndex(id);

        if (index == -1) {
            throw new StudentNotFoundException(id);
        }
        for (int i = index; i < currentSize - 1; i++) {
            students[i] = students[i + 1];
        }
        students[currentSize - 1] = null;

        currentSize--;

        System.out.println(" Student deleted successfully!");
        System.out.println(" Total students: " + currentSize + "/" + AppConstants.MAX_STUDENTS);
    }

    @Override
    public int getTotalStudents() {
        return currentSize;
    }

    @Override
    public boolean isStorageFull() {
        return currentSize >= AppConstants.MAX_STUDENTS;
    }
    private int findStudentIndex(int id) {
        for (int i = 0; i < currentSize; i++) {
            if (students[i].getStudentId() == id) {
                return i;
            }
        }

        return -1;
    }
    private boolean isDuplicateId(int id) {

        return findStudentIndex(id) != -1;
    }
    public void displayAllStudents() {

        if (currentSize == 0) {
            System.out.println("\n No students found in the system.");
            return;
        }

        System.out.println("\n" + "=".repeat(80));
        System.out.println(" STUDENT LIST (Total: " + currentSize + ")");
        System.out.println("=".repeat(80));

        System.out.println("ID        Name                 Age     Course           Marks");
        System.out.println("-".repeat(80));

        for (int i = 0; i < currentSize; i++) {

            Student s = students[i];

            System.out.println(
                    s.getStudentId() + "     " +
                            s.getName() + "     " +
                            s.getAge() + "     " +
                            s.getCourse() + "     " +
                            s.getMarks()
            );
        }

        System.out.println("=".repeat(80));
    }
    public void displayStudent(Student student) {

        System.out.println("\n" + "=".repeat(50));
        System.out.println(" STUDENT DETAILS");
        System.out.println("=".repeat(50));

        System.out.println("Student ID : " + student.getStudentId());
        System.out.println("Name       : " + student.getName());
        System.out.println("Age        : " + student.getAge());
        System.out.println("Course     : " + student.getCourse());
        System.out.println("Marks      : " + student.getMarks());

        System.out.println("=".repeat(50));
    }
}