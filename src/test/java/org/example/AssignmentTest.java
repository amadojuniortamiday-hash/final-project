package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AssignmentTest {

    @Test
    void testConstructor_assignmentName() {
        String input = "Exam";
        String expected = "Exam";

        Assignment assignment = new Assignment(input, 30);
        String result = assignment.getAssignmentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_assignmentWeight() {
        double input = 30;
        double expected = 30;

        Assignment assignment = new Assignment("Exam", input);
        double result = assignment.getWeight();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_emptyScores() {
        Assignment assignment = new Assignment("Exam", 30);

        int expected = 0;
        int result = assignment.getScores().size();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testConstructor_automaticId() {
        int input = Assignment.getNextId();
        String expected = String.format("A%02d", input);

        Assignment assignment = new Assignment("Exam", 30);
        String result = assignment.getAssignmentId();

        Assertions.assertEquals(expected, result);
        Assertions.assertEquals(input + 1,
                Assignment.getNextId());
    }

    @Test
    void testCalcAssignmentAvg_multipleScores() {
        Assignment assignment = new Assignment("Exam", 30);

        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(100);

        double expected = 90;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_singleScore() {
        Assignment assignment = new Assignment("Exam", 30);

        assignment.getScores().add(75);

        double expected = 75;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_emptyList() {
        Assignment assignment = new Assignment("Exam", 30);

        double expected = 0;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_nullScore() {
        Assignment assignment = new Assignment("Exam", 30);

        assignment.getScores().add(80);
        assignment.getScores().add(null);
        assignment.getScores().add(100);

        double expected = 90;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testCalcAssignmentAvg_boundaryScores() {
        Assignment assignment = new Assignment("Exam", 30);

        assignment.getScores().add(0);
        assignment.getScores().add(100);

        double expected = 50;
        double result = assignment.calcAssignmentAvg();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGenerateRandomScore_emptyList() {
        Assignment assignment = new Assignment("Exam", 30);

        int expected = 0;

        assignment.generateRandomScore();

        int result = assignment.getScores().size();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGenerateRandomScore_singleScore() {
        Assignment assignment = new Assignment("Exam", 30);

        assignment.getScores().add(null);
        assignment.generateRandomScore();

        Integer score = assignment.getScores().get(0);

        boolean expected = true;
        boolean result = score != null
                && score >= 0 && score <= 100;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testGenerateRandomScore_validRange() {
        Assignment assignment = new Assignment("Exam", 30);

        for (int i = 0; i < 100; i++) {
            assignment.getScores().add(null);
        }

        assignment.generateRandomScore();

        boolean expected = true;

        for (Integer score : assignment.getScores()) {
            boolean result = score != null
                    && score >= 0 && score <= 100;

            Assertions.assertEquals(expected, result);
        }
    }

    @Test
    void testGenerateRandomScore_listSize() {
        Assignment assignment = new Assignment("Exam", 30);

        assignment.getScores().add(null);
        assignment.getScores().add(null);
        assignment.getScores().add(null);

        int expected = 3;

        assignment.generateRandomScore();

        int result = assignment.getScores().size();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToString_standardAssignment() {
        Assignment assignment = new Assignment("Exam", 30);

        String expected = String.format("%s Exam %.2f%%",
                assignment.getAssignmentId(), 30.0);

        String result = assignment.toString();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToString_decimalWeight() {
        Assignment assignment = new Assignment("Quiz", 12.5);

        String expected = String.format("%s Quiz %.2f%%",
                assignment.getAssignmentId(), 12.5);

        String result = assignment.toString();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testToString_updatedName() {
        Assignment assignment = new Assignment("Exam", 30);

        assignment.setAssignmentName("Final Exam");

        String expected = String.format("%s Final Exam %.2f%%",
                assignment.getAssignmentId(), 30.0);

        String result = assignment.toString();

        Assertions.assertEquals(expected, result);
    }
}