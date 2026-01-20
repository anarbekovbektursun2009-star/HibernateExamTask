package java20.service.impl;

import java20.entity.Employee;
import java20.repo.EmployeeRepo;
import java20.repo.impl.EmployeeRepoImpl;
import java20.service.EmployeeService;

import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepo employeeRepo=new EmployeeRepoImpl();

    @Override
    public String createEmployee(Employee employee, Long departmentId) {
        return employeeRepo.createEmployee(employee,departmentId);
    }

    @Override
    public List<Employee> findAllEmployees() {
        return employeeRepo.findAllEmployees();
    }

    @Override
    public Employee findEmployeeById(Long id) {
        return employeeRepo.findEmployeeById(id);
    }

    @Override
    public String updateEmployee(Long id, Employee employee) {
        return employeeRepo.updateEmployee(id,employee);
    }

    @Override
    public String deleteEmployee(Long id) {
        return employeeRepo.deleteEmployee(id);
    }

    @Override
    public List<Employee> getAllEmployeesSortedBySalary(String ascOrDesc) {
        return employeeRepo.getAllEmployeesSortedBySalary(ascOrDesc);
    }
}
