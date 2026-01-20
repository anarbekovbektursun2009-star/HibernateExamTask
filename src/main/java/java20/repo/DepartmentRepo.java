package java20.repo;

import java20.entity.Department;

import java.util.List;

public interface DepartmentRepo {
    String createDepartment(Department department);
    List<Department> getAllDepartments();
    Department getDepartmentById(Long id);
    String updateDepartment(Long id,Department department);
    String deleteDepartment(Long id);

    Department getDepartmentByMaxEmployees(int maxEmployees);



}
