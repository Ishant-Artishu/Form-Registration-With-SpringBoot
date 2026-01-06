package com.example.ThymeleafCode.entity;

import java.util.List;

public class Student {

    private String Name;

    private String Roll_No;

    private String Country;

    private String language;

    private List<String> system;

    public Student() {
    }

    public Student(String name, String roll_No) {
        Name = name;
        Roll_No = roll_No;
    }

    public Student(String name, String roll_No, String country) {
        Name = name;
        Roll_No = roll_No;
        Country = country;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getRoll_No() {
        return Roll_No;
    }

    public void setRoll_No(String roll_No) {
        Roll_No = roll_No;
    }

    public String getCountry() {
        return Country;
    }

    public void setCountry(String country) {
        Country = country;
    }

    public Student(String name, String roll_No, String country, String language) {
        Name = name;
        Roll_No = roll_No;
        Country = country;
        this.language = language;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Student(String name, String roll_No, String country, String language, List<String> system) {
        Name = name;
        Roll_No = roll_No;
        Country = country;
        this.language = language;
        this.system = system;
    }

    // UPDATED GETTER: Returns a List
    public List<String> getSystem() {
        return system;
    }

    // UPDATED SETTER: Accepts a List
    public void setSystem(List<String> system) {
        this.system = system;
    }
}
