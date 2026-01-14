package third2.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.apache.logging.log4j.util.Lazy;

import java.math.BigDecimal;

@Data
@Entity
@Table(name="employee", schema = "public")
@SequenceGenerator(name = "s_employee_id", sequenceName = "s_employee_id", allocationSize = 1)
public class Employee {

    @Id
    @Column(name = "employee_id")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "s_employee_id")
    private Long id;

    @Column(name = "employee_name", columnDefinition = "text")
    private String name;

    @ManyToOne//(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    public Employee(String name) {
        this.name = name;
    }

    public Employee() {}

}
