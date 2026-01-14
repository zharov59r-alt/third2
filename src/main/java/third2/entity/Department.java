package third2.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name="department", schema = "public")
public class Department {

    @Id
    @Column(name = "department_id")
    private Long id;

    @Column(name = "department_name", columnDefinition = "text")
    private String name;


    @OneToMany(mappedBy = "department")
    private List<Employee> employees;

    /*
    public void addEmployeeToDepartment(Employee employee) {
         if (this.employees == null) {
             employees = new ArrayList<>();
         }

         employees.add(employee);
         employee.setDepartment(this);

    }
*/
    public Department(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Department() {}

    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
