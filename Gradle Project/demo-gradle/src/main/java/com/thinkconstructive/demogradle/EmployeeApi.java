package com.thinkconstructive.demogradle;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employee")
public class EmployeeApi {

    @GetMapping ("/{empId}")
    public String getemployee(String empId){
        return "Employee Found";
    }
}
