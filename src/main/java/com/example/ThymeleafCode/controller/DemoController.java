package com.example.ThymeleafCode.controller;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DemoController {

    @GetMapping("/Hello")
    public String print(Model theModel){

        theModel.addAttribute("theDate", java.time.LocalDateTime.now());

        return "helloWorld";
    }

    @RequestMapping("/showForm")
    public String showForm() {
        return "helloworld-form";
    }

    // need a controller method to process the HTML form
    @RequestMapping("/processForm")
    public String processForm() {
        return "helloworld";
    }

    @RequestMapping("/processFormII")
    public String print(HttpServletRequest request, Model theModel){

        String theName = request.getParameter("studentName");

        theName = theName.toUpperCase();

        String result = "YO! " + theName;

        theModel.addAttribute("message", result);

        return "helloworld";
    }

    @RequestMapping("/processFormIII")
    public String printI(@RequestParam("studentName") String theName, Model theModel){

        theName = theName.toUpperCase();

        String result = "My Friend Name is : " + theName;

        theModel.addAttribute("message", result);

        return "helloworld";
    }
}

