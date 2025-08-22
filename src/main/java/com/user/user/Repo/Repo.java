package com.user.user.Repo;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.user.user.Entity.Emp;
@Repository
public interface Repo extends JpaRepository<Emp, Integer> {
    // This class can be used
    @Modifying
    @Transactional
    @Query("UPDATE Emp e SET e.Email = :email, e.Name = :name, e.Password = :password, e.Phone = :phone WHERE e.id = :id")
    int updateEmployeeById(int id, String email, String name, String password, int phone);
}
