package com.example.bai7.model;

import jakarta.validation.constraints.*;
import java.util.List;

public class Employee {

    @NotBlank(message = "Tên không được để trống")
    @Size(min = 5, message = "Tên phải ít nhất 5 ký tự")
    private String name;

    @Min(value = 100, message = "Lương tối thiểu là 100")
    private double salary;

    @Email(message = "Email không đúng định dạng")
    private String email;

    private String gender;
    private String department;
    private List<String> skills;

    // GETTER & SETTER (BẮT BUỘC)
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }
}
