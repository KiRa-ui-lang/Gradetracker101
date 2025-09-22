
package com.abdelrahman.gradetracker;

public class Assignment {
    private final String name;
    private final double earned;
    private final double possible;
    private final double weight; // 0.0-1.0 within a course

    public Assignment(String name, double earned, double possible, double weight) {
        if (possible <= 0) throw new IllegalArgumentException("Passible points must be > 0");
        if (weight < 0 || weight > 1) throw new IllegalArgumentException("Weight must be between [0,1]");
        this.name = name;
        this.earned = earned;
        this.possible = possible;
        this.weight = weight;
    }
    public double weightedScore() { return (earned / possible ) * weight; }
    public double getWeight() { return weight;  }
    public  String getName() { return name; }

}
