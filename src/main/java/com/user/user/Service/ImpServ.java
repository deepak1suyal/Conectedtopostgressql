package com.user.user.Service;

import com.user.user.Entity.Emp;

import java.util.Optional;

public interface ImpServ {
    boolean saveEmp(Emp emp);
    Optional<Emp> getEmpById(int id);
    boolean updateEmp(int id,Emp emp);
    boolean deleteEmp(int id);
}
