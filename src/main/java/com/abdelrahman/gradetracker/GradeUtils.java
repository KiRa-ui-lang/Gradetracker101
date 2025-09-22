package com.abdelrahman.gradetracker;

public class GradeUtils {
    public static double percentToGPA(double percent) {
        if (percent >= 93) return 4.0; // simple mapping; adjust as needed
        if (percent >= 90) return 3.7;
        if (percent >= 87) return 3.3;
        if (percent >= 83) return 3.0;
        if (percent >= 80) return 2.7;
        if (percent >= 77) return 2.3;
        if (percent >= 73) return 2.0;
        if (percent >= 70) return 1.7;
        if (percent >= 67) return 1.3;
        if (percent >= 63) return 1.0;
        if (percent >= 60) return 0.7;
        return 0.0;
    }
}
