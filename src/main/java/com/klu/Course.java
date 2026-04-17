package com.klu;

import org.springframework.stereotype.Component;

@Component
public class Course {

    private int id = 101;
    private String course = "Spring Core";
    private String dateOfCompletion = "25-Jan-2026";

    @Override
    public String toString() {
        return "Course \n[Id = " + id + "\n" +
               "Course = " + course + "\n" +
               "DateOfCompletion = " + dateOfCompletion;
    }
}
