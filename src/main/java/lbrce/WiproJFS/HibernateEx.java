package lbrce.WiproJFS;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.exception.ConstraintViolationException;
import lbrce.WiproJFS.entity.Students;

public class HibernateEx {
    public static void main(String[] args) {
        
        Configuration cfg = new Configuration().configure().addAnnotatedClass(Students.class);
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        
        try {
            // Using a new ID but an existing Roll Number to trigger the rule
            Students student = new Students(101, "Irfan", "23761A05F2");
//            Students s = session.get(Students.class,"23761A05E9");
//            session.remove(s);
            session.persist(student);
            tx.commit();
            System.out.println("\n>>> SUCCESS: Data successfully saved to college_db students table! <<<\n");
//            System.out.print("Removed Object Details: "+s);
            System.out.println(student);
        } catch (ConstraintViolationException e) {
            if (tx != null) tx.rollback();
            
            // Get the specific database error message (e.g., Duplicate entry 'R2001' for key 'students.roll')
            String errorMessage = e.getSQLException().getMessage().toLowerCase();
            
            if (errorMessage.contains("roll")) {
                System.out.println("\n>>> ERROR: Insertion failed. The Roll Number already exists! <<<\n");
            } else if (errorMessage.contains("primary") || errorMessage.contains("id")) {
                System.out.println("\n>>> ERROR: Insertion failed. The Student ID already exists! <<<\n");
            } else {
                System.out.println("\n>>> ERROR: Insertion failed due to a unique constraint violation! <<<\n");
            }
            
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("\n>>> ERROR: An unexpected error occurred: " + e.getMessage() + " <<<\n");
        } finally {
            session.close();
            factory.close();
        }
    }
}
