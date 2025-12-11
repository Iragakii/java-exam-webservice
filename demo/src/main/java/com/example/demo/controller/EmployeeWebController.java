package com.example.demo.controller;

import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Web Controller for Employee management UI.
 * Provides web pages to test the web services.
 */
@Controller
@RequestMapping("/employees")
public class EmployeeWebController {
    
    @Autowired
    private EmployeeService employeeService;
    
    /**
     * Display the employee management page.
     * @param model 
     * @return 
     */
    @GetMapping
    public String showEmployees(Model model) {
        List<Employee> employees = employeeService.getEmployees();
        model.addAttribute("employees", employees);
        model.addAttribute("employee", new Employee());
        return "employees";
    }
    
    /**
     * Handle form submission to add a new employee.
     * @param employee 
     * @param redirectAttributes 
     * @return 
     */
    @PostMapping("/add")
    public String addEmployee(@ModelAttribute Employee employee, RedirectAttributes redirectAttributes) {
        try {
            employeeService.addEmployee(employee);
            redirectAttributes.addFlashAttribute("successMessage", "Employee added successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error adding employee: " + e.getMessage());
        }
        return "redirect:/employees";
    }
    
    /**
     * Handle form submission to update an employee.
     * @param employee 
     * @param redirectAttributes 
     * @return 
     */
    @PostMapping("/update")
    public String updateEmployee(@ModelAttribute Employee employee, RedirectAttributes redirectAttributes) {
        try {
            employeeService.updateEmployee(employee);
            redirectAttributes.addFlashAttribute("successMessage", "Employee updated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Error updating employee: " + e.getMessage());
        }
        return "redirect:/employees";
    }
}

