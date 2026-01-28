package model;

import constants.AppConstants;

public class Person {

    private String name;
    private int age;

    public Person() {
        this.name = "";
        this.age = 0;
    }

    public Person(String name, int age) {
        setName(name);
        setAge(age);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }

        String trimmedName = name.trim();
        if (trimmedName.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (trimmedName.length() < AppConstants.MIN_NAME_LENGTH) {
            throw new IllegalArgumentException(
                    "Name must be at least " + AppConstants.MIN_NAME_LENGTH + " characters long"
            );
        }

        if (trimmedName.length() > AppConstants.MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(
                    "Name cannot exceed " + AppConstants.MAX_NAME_LENGTH + " characters"
            );
        }

        if (!trimmedName.matches(AppConstants.NAME_PATTERN)) {
            throw new IllegalArgumentException(
                    "Name can only contain alphabets and spaces"
            );
        }

        this.name = trimmedName;
    }

    public void setAge(int age) {
        if (age < AppConstants.MIN_AGE) {
            throw new IllegalArgumentException(
                    "Age must be at least " + AppConstants.MIN_AGE + " years"
            );
        }

        if (age > AppConstants.MAX_AGE) {
            throw new IllegalArgumentException(
                    "Age cannot exceed " + AppConstants.MAX_AGE + " years"
            );
        }

        this.age = age;
    }

    @Override
    public String toString() {
        return String.format("Name: %s, Age: %d", name, age);
    }

    public void displayInfo() {
        System.out.println(toString());
    }
}
