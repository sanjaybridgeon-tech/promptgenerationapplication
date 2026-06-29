package com.example.demo.promptgenerationapplication.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.promptgenerationapplication.entity.PromptTemplate;

@Repository
public interface PromptTemplateRepository extends JpaRepository<PromptTemplate, Long> {

}