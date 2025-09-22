package com.abdelrahman.gradetracker;


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class GradeUtilsTest {
    @Test
    public void testPercentToGPA() {
        assertEquals(4.0, GradeUtils.percentToGPA(95), 1e-6);
        assertEquals(0.0, GradeUtils.percentToGPA(50), 1e-6);
    }
}