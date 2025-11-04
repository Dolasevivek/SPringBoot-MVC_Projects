package com.vk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vk.entity.EmployeeEntity;

public interface iEmployeeRepository extends JpaRepository<EmployeeEntity, Integer> {

}
