package third2.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name="employee", schema = "public")
public class Employee {

    /*

    @Column(name = "employee_guid")
    private UUID guid;

    @PrePersist
    public void generateEmployeeGuid() {
        setGuid(UUID.randomUUID());
    }


    @Id
    @GeneratedValue
    @Column(name = "employee_guid")
    private UUID guid;

    @Id
    @Column(name = "employee_id")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "s_employee_id")
    @SequenceGenerator(name = "s_employee_id", sequenceName = "s_employee_id", allocationSize = 1)
    private Long id;

    */

    @Id
    @Column(name = "employee_id")
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(name = "employee_name", columnDefinition = "text")
    private String name;

    @Column(name = "employee_surname", columnDefinition = "text")
    private String surname;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "department_id",
                referencedColumnName = "department_id",
                columnDefinition = "bigint")
    private Department department;

    @Column(name = "employee_salary", columnDefinition = "numeric")
    private BigDecimal salary;

    public Employee(String name, String surname, BigDecimal salary) {
        this.name = name;
        this.surname = surname;
        this.salary = salary;
    }

    public Employee() {}

}
