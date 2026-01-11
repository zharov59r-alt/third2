package third2.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="department", schema = "public")
public class Department {

    @Id
    @Column(name = "department_id")
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(name = "department_name", columnDefinition = "text")
    private String name;

 //   @OneToOne(mappedBy = "department", cascade = CascadeType.ALL)
  //  private Employee employee;

    public Department(String name) {
        this.name = name;
    }

    public Department() {}

}
