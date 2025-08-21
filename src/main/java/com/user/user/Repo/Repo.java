package com.user.user.Repo;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.user.user.Entity.Emp;
@Repository
public interface Repo extends JpaRepository<Emp, Integer> {
    // This class can be used
    
}
