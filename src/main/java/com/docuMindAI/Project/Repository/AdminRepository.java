package com.docuMindAI.Project.Repository;

import com.docuMindAI.Project.Model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin,Long> {

}
