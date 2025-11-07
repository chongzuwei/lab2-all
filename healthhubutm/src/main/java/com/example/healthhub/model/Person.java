package com.example.healthhub.model;

import java.time.Year;

public class Person {
    private String name, gender;
    private int yob;
    private double height, weight;
    private String[] interests;

    public Person(String name, int yob, double height, double weight, String gender, String[] interests) {
        this.name = name;
        this.yob = yob;
        this.height = height;
        this.weight = weight;
        this.gender = gender;
        this.interests = interests;
    }

    public int getAge() {
        return Year.now().getValue() - yob;
    }

    public double getBmi() {
        return weight / (height * height);
    }

    public String getCategory() {
        double bmi = getBmi();
        if (bmi < 18.5) return "Underweight";
        else if (bmi < 24.9) return "Normal";
        else if (bmi < 29.9) return "Overweight";
        else return "Obese";
    }

    // Getters
    public String getName() { return name; }
    public String getGender() { return gender; }
    public String[] getInterests() { return interests; }
}
