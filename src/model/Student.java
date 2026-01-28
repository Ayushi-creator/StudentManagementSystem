package model;

import constants.AppConstants;

public class Student extends Person {
    private int studentId;
    private String course;
    private double marks;

    public Student() {
        super();
        this.studentId = 0;
        this.course = "";
        this.marks = 0.0;
    }
    public Student(int studentId, String name, int age, String course, double marks) {
        super(name, age);
        setStudentId(studentId);
        setCourse(course);
        setMarks(marks);
    }
    public int getStudentId() {
        return studentId;
    }

    public String getCourse() {
        return course;
    }
    public double getMarks() {
        return marks;
    }
    public void setStudentId(int studentId) {
        if (studentId <= 0) {
            throw new IllegalArgumentException("Student ID must be a positive integer");
        }
        this.studentId = studentId;
    }
    public void setCourse(String course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }

        String trimmedCourse = course.trim();
        if (trimmedCourse.isEmpty()) {
            throw new IllegalArgumentException("Course cannot be empty");
        }

        if (!AppConstants.isValidCourse(trimmedCourse)) {
            throw new IllegalArgumentException(
                    "Invalid course. " + AppConstants.getValidCoursesString()
            );
        }

        this.course = trimmedCourse;
    }
    public void setMarks(double marks) {
        if (marks < AppConstants.MIN_MARKS) {
            throw new IllegalArgumentException(
                    "Marks cannot be less than " + AppConstants.MIN_MARKS
            );
        }

        if (marks > AppConstants.MAX_MARKS) {
            throw new IllegalArgumentException(
                    "Marks cannot exceed " + AppConstants.MAX_MARKS
            );
        }

        this.marks = marks;
    }
    public String getGrade() {
        if (marks >= 90) return "A+";
        else if (marks >= 80) return "A";
        else if (marks >= 70) return "B+";
        else if (marks >= 60) return "B";
        else if (marks >= 50) return "C";
        else if (marks >= 40) return "D";
        else return "F";
    }
    public boolean isPassed() {
        return marks >= 40.0;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Age: %d | Course: %s | Marks: %.2f | Grade: %s",
                studentId, getName(), getAge(), course, marks, getGrade());
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return studentId == student.studentId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(studentId);
    }
    public String getTableRow() {
        return String.format("| %-4d | %-20s | %-3d | %-20s | %-6.2f |",
                studentId,
                getName().length() > 20 ? getName().substring(0, 17) + "..." : getName(),
                getAge(),
                course.length() > 20 ? course.substring(0, 17) + "..." : course,
                marks);
    }




        }