package java20.repo.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;
import java20.config.HibernateConfig;
import java20.entity.Department;
import java20.repo.DepartmentRepo;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class DepartmentRepoImpl implements DepartmentRepo {
    private final EntityManager entityManager=HibernateConfig.getEntityManager();

    @Override
    public String createDepartment(Department department) {
        try {
            entityManager.getTransaction().begin();
            entityManager.persist(department);
            entityManager.getTransaction().commit();
            return "Department created successfully";
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public List<Department> getAllDepartments() {
        return entityManager.createQuery("from Department",Department.class).getResultList();
    }

    @Override
    public Department getDepartmentById(Long id) {
        try {
            entityManager.getTransaction().begin();
            Department department = entityManager.find(Department.class, id);
            entityManager.getTransaction().commit();
            return department;
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String updateDepartment(Long id, Department department) {
        try {
            entityManager.getTransaction().begin();
            Department department1 = entityManager.find(Department.class, id);
            if (department1 != null) {
                department1.setName(department.getName());
                department1.setMaxEmployeeNumber(department.getMaxEmployeeNumber());
                entityManager.getTransaction().commit();
                return "Department updated successfully";
            }
            return "Department not found";
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public String deleteDepartment(Long id) {
        try {
            entityManager.getTransaction().begin();
            Department department1 = entityManager.find(Department.class, id);
            if (department1 != null) {
                entityManager.remove(department1);
                entityManager.getTransaction().commit();
                return "Department deleted successfully";
            }
            return "Department not found";
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return null;
    }

    @Override
    public Department getDepartmentByMaxEmployees(int maxEmployees) {
        try {
            entityManager.getTransaction().begin();
            Department department = entityManager.createQuery("select d from Department d " + "where d.maxEmployeeNumber = :maxEmployees", Department.class)
                    .setParameter("maxEmployees", maxEmployees)
                    .getSingleResult();
            entityManager.getTransaction().commit();
            return department;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
}
