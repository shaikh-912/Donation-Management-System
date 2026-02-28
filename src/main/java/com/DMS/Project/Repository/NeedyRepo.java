package com.DMS.Project.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.DMS.Project.Entity.Needy;

@Repository
public interface NeedyRepo extends JpaRepository<Needy,Long>{
    Optional<Needy> findByUserEmail(String email);

}   
