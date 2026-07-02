package com.erasm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erasm.entity.Employee;

public interface DashboardRepository extends JpaRepository<Employee, Long> {

}
