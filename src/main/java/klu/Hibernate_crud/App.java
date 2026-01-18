package klu.Hibernate_crud;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        /* ================= CREATE ================= */
        Product p1 = new Product();
        p1.setName("Laptop");
        p1.setDescription("Electronics");
        p1.setPrice(55000);
        p1.setQuantity(10);

        Product p2 = new Product();
        p2.setName("Chair");
        p2.setDescription("Furniture");
        p2.setPrice(3500);
        p2.setQuantity(5);

        session.save(p1);
        session.save(p2);

        System.out.println("Products inserted");

        /* ================= READ ================= */
        Product product = session.get(Product.class, 1);
        if (product != null) {
            System.out.println("Retrieved Product: "
                    + product.getName() + " " + product.getPrice());
        }

        /* ================= UPDATE ================= */
        if (product != null) {
            product.setPrice(52000);
            product.setQuantity(8);
            session.update(product);
            System.out.println("Product updated");
        }

        /* ================= DELETE ================= */
        Product delProduct = session.get(Product.class, 2);
        if (delProduct != null) {
            session.delete(delProduct);
            System.out.println("Product deleted");
        }

        tx.commit();
        session.close();
        factory.close();
    }
}
