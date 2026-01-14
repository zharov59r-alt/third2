package third2;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import third2.entity.Department;
import third2.entity.Employee;

import java.math.BigDecimal;
import java.util.List;

public class TestData {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration() // фабрика по производству сессий
                .configure("hibernate.cfg.xml") // данное название является стандартным и его можно не писать
                .addAnnotatedClass(Employee.class)
                .addAnnotatedClass(Department.class)
                .buildSessionFactory();

        try (Session session = factory.getCurrentSession()) {
            /*
            session.beginTransaction();
            Department department = new Department(1L, "Dep1");
            Employee employee = new Employee("First");
            employee.setDepartment(department);
            session.persist(department);
            session.persist(employee);
            session.getTransaction().commit();
            */
            session.beginTransaction();
            Employee employee = session.find(Employee.class, 1);
        //    System.out.println(employee.getName());

            System.out.println(employee.getDepartment().getName());

            session.getTransaction().commit();

        } finally {
            factory.close();
        }



    }
}

