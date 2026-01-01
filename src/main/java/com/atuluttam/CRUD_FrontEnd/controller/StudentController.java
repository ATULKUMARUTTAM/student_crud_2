package com.atuluttam.CRUD_FrontEnd.controller;


import com.atuluttam.CRUD_FrontEnd.model.Student;
import com.atuluttam.CRUD_FrontEnd.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    // Home page - List all students
    @GetMapping("/")
    public String studentList(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        return "list"; // → src/main/resources/templates/list.html
    }

    // Show form to add new student
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student"; // → add-student.html
    }

    // Process adding new student
    @PostMapping("/add")
    public String addStudent(@Valid @ModelAttribute("student")  Student student,
                             BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "add-student"; // Return to form with validation errors
        }
        studentRepository.save(student);
        return "redirect:/";
    }

    // Show edit form for existing student
    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable("id") Long id, Model model) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid student Id: " + id));
        model.addAttribute("student", student);
        return "update-student"; // → update-student.html
    }

    // Process updating student
    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable("id") Long id,
                                @Valid @ModelAttribute("student") Student student,
                                BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "update-student"; // Return to form with errors
        }
        student.setId(id); // Ensure ID is preserved
        studentRepository.save(student);
        return "redirect:/";
    }

    // Delete student using POST (forms don't support DELETE)
    @PostMapping("/delete/{id}")
    public String deleteStudent(@PathVariable("id") Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid student Id: " + id));
        studentRepository.delete(student);
        return "redirect:/";
    }
}