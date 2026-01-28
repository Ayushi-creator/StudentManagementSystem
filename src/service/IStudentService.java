package service;

import model.Student;
import exception.*;

public interface IStudentService {

    void addStudent(Student student) throws DuplicateStudentException,
            StorageFullException,
            InvalidInputException;

    Student[] viewAllStudents();

    Student searchStudentById(int id) throws StudentNotFoundException;

    void updateStudent(int id, Student updatedStudent) throws StudentNotFoundException,
            InvalidInputException, DuplicateStudentException;;

    void deleteStudent(int id) throws StudentNotFoundException;

    int getTotalStudents();

    boolean isStorageFull();
}
