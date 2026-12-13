package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CourseTest {

    private Course createCourse() {
        Department department = new Department("Science");

        return new Course(
                "computer programming", 3, department);
    }

    private Student createStudent(Department department) {
        Address address = new Address(
                100, "Main Street", "Montreal",
                Province.QC, "A1B2C3");

        return new Student("Ethan Collins",
                Gender.MALE, address, department);
    }

    @Test
    void testConstructor_courseName() {
        Course course = createCourse();

        String expected = "Computer Programming";
        String result = course.getCourseName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_automaticId() {
        Department department = new Department("Science");

        int input = Course.getNextId();

        String expected = String.format("C-%s-%02d",
                department.getDepartmentId(), input);

        Course course = new Course(
                "Programming", 3, department);

        String result = course.getCourseId();

        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(input + 1, Course.getNextId());
    }

    @Test
    void testConstructor_courseInformation() {
        Department department = new Department("Science");

        Course course = new Course(
                "Programming", 3, department);

        double expected = 3;
        double result = course.getCredits();

        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(department,
                course.getDepartment());
    }

    @Test
    void testConstructor_emptyLists() {
        Course course = createCourse();

        int expected = 0;

        Assertions.assertEquals(expected,
                course.getAssignments().size());

        Assertions.assertEquals(expected,
                course.getRegisteredStudents().size());

        Assertions.assertEquals(expected,
                course.getFinalScores().size());
    }

    @Test
    void testSetCourseName_lowercase() {
        Course course = createCourse();

        String input = "web development";
        String expected = "Web Development";

        course.setCourseName(input);
        String result = course.getCourseName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetCourseName_uppercase() {
        Course course = createCourse();

        String input = "WEB DEVELOPMENT";
        String expected = "Web Development";

        course.setCourseName(input);
        String result = course.getCourseName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetCourseName_mixedCase() {
        Course course = createCourse();

        String input = "wEb dEvElOpMeNt";
        String expected = "Web Development";

        course.setCourseName(input);
        String result = course.getCourseName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetCourseName_emptyName() {
        Course course = createCourse();

        String input = "";
        String expected = "";

        course.setCourseName(input);
        String result = course.getCourseName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_equal100() {
        Course course = createCourse();

        course.addAssignment("Assignment", 40);
        course.addAssignment("Exam", 60);

        boolean expected = true;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_below100() {
        Course course = createCourse();

        course.addAssignment("Assignment", 40);
        course.addAssignment("Exam", 30);

        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_above100() {
        Course course = createCourse();

        course.addAssignment("Assignment", 60);
        course.addAssignment("Exam", 60);

        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_emptyList() {
        Course course = createCourse();

        boolean expected = false;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testIsAssignmentWeightValid_decimalWeights() {
        Course course = createCourse();

        course.addAssignment("Assignment1", 33.3);
        course.addAssignment("Assignment2", 33.3);
        course.addAssignment("Exam", 33.4);

        boolean expected = true;
        boolean result = course.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testRegisterStudent_newStudent() {
        Course course = createCourse();
        Student student = createStudent(course.getDepartment());

        boolean expected = true;
        boolean result = course.registerStudent(student);

        Assertions.assertEquals(expected, result);

        Assertions.assertEquals(1,
                course.getRegisteredStudents().size());

        Assertions.assertEquals(1,
                student.getRegisteredCourses().size());
    }

    @Test
    void testRegisterStudent_duplicateStudent() {
        Course course = createCourse();
        Student student = createStudent(course.getDepartment());

        course.registerStudent(student);

        boolean expected = false;
        boolean result = course.registerStudent(student);

        Assertions.assertEquals(expected, result);

        Assertions.assertEquals(1,
                course.getRegisteredStudents().size());
    }

    @Test
    void testRegisterStudent_nullStudent() {
        Course course = createCourse();

        Student input = null;
        boolean expected = false;
        boolean result = course.registerStudent(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testRegisterStudent_initializeScores() {
        Course course = createCourse();
        Student student = createStudent(course.getDepartment());

        course.addAssignment("Exam", 100);
        course.registerStudent(student);

        Integer expected = null;

        Integer result = course.getAssignments()
                .get(0).getScores().get(0);

        Assertions.assertEquals(expected, result);

        Assertions.assertEquals(expected,
                course.getFinalScores().get(0));
    }

    @Test
    void testCalcStudentsAverage_singleStudent() {
        Course course = createCourse();
        Student student = createStudent(course.getDepartment());

        course.addAssignment("Assignment", 40);
        course.addAssignment("Exam", 60);

        course.registerStudent(student);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);

        int[] expected = {86};
        int[] result = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage_multipleStudents() {
        Course course = createCourse();

        Student student1 = createStudent(course.getDepartment());
        Student student2 = createStudent(course.getDepartment());

        course.addAssignment("Assignment", 50);
        course.addAssignment("Exam", 50);

        course.registerStudent(student1);
        course.registerStudent(student2);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);

        course.getAssignments().get(0).getScores().set(1, 60);
        course.getAssignments().get(1).getScores().set(1, 80);

        int[] expected = {85, 70};
        int[] result = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage_rounding() {
        Course course = createCourse();
        Student student = createStudent(course.getDepartment());

        course.addAssignment("Assignment", 50);
        course.addAssignment("Exam", 50);

        course.registerStudent(student);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 81);

        int[] expected = {81};
        int[] result = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage_noStudents() {
        Course course = createCourse();

        int[] expected = {};
        int[] result = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testCalcStudentsAverage_nullScore() {
        Course course = createCourse();
        Student student = createStudent(course.getDepartment());

        course.addAssignment("Assignment", 50);
        course.addAssignment("Exam", 50);

        course.registerStudent(student);

        course.getAssignments().get(0).getScores().set(0, 80);

        int[] expected = {40};
        int[] result = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testAddAssignment_newAssignment() {
        Course course = createCourse();

        boolean expected = true;
        boolean result = course.addAssignment("Exam", 100);

        Assertions.assertEquals(expected, result);

        Assertions.assertEquals(1,
                course.getAssignments().size());
    }

    @Test
    void testAddAssignment_assignmentInformation() {
        Course course = createCourse();

        course.addAssignment("Exam", 50);

        Assignment assignment = course.getAssignments().get(0);

        String expected = "Exam";
        String result = assignment.getAssignmentName();

        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(50.0, assignment.getWeight());
    }

    @Test
    void testAddAssignment_existingStudents() {
        Course course = createCourse();

        Student student1 = createStudent(course.getDepartment());
        Student student2 = createStudent(course.getDepartment());

        course.registerStudent(student1);
        course.registerStudent(student2);

        course.addAssignment("Exam", 100);

        int expected = 2;

        int result = course.getAssignments()
                .get(0).getScores().size();

        Assertions.assertEquals(expected, result);

        Assertions.assertEquals(null,
                course.getAssignments().get(0)
                        .getScores().get(0));

        Assertions.assertEquals(null,
                course.getAssignments().get(0)
                        .getScores().get(1));
    }

    @Test
    void testAddAssignment_weightAbove100() {
        Course course = createCourse();

        course.addAssignment("Assignment", 100);

        boolean expected = true;
        boolean result = course.addAssignment("Exam", 50);

        Assertions.assertEquals(expected, result);

        Assertions.assertEquals(false,
                course.isAssignmentWeightValid());
    }

    @Test
    void testGenerateScores_noStudents() {
        Course course = createCourse();

        course.addAssignment("Exam", 100);
        course.generateScores();

        int expected = 0;
        int result = course.getFinalScores().size();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGenerateScores_validRange() {
        Course course = createCourse();
        Student student = createStudent(course.getDepartment());

        course.addAssignment("Exam", 100);
        course.registerStudent(student);

        course.generateScores();

        Integer score = course.getAssignments()
                .get(0).getScores().get(0);

        boolean expected = true;

        boolean result = score != null
                && score >= 0 && score <= 100;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGenerateScores_multipleStudents() {
        Course course = createCourse();

        Student student1 = createStudent(course.getDepartment());
        Student student2 = createStudent(course.getDepartment());

        course.addAssignment("Exam", 100);

        course.registerStudent(student1);
        course.registerStudent(student2);

        course.generateScores();

        int expected = 2;
        int result = course.getFinalScores().size();

        Assertions.assertEquals(expected, result);

        for (Integer score : course.getFinalScores()) {
            boolean valid = score != null
                    && score >= 0 && score <= 100;

            Assertions.assertEquals(true, valid);
        }
    }

    @Test
    void testGenerateScores_finalScore() {
        Course course = createCourse();
        Student student = createStudent(course.getDepartment());

        course.addAssignment("Assignment", 40);
        course.addAssignment("Exam", 60);

        course.registerStudent(student);
        course.generateScores();

        int score1 = course.getAssignments()
                .get(0).getScores().get(0);

        int score2 = course.getAssignments()
                .get(1).getScores().get(0);

        int expected = (int) Math.round(
                score1 * 40.0 / 100 + score2 * 60.0 / 100);

        int result = course.getFinalScores().get(0);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToSimplifiedString_standardCourse() {
        Course course = createCourse();

        String expected = course.getCourseId()
                + " Computer Programming 3.0 Science";

        String result = course.toSimplifiedString();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToSimplifiedString_updatedName() {
        Course course = createCourse();

        course.setCourseName("Web Development");

        String expected = course.getCourseId()
                + " Web Development 3.0 Science";

        String result = course.toSimplifiedString();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToSimplifiedString_updatedDepartment() {
        Course course = createCourse();

        course.setDepartment(new Department("Mathematics"));

        String expected = course.getCourseId()
                + " Computer Programming 3.0 Mathematics";

        String result = course.toSimplifiedString();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToString_courseInformation() {
        Course course = createCourse();

        String result = course.toString();
        boolean expected = true;

        Assertions.assertEquals(expected,
                result.contains(course.getCourseId()));

        Assertions.assertEquals(expected,
                result.contains("Computer Programming"));

        Assertions.assertEquals(expected,
                result.contains("3.0"));

        Assertions.assertEquals(expected,
                result.contains("Science"));
    }

    @Test
    void testToString_assignmentsAndStudents() {
        Course course = createCourse();
        Student student = createStudent(course.getDepartment());

        course.addAssignment("Exam", 100);
        course.registerStudent(student);

        String result = course.toString();
        boolean expected = true;

        Assertions.assertEquals(expected,
                result.contains("Exam"));

        Assertions.assertEquals(expected,
                result.contains(student.getStudentId()));

        Assertions.assertEquals(expected,
                result.contains(student.getStudentName()));
    }

    @Test
    void testToString_weightValidity() {
        Course course = createCourse();

        boolean expected = true;

        boolean result1 = course.toString()
                .contains("Assignment Weight Valid: false");

        Assertions.assertEquals(expected, result1);

        course.addAssignment("Exam", 100);

        boolean result2 = course.toString()
                .contains("Assignment Weight Valid: true");

        Assertions.assertEquals(expected, result2);
    }
}