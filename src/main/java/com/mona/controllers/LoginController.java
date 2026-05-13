package com.mona.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.mona.models.LoginModel;
import com.mona.services.CustomerBusinessServiceInterface;
import com.mona.services.EmployeeBusinessServiceInterface;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/mylogin")
public class LoginController {

    @Autowired
    private CustomerBusinessServiceInterface customerService;

    @Autowired
    private EmployeeBusinessServiceInterface employeeService;

    @GetMapping("/")
    public String displayLoginForm(Model model) {
        model.addAttribute("loginModel", new LoginModel());
        return "loginForms.html";
    }

    @PostMapping("/processLogin")
    public String processLogin(@Valid LoginModel loginModel, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("loginModel", loginModel);
            return "loginForms.html";
        }

        String username = loginModel.getUsername();
        String password = loginModel.getPassword();

        if (customerService.checkCredentials(username, password)) {
            model.addAttribute("loginModel", loginModel);
            return "CustomerHomePage.html";
        } else if (employeeService.checkCredentials(username, password)) {
            model.addAttribute("loginModel", loginModel);
            return "EmployeeHomePage.html";
        } else {
            // Handle invalid credentials
            model.addAttribute("error", "Invalid username or password");
            return "loginForms.html";
        }
    }
}
