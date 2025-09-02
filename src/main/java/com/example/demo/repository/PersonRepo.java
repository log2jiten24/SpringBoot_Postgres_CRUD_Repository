package com.example.demo.repository;

import com.example.demo.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PersonRepo extends JpaRepository<Person, Long> {

    @Query(value = "SELECT MAX(mark) FROM persons_01", nativeQuery = true)
    public Long getMaxMark();

    @Query(value = "SELECT MIN(mark) FROM persons_01", nativeQuery = true)
    public Long getMinMark();

    @Query(value = "SELECT AVG(mark) FROM persons_01", nativeQuery = true)
    public Double getAvgMark();






}
