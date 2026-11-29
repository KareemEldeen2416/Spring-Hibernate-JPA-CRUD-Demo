package com.kareemeldeen.Spring_Hibernate_JPA_CRUD_Demo.dao;

import com.kareemeldeen.Spring_Hibernate_JPA_CRUD_Demo.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public class EmployeeDAOImpl implements EmployeeDAO{

    private EntityManager entityManager;

    @Autowired
    public EmployeeDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    @Transactional
    public void save(Employee employee) {
        entityManager.persist(employee);
    }

    @Override
    public Employee findById(int id) {
        Employee employee = entityManager.find(Employee.class,id);
        return employee;
    }

    @Override
    public List<Employee> findAll() {
        TypedQuery<Employee> query = entityManager.createQuery("from Employee",Employee.class);
        List<Employee> employees = query.getResultList();
        return employees;
    }

    @Override
    public List<Employee> findByLastName(String lastName) {
        TypedQuery<Employee> query = entityManager.createQuery("from Employee where lastName=:data",Employee.class);
        query.setParameter("data", lastName);
        List<Employee> employees = query.getResultList();
        return employees;
    }

    @Override
    @Transactional
    public void update(Employee employee) {
        entityManager.merge(employee);
    }

    @Override
    @Transactional
    public void delete(int id) {
        Employee  employee = entityManager.find(Employee.class,id);
        entityManager.remove(employee);
    }

    @Override
    @Transactional
    public int deleteAll() {
        int deleteRows = entityManager.createQuery("delete from Employee").executeUpdate();
        return deleteRows;
    }
}
