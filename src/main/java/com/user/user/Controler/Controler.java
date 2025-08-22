package com.user.user.Controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.user.user.Entity.Emp;
import com.user.user.Service.Service;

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
@PutMapping("/updateEmp")
    public String updateEmp(@RequestParam int id,@RequestBody Emp emp)
{System.out.println(emp.getEmail());

    if(employeeService.updateEmp(id,emp))
    {
        return "Updated Successfully";
    }
    else{
        return "User not Exist";
    }
}
}
