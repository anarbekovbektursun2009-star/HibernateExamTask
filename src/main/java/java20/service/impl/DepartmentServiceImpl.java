package java20.service.impl;

import java20.entity.Department;
import java20.repo.DepartmentRepo;
import java20.repo.impl.DepartmentRepoImpl;
import java20.service.DepartmentService;

import java.util.List;

public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepo departmentRepo=new DepartmentRepoImpl();

    @Override
    public String createDepartment(Department department) {
        return departmentRepo.createDepartment(department);
    }

    @Override
    public List<Department> getAllDepartments() {
        return  departmentRepo.getAllDepartments();
    }

    @Override
    public Department getDepartmentById(Long id) {
        return departmentRepo.getDepartmentById(id);
    }

    @Override
    public String updateDepartment(Long id, Department department) {
        return departmentRepo.updateDepartment(id, department);
    }

    @Override
    public String deleteDepartment(Long id) {
        return departmentRepo.deleteDepartment(id);
    }

    @Override
    public Department getDepartmentByMaxEmployees(int maxEmployees) {
        return departmentRepo.getDepartmentByMaxEmployees(maxEmployees);
    }
}
