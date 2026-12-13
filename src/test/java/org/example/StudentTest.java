package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StudentTest {

    private Student createStudent() {
        Department department = new Department("Science");

        Address address = new Address(
                100, "Main Street", "Montreal",
                Province.QC, "A1B2C3");

        return new Student("ethan collins",
                Gender.MALE, address, department);
    }

    @Test
    void testConstructor_studentName() {
        Student student = createStudent();

        String expected = "Ethan Collins";
        String result = student.getStudentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_automaticId() {
        int input = Student.getNextId();
        String expected = String.format("S%06d", input);

        Student student = createStudent();
        String result = student.getStudentId();

        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(input + 1,
                Student.getNextId());
    }

    void testConstructor_studentInformation() {
        Department department = new Department("Science");

        Address address = new Address(
                100, "Main Street", "Montreal",
                Province.QC, "A1B2C3");

        Student result = new Student(
                "Ethan Collins", Gender.MALE,
                address, department);

        Assertions.assertEquals(Gender.MALE,
                result.getGender());

        Assertions.assertEquals(address,
                result.getAddress());

        Assertions.assertEquals(department,
                result.getDepartment());
    }

    @Test
    void testConstructor_emptyCourses() {
        Student student = createStudent();

        int expected = 0;
        int result = student.getRegisteredCourses().size();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetStudentName_lowercase() {
        Student student = createStudent();

        String input = "lucas bennett";
        String expected = "Lucas Bennett";

        student.setStudentName(input);
        String result = student.getStudentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetStudentName_uppercase() {
        Student student = createStudent();

        String input = "LUCAS BENNETT";
        String expected = "Lucas Bennett";

        student.setStudentName(input);
        String result = student.getStudentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetStudentName_mixedCase() {
        Student student = createStudent();

        String input = "lUcAs bEnNeTt";
        String expected = "Lucas Bennett";

        student.setStudentName(input);
        String result = student.getStudentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testSetStudentName_emptyName() {
        Student student = createStudent();

        String input = "";
        String expected = "";

        student.setStudentName(input);
        String result = student.getStudentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testRegisterCourse_newCourse() {
        Student student = createStudent();

        Course course = new Course(
                "Programming", 3, student.getDepartment());

        course.addAssignment("Exam", 100);

        boolean expected = true;
        boolean result = student.registerCourse(course);

        Assertions.assertEquals(expected, result);

        Assertions.assertEquals(1,
                student.getRegisteredCourses().size());

        Assertions.assertEquals(1,
                course.getRegisteredStudents().size());

        Assertions.assertEquals(null,
                course.getAssignments().get(0)
                        .getScores().get(0));
    }

    @Test
    void testRegisterCourse_duplicateCourse() {
        Student student = createStudent();

        Course course = new Course(
                "Programming", 3, student.getDepartment());

        student.registerCourse(course);

        boolean expected = false;
        boolean result = student.registerCourse(course);

        Assertions.assertEquals(expected, result);

        Assertions.assertEquals(1,
                student.getRegisteredCourses().size());

        Assertions.assertEquals(1,
                course.getRegisteredStudents().size());
    }

    @Test
    void testRegisterCourse_nullCourse() {
        Student student = createStudent();

        Course input = null;
        boolean expected = false;
        boolean result = student.registerCourse(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testRegisterCourse_multipleCourses() {
        Student student = createStudent();

        Course course1 = new Course(
                "Programming", 3, student.getDepartment());

        Course course2 = new Course(
                "Mathematics", 3, student.getDepartment());

        student.registerCourse(course1);
        student.registerCourse(course2);

        int expected = 2;
        int result = student.getRegisteredCourses().size();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDropCourse_registeredCourse() {
        Student student = createStudent();

        Course course = new Course(
                "Programming", 3, student.getDepartment());

        student.registerCourse(course);

        boolean expected = true;
        boolean result = student.dropCourse(course);

        Assertions.assertEquals(expected, result);

        Assertions.assertEquals(0,
                student.getRegisteredCourses().size());

        Assertions.assertEquals(0,
                course.getRegisteredStudents().size());
    }

    @Test
    void testDropCourse_unregisteredCourse() {
        Student student = createStudent();

        Course course = new Course(
                "Programming", 3, student.getDepartment());

        boolean expected = false;
        boolean result = student.dropCourse(course);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDropCourse_duplicateDrop() {
        Student student = createStudent();

        Course course = new Course(
                "Programming", 3, student.getDepartment());

        student.registerCourse(course);
        student.dropCourse(course);

        boolean expected = false;
        boolean result = student.dropCourse(course);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testDropCourse_removeScores() {
        Student student1 = createStudent();
        Student student2 = createStudent();

        Course course = new Course(
                "Programming", 3, student1.getDepartment());

        course.addAssignment("Exam", 100);

        student1.registerCourse(course);
        student2.registerCourse(course);

        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(0).getScores().set(1, 90);

        course.getFinalScores().set(0, 80);
        course.getFinalScores().set(1, 90);

        student1.dropCourse(course);

        int expected = 90;

        int result = course.getAssignments()
                .get(0).getScores().get(0);

        Assertions.assertEquals(expected, result);

        Assertions.assertEquals(1,
                course.getRegisteredStudents().size());

        Assertions.assertEquals(student2,
                course.getRegisteredStudents().get(0));

        Assertions.assertEquals(Integer.valueOf(90),
                course.getFinalScores().get(0));
    }

    @Test
    void testToSimplifiedString_standardStudent() {
        Student student = createStudent();

        String expected = student.getStudentId()
                + " Ethan Collins Science";

        String result = student.toSimplifiedString();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToSimplifiedString_updatedName() {
        Student student = createStudent();

        student.setStudentName("Lucas Bennett");

        String expected = student.getStudentId()
                + " Lucas Bennett Science";

        String result = student.toSimplifiedString();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToSimplifiedString_updatedDepartment() {
        Student student = createStudent();

        student.setDepartment(new Department("Mathematics"));

        String expected = student.getStudentId()
                + " Ethan Collins Mathematics";

        String result = student.toSimplifiedString();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToString_studentInformation() {
        Student student = createStudent();

        String result = student.toString();
        boolean expected = true;

        Assertions.assertEquals(expected,
                result.contains(student.getStudentId()));

        Assertions.assertEquals(expected,
                result.contains("Ethan Collins"));

        Assertions.assertEquals(expected,
                result.contains("MALE"));

        Assertions.assertEquals(expected,
                result.contains("Science"));

        Assertions.assertEquals(expected,
                result.contains("Main Street"));
    }

    @Test
    void testToString_registeredCourse() {
        Student student = createStudent();

        Course course = new Course(
                "Programming", 3, student.getDepartment());

        student.registerCourse(course);

        boolean expected = true;

        boolean result = student.toString()
                .contains(course.toSimplifiedString());

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToString_droppedCourse() {
        Student student = createStudent();

        Course course = new Course(
                "Programming", 3, student.getDepartment());

        student.registerCourse(course);
        student.dropCourse(course);

        boolean expected = false;

        boolean result = student.toString()
                .contains(course.getCourseId());

        Assertions.assertEquals(expected, result);
    }
}