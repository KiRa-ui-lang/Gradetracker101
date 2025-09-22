package com.abdelrahman.gradetracker;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Course> courses = new ArrayList<>();
        while (true) {
            System.out.println("1) Add course 2) Add assignment 3) Show grades 4) Exit");
            String choice = sc.nextLine().trim();
            try {
                if ("1".equals(choice)) {
                    System.out.print("Course name: ");
                    courses.add(new Course(sc.nextLine().trim()));
                } else if ("2".equals(choice)) {
                    if (courses.isEmpty()) { System.out.println("Add a course first."); continue; }
                    for (int i=0;i<courses.size();i++) System.out.println(i+": "+courses.get(i).getName());
                    System.out.print("Course index: ");
                    int idx = Integer.parseInt(sc.nextLine().trim());
                    Course c = courses.get(idx);
                    System.out.print("Assignment name: "); String n = sc.nextLine().trim();
                    System.out.print("Points earned: "); double e = Double.parseDouble(sc.nextLine().trim());
                    System.out.print("Points possible: "); double p = Double.parseDouble(sc.nextLine().trim());
                    System.out.print("Weight (0-1; course total must sum to 1): "); double w = Double.parseDouble(sc.nextLine().trim());
                    c.addAssignment(new Assignment(n, e, p, w));
                } else if ("3".equals(choice)) {
                    double gpaSum = 0; int count = 0;
                    for (Course c : courses) {
                        double pct = c.coursePercent();
                        double gpa = GradeUtils.percentToGPA(pct);
                        System.out.printf(Locale.US, "%s: %.2f%% (GPA %.2f)\n", c.getName(), pct, gpa);
                        gpaSum += gpa; count++;
                    }
                    if (count > 0) System.out.printf(Locale.US, "Overall GPA: %.2f\n", gpaSum / count);
                } else if ("4".equals(choice)) break;
            } catch (Exception ex) { System.out.println("Error: "+ex.getMessage()); }
        }
    }
}
