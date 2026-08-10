package com.example.nurse;

import org.springframework.data.jpa.repository.JpaRepository;

public interface NurseRepo extends JpaRepository<Nurse, String> {

}
