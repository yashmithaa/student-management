package com.lab.studentmanagement.controller;

import com.lab.studentmanagement.model.Student;
import com.lab.studentmanagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Web (MVC) controller – serves the home page and handles form submissions.
 */
@Controller
public class HomeController {

    private final StudentService studentService;

    public HomeController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * GET / – render the registration form and current student list.
     */
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("students", studentService.getAllStudents());
        return "index";
    }

    /**
     * POST /students – process form submission, then redirect to home (PRG pattern).
     */
    @PostMapping("/students")
    public String addStudent(@Valid @ModelAttribute("student") Student student,
                             BindingResult bindingResult,
                             Model model,
                             RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            // Re-render the page with validation errors
            model.addAttribute("students", studentService.getAllStudents());
            return "index";
        }

        try {
            studentService.addStudent(student);
            redirectAttributes.addFlashAttribute("successMessage",
                "Student '" + student.getName() + "' registered successfully!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }

        return "redirect:/";
    }
}
