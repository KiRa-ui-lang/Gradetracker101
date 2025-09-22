package com.abdelrahman.gradetracker;

import java.util.*;


public class Course {
    private final String name;
    private final List<Assignment> assignments = new ArrayList<>();

    public Course(String name) {
        this.name = name;
    }

    public void addAssignment(Assignment a) {
        assignments.add(a);
    }

    public double coursePercent() {
        double totalWeight = assignments.stream()
                .mapToDouble(Assignment::getWeight)
                .sum();
        if (Math.abs(totalWeight - 1.0) > 1e-6)
            throw new IllegalArgumentException("Weights must sum to 1.0");

        return assignments.stream()
                .mapToDouble(Assignment::weightedScore).sum() * 100.0;
    }

    public String getName() {
        return name;
    }
}
