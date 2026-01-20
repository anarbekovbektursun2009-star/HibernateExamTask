package java20.repo;

import java20.entity.Department;
import java20.entity.Employee;

import java.util.List;

public interface EmployeeRepo {
    String createEmployee(Employee employee,Long departmentId);
    List<Employee> findAllEmployees();
    Employee findEmployeeById(Long id);
    String updateEmployee(Long id,Employee employee);
    String deleteEmployee(Long id);

    List<Employee> getAllEmployeesSortedBySalary(String ascOrDesc);
}
