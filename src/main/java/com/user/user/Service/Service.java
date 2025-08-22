package com.user.user.Service;
import com.user.user.Entity.Emp;
import org.springframework.beans.factory.annotation.Autowired;

import com.user.user.Repo.Repo;

import java.util.Optional;

@org.springframework.stereotype.Service
public class Service implements ImpServ {
@Autowired
Repo repo;
    @Override
    public boolean saveEmp(Emp emp) {
        // Implementation for saving employee
    try {
       Emp newEmp = new Emp();
       newEmp.setName(emp.getName());   
       System.out.println("Name: " + emp.getName());
            newEmp.setId(emp.getId());
            System.out.println("ID: " + emp.getId());
         newEmp.setEmail(emp.getEmail());
            newEmp.setPassword(emp.getPassword());
            newEmp.setPhone(emp.getPhone());

            repo.save(newEmp);
        return true;
    } catch (Exception e) {
        // TODO: handle exception
        e.printStackTrace();
        return false;
    }
    }

    @Override
    public Optional<Emp> getEmpById(int id) {
        // Implementation for getting employee by ID
        try {
          if(repo.findById(id)!= null) {
            return repo.findById(id);
          }
          return null;
        } catch (Exception e) {
            // TODO: handle exception

            e.printStackTrace();
             return null;
        }
       // Placeholder return value
       
    }

    @Override
    public boolean updateEmp(int id,Emp emp) {
        // Implementation for updating employee
        try {
            int c= repo.updateEmployeeById(id,emp.getEmail(),emp.getName(),emp.getPassword(),emp.getPhone());
            return c > 0;
        } catch (Exception e) {
       //     System.out.println(new RuntimeException(e));
            throw new RuntimeException(e);
        }
      // Placeholder return value
    }

    @Override
    public boolean deleteEmp(int id) {
        // Implementation for deleting employee by ID
        return false; // Placeholder return value
    }
    
}
