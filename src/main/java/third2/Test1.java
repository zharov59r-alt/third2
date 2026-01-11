package third2;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import third2.entity.Department;
import third2.entity.Employee;

public class Test1 {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration() // фабрика по производству сессий
                .configure("hibernate.cfg.xml") // данное название является стандартным и его можно не писать
                .addAnnotatedClass(Employee.class)
                .addAnnotatedClass(Department.class)
                .buildSessionFactory();

        try (Session session = factory.getCurrentSession()) {

            session.beginTransaction();
         /*   Department department = new Department("One");
            Employee employee = new Employee("1", "1", BigDecimal.valueOf(100));
            employee.setDepartment(department);
            session.persist(employee);

            List<Employee> employees =  session.createQuery("from Employee where name = :name", Employee.class)
                    .setParameter("name", "1")
                    .list();
*/
            Department department = session.find(Department.class, 2);

            System.out.println(department);

            session.getTransaction().commit();

        } finally {
            factory.close();
        }



    }
}

