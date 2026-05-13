package com.mona.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.mona.models.Customer;
import com.mona.models.Employee;
import com.mona.services.CustomerBusinessServiceInterface;
import com.mona.services.EmployeeBusinessServiceInterface;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/registration")
public class RegistrationController {

    @Autowired
    private CustomerBusinessServiceInterface customerService;

    @Autowired
    private EmployeeBusinessServiceInterface employeeService;

    @GetMapping("/customer")
    public String showCustomerRegistrationForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "CustomerRegistrationForm";
    }

    @PostMapping("/customer")
    public String registerCustomer(@Valid @ModelAttribute("customer") Customer customer, BindingResult result) {
        if (result.hasErrors()) {
            return "CustomerRegistrationForm";
        }
        customerService.addCustomer(customer);
        return "redirect:/mylogin/"; // Redirect to login page
    }

    @GetMapping("/employee")
    public String showEmployeeRegistrationForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "EmployeeRegistrationForm";
    }

    @PostMapping("/employee")
    public String registerEmployee(@Valid @ModelAttribute("employee") Employee employee, BindingResult result) {
        if (result.hasErrors()) {
            return "EmployeeRegistrationForm";
        }
        employeeService.addEmployee(employee);
        return "redirect:/mylogin/"; // Redirect to login page
    }
}
