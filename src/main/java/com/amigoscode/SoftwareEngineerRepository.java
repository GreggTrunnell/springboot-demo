package com.amigoscode;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SoftwareEngineerRepository
//JpaRepository takes two things (T, id) T represents the object.
// id represents the data type of the id
extends JpaRepository<SoftwareEngineer,Integer> {
}
