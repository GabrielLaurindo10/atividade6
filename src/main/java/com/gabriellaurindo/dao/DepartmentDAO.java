package com.gabriellaurindo.dao;

import java.util.List;

import com.gabriellaurindo.entities.Department;

public interface DepartmentDAO {

    void insert(Department department);
    void update(Department department);
    void deleteById(Integer id);
    Department findById(Integer id);
    List<Department> findAll();

}
