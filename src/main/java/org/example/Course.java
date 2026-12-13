package org.example;

import lombok.Getter;
import lombok.Setter;
import lombok.EqualsAndHashCode;
import util.Util;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an academic course
 */
@Getter
@Setter
@EqualsAndHashCode(of = "courseId")
public class Course {

    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;

    @Getter
    private static int nextId = 0;

    /**
     * Creates a course with an automatically generated ID
     * @param courseName the course name
     * @param credits the number of credits
     * @param department the course department
     */
    public Course(String courseName, double credits,
                  Department department) {

        this.courseId = String.format("C-%s-%02d",
                department.getDepartmentId(), nextId);

        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();

        nextId++;
    }

    /**
     * Updates the course name in title case
     * @param courseName the new course name
     */
    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    /**
     * Checks whether the total assignment weight equals 100
     * @return true if the total weight equals 100
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }

        return Math.abs(sum - 100) < 0.000001;
    }

    /**
     * Registers a student in the course
     * @param student the student to register
     * @return true if the registration succeeds
     */
    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);

        if (!student.getRegisteredCourses().contains(this)) {
            student.getRegisteredCourses().add(this);
        }

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        finalScores.add(null);

        return true;
    }

    /**
     * Calculates the weighted average of every student
     * @return an array containing the student averages
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double sum = 0;

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);

                if (score != null) {
                    sum += score * assignment.getWeight() / 100;
                }
            }

            averages[i] = (int) Math.round(sum);
        }

        return averages;
    }

    /**
     * Adds an assignment to the course
     * @param assignmentName the assignment name
     * @param weight the assignment weight
     * @return true after adding the assignment
     */
    public boolean addAssignment(String assignmentName,
                                 double weight) {

        Assignment assignment =
                new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);

        return true;
    }

    /**
     * Generates assignment scores and calculates final scores
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        finalScores.clear();

        for (int average : averages) {
            finalScores.add(average);
        }
    }

    /**
     * Displays assignment scores and student averages in a table
     */
    public void displayScores() {
        System.out.println("Course: " + courseName
                + "(" + courseId + ")");

        System.out.printf("%25s", "");

        for (Assignment assignment : assignments) {
            System.out.printf("%15s",
                    assignment.getAssignmentName());
        }

        System.out.printf("%15s%n", "Final Score");

        int[] averages = calcStudentsAverage();

        for (int i = 0; i < registeredStudents.size(); i++) {

            System.out.printf("%25s",
                    registeredStudents.get(i).getStudentName());

            for (Assignment assignment : assignments) {
                System.out.printf("%15s",
                        assignment.getScores().get(i));
            }

            System.out.printf("%15d%n", averages[i]);
        }

        System.out.printf("%25s", "Average");

        for (Assignment assignment : assignments) {
            System.out.printf("%15.0f",
                    assignment.calcAssignmentAvg());
        }

        System.out.println();
    }

    /**
     * Converts the course to a simplified string
     * @return the course ID, name, credits and department name
     */
    public String toSimplifiedString() {
        return courseId + " " + courseName + " "
                + credits + " " + department.getDepartmentName();
    }

    /**
     * Converts the course and its information to a string
     * @return the course information
     */
    @Override
    public String toString() {
        String result = "Course ID: " + courseId
                + "\nCourse Name: " + courseName
                + "\nCredits: " + credits
                + "\nDepartment: " + department.getDepartmentName()
                + "\nAssignments:\n";

        for (Assignment assignment : assignments) {
            result += assignment.toString() + "\n";
        }

        result += "Registered Students:\n";

        for (Student student : registeredStudents) {
            result += student.toSimplifiedString() + "\n";
        }

        result += "Assignment Weight Valid: "
                + isAssignmentWeightValid();

        return result;
    }
}