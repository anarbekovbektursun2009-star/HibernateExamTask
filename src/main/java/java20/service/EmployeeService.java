package java20.service;

import java20.entity.Employee;

import java.util.List;

public interface EmployeeService {
    String createEmployee(Employee employee, Long departmentId);
    List<Employee> findAllEmployees();
    Employee findEmployeeById(Long id);
    String updateEmployee(Long id,Employee employee);
    String deleteEmployee(Long id);

    List<Employee> getAllEmployeesSortedBySalary(String ascOrDesc);
}
