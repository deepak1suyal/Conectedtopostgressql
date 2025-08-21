package com.user.user.Controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.user.user.Entity.Emp;
import com.user.user.Service.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

@RestController
public class Controler {
    @Autowired
    Service employeeService;
    // Define your endpoints here
    // For example:
    // @GetMapping("/employees")
    // public List<Employe> getAllEmployees() {
    //     return employeeService.getAllEmployees();
    // }
    @PostMapping("/addEmployee")
    public String postMethodName(@RequestBody Emp entity) {
        //TODO: process POST request
        System.out.println("Name: " + entity.getName());
        System.out.println("Email: " + entity.getEmail());
     if(employeeService.saveEmp(entity))
     {
        return "Added Successfully";

     }
     else{
        return "Failed to Add";
     }

       
    }
    
@GetMapping("/getEmployee")
public Optional<Emp> getMethodName(@RequestParam int param) {
    return employeeService.getEmpById(param);
}

}
