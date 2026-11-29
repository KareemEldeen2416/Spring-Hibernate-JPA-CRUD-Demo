package com.kareemeldeen.Spring_Hibernate_JPA_CRUD_Demo.dao;

import com.kareemeldeen.Spring_Hibernate_JPA_CRUD_Demo.entity.Employee;

import java.util.List;

public interface EmployeeDAO {
    public void save(Employee employee);
    public Employee findById(int id);
    public List<Employee> findAll();
    public List<Employee> findByLastName(String lastName);
    public void update(Employee employee);
    public void delete(Employee employee);
    public int deleteAll();
}
