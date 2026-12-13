package org.example;

import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
@Setter
public class Assignment {

    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;
    @Getter private static int nextId = 0;

    /**
     * Creates an assignment with an automatically generated ID
     * @param assignmentName the assignment name
     * @param weight the assignment weight
     */
    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();

        nextId++;
    }

    /**
     * Calculates the average of the available assignment scores
     * @return the average assignment score
     */
    public double calcAssignmentAvg() {
        double sum = 0;
        int count = 0;

        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return sum / count;
    }

    /**
     * Generates random scores for all registered students
     */
    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int number = random.nextInt(11);
            int score;

            if (number == 0) {
                score = random.nextInt(0, 60);
            } else if (number <= 2) {
                score = random.nextInt(60, 70);
            } else if (number <= 4) {
                score = random.nextInt(70, 80);
            } else if (number <= 8) {
                score = random.nextInt(80, 90);
            } else {
                score = random.nextInt(90, 101);
            }

            scores.set(i, score);
        }
    }

    /**
     * Converts the assignment to a string
     * @return the assignment ID, name and weight
     */
    @Override
    public String toString() {
        return String.format("%s %s %.2f%%",
                assignmentId, assignmentName, weight);
    }
}
