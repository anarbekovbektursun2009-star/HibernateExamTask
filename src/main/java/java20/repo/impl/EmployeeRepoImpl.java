package java20.repo.impl;

import jakarta.persistence.EntityManager;
import java20.config.HibernateConfig;
import java20.entity.Department;
import java20.entity.Employee;
import java20.repo.EmployeeRepo;

import java.util.List;

public class EmployeeRepoImpl implements EmployeeRepo {
    private final EntityManager entityManager= HibernateConfig.getEntityManager();

    @Override
    public String createEmployee(Employee employee, Long departmentId) {
        try {
            entityManager.getTransaction().begin();
            Department department = entityManager.find(Department.class, departmentId);
            if (department ==null) {
                return "Department not found";
            }
            int maxEmployees=department.getEmployees()!=null?department.getEmployees().size():0;
            if (maxEmployees>= department.getMaxEmployeeNumber()) {
                return "Department is full";
            }
            employee.setDepartment(department);
            entityManager.persist(employee);
            if (department.getEmployees()!= null) {
                department.getEmployees().add(employee);
            }
            entityManager.getTransaction().commit();
            return "Employee created successfully";
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return "Employee not created";
    }

    @Override
    public List<Employee> findAllEmployees() {
        return entityManager.createQuery("from Employee ",Employee.class).getResultList();
    }

    @Override
    public Employee findEmployeeById(Long id) {
        try {
            entityManager.getTransaction().begin();
            Employee employee = entityManager.find(Employee.class, id);
            entityManager.getTransaction().commit();
            return employee;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String updateEmployee(Long id, Employee employee) {
        try {
            entityManager.getTransaction().begin();
            Employee employee1=entityManager.find(Employee.class, id);
            if (employee1 != null) {
                employee1.setFirstName(employee.getFirstName());
                employee1.setLastName(employee.getLastName());
                employee1.setAge(employee.getAge());
                employee1.setSalary(employee.getSalary());
                entityManager.getTransaction().commit();
                return "Employee updated successfully";
            }
            return "Employee not found";
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String deleteEmployee(Long id) {
        try {
            entityManager.getTransaction().begin();
            Employee employee = entityManager.find(Employee.class, id);
            if (employee != null) {
                entityManager.remove(employee);
                entityManager.getTransaction().commit();
                return "Employee deleted successfully";
            }
            return "Employee not found";
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return null;    }

    @Override
    public List<Employee> getAllEmployeesSortedBySalary(String ascOrDesc) {
        try {
            if (ascOrDesc.equals("asc")) {
                return entityManager.createQuery(
                        "select e from Employee e order by e.salary asc", Employee.class
                ).getResultList();
            }else if (ascOrDesc.equals("desc")) {
                return entityManager.createQuery(
                        "select e from Employee e order by e.salary desc", Employee.class
                ).getResultList();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            entityManager.close();
        }
        return null;
    }
}
