package com.example.bai7.controller;

import com.example.bai7.model.Employee;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class EmployeeController {

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("employee", new Employee());

        Map<String, String> depts = new LinkedHashMap<>();
        depts.put("IT", "CNTT");
        depts.put("HR", "Nhân sự");
        depts.put("SALES", "Kinh doanh");

        model.addAttribute("departments", depts);
        model.addAttribute("skills", List.of("Java", "C#", "Python"));

        return "add-employee";
    }

    @PostMapping("/add")
    public String submit(
            @Valid @ModelAttribute("employee") Employee employee,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            // load lại dữ liệu cho form
            model.addAttribute("departments", Map.of(
                    "IT", "CNTT",
                    "HR", "Nhân sự",
                    "SALES", "Kinh doanh"
            ));
            model.addAttribute("skills", List.of("Java", "C#", "Python"));
            return "add-employee";
        }

        model.addAttribute("emp", employee);
        return "result";
    }
}
