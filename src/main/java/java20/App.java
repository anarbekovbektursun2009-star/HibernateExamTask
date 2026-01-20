package java20;

import java20.config.HibernateConfig;
import java20.entity.Department;
import java20.entity.Employee;
import java20.service.DepartmentService;
import java20.service.EmployeeService;
import java20.service.impl.DepartmentServiceImpl;
import java20.service.impl.EmployeeServiceImpl;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//        HibernateConfig.getEntityManager();
        DepartmentService departmentService = new DepartmentServiceImpl();
        EmployeeService employeeService = new EmployeeServiceImpl();
//todo       Department

//        System.out.println(departmentService.createDepartment(new Department("Anesthetists",4)));
//        System.out.println(departmentService.getAllDepartments());
//        System.out.println(departmentService.getDepartmentById(1L));
//        System.out.println(departmentService.updateDepartment(3L, new Department("Surgeons", 5)));
//        System.out.println(departmentService.deleteDepartment(1L));
//        System.out.println(departmentService.getDepartmentByMaxEmployees(5));

//todo      EMPLOYEE

//        System.out.println(employeeService.createEmployee(new Employee("qaq","aqsqds",54,22222), 2L));
//        System.out.println(employeeService.findAllEmployees());
//        System.out.println(employeeService.findEmployeeById(2L));
//        System.out.println(employeeService.updateEmployee(2L, new Employee("TestFname", "TestLName", 33, 99999)));
//        System.out.println(employeeService.deleteEmployee(4L));
//        System.out.println(employeeService.getAllEmployeesSortedBySalary("desc"));


    }
}
