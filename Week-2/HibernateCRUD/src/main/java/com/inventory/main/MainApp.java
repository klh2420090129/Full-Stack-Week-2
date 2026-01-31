package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // 🔹 CREATE
        Product p1 = new Product("Laptop", "HP Laptop", 55000, 10);
        Product p2 = new Product("Mouse", "Wireless Mouse", 800, 50);

        session.save(p1);
        session.save(p2);

        tx.commit();
        session.close();

        System.out.println("Products inserted successfully!");

        // 🔹 READ
        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Product product = session2.get(Product.class, 1);

        if (product != null) {
            System.out.println("Retrieved Product: " + product.getName());
        } else {
            System.out.println("Product not found with ID 1");
        }

        // 🔹 UPDATE
        if (product != null) {
            Transaction tx2 = session2.beginTransaction();
            product.setPrice(52000);
            session2.update(product);
            tx2.commit();
            System.out.println("Product updated!");

            // 🔹 DELETE
            Transaction tx3 = session2.beginTransaction();
            session2.delete(product);
            tx3.commit();
            System.out.println("Product deleted!");
        }

        session2.close();
        HibernateUtil.getSessionFactory().close();
    }
}
