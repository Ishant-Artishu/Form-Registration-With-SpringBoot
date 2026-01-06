package com.example.ThymeleafCode.controller;


import com.example.ThymeleafCode.entity.Student;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class StudentController {

    @Value("${countries}")
    private List<String> countries;

    @Value("${languages}")
    private List<String> languages;

    @Value("${systems}")
    private List<String> systems;

    @GetMapping("/showStudentForm")
    public String showForm(Model theModel){

        //create the object
        Student theStudent = new Student();

        //Add student to the Object Model
        theModel.addAttribute("student", theStudent);

        theModel.addAttribute("countries", countries);

        theModel.addAttribute("languages", languages);

        theModel.addAttribute("systems", systems);

        return "student-form";
    }

    @PostMapping("/processStudentForm")
        public String processForm(@ModelAttribute("student") Student theStudent){

            //log the input data
            System.out.println("Student name is : "
                    + theStudent.getName()
                    + " :: " + "Student Roll_no is : "
                    + theStudent.getRoll_No()
                    + " :: " + "Nation: "
                    + theStudent.getCountry()
                    +" "+theStudent.getLanguage());

            return "student-confirmation";
        }
}
