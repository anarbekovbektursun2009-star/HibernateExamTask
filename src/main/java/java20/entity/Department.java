package java20.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Table(name = "department")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "department_seq")
    @SequenceGenerator(
            name = "department_seq",
            sequenceName = "department_sequence",
            allocationSize = 1
    )
    Long id;
    String name;
    int maxEmployeeNumber;

    @OneToMany(mappedBy = "department")
    List<Employee> employees;

    public Department(String name, int maxEmployeeNumber) {
        this.name = name;
        this.maxEmployeeNumber = maxEmployeeNumber;
    }

    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", maxEmployeeNumber=" + maxEmployeeNumber +
                '}';
    }
}
