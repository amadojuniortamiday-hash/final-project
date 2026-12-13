package org.example;

import lombok.Getter;
import lombok.Setter;
import lombok.EqualsAndHashCode;
import util.Util;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a student and their registered courses
 */
@Getter
@Setter
@EqualsAndHashCode(of = "studentId")
public class Student {

    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;

    @Getter
    private static int nextId = 0;

    /**
     * Creates a student with an automatically generated ID
     *
     * @param studentName the student name
     * @param gender the student gender
     * @param address the student address
     * @param department the student department
     */
    public Student(String studentName, Gender gender,
                   Address address, Department department) {

        this.studentId = String.format("S%06d", nextId);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();

        nextId++;
    }

    /**
     * Updates the student name in title case
     * @param studentName the new student name
     */
    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     * Registers the student in a course
     * @param course the course to register
     * @return true if the registration succeeds
     */
    public boolean registerCourse(Course course) {
        if (course == null || registeredCourses.contains(course)) {
            return false;
        }

        return course.registerStudent(this);
    }

    /**
     * Removes the student from a registered course
     * @param course the course to drop
     * @return true if the course is successfully removed
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        int index = course.getRegisteredStudents().indexOf(this);

        registeredCourses.remove(course);

        if (index >= 0) {
            course.getRegisteredStudents().remove(index);

            for (Assignment assignment : course.getAssignments()) {
                assignment.getScores().remove(index);
            }

            course.getFinalScores().remove(index);
        }

        return true;
    }

    /**
     * Converts the student to a simplified string
     * @return the student ID, name and department name
     */
    public String toSimplifiedString() {
        return studentId + " " + studentName + " "
                + department.getDepartmentName();
    }

    /**
     * Converts the student and registered courses to a string
     * @return the student information
     */
    @Override
    public String toString() {
        String result = "Student ID: " + studentId
                + "\nStudent Name: " + studentName
                + "\nGender: " + gender
                + "\nAddress: " + address
                + "\nDepartment: " + department
                + "\nRegistered Courses:\n";

        for (Course course : registeredCourses) {
            result += course.toSimplifiedString() + "\n";
        }

        return result;
    }
}