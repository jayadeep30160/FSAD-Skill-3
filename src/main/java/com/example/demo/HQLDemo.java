package com.example.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;

import com.example.entity.Product;
import com.example.loader.ProductDataLoader;
import com.example.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        try {

            // Run once
            ProductDataLoader.loadSampleProducts(session);

            sortProductsByPriceAscending(session);
            sortProductsByPriceDescending(session);
            sortProductsByQuantityDescending(session);

            getFirstThreeProducts(session);

            countTotalProducts(session);
            findMinMaxPrice(session);

        } finally {
            session.close();
            factory.close();
        }
    }

    // Sorting ASC
    public static void sortProductsByPriceAscending(Session session) {
        String hql = "FROM Product ORDER BY price ASC";
        List<Product> list = session.createQuery(hql, Product.class).list();

        System.out.println("\n--- Price ASC ---");
        list.forEach(System.out::println);
    }

    // Sorting DESC
    public static void sortProductsByPriceDescending(Session session) {
        String hql = "FROM Product ORDER BY price DESC";
        List<Product> list = session.createQuery(hql, Product.class).list();

        System.out.println("\n--- Price DESC ---");
        list.forEach(System.out::println);
    }

    // Quantity DESC
    public static void sortProductsByQuantityDescending(Session session) {
        String hql = "FROM Product ORDER BY quantity DESC";
        List<Product> list = session.createQuery(hql, Product.class).list();

        System.out.println("\n--- Quantity DESC ---");
        list.forEach(p -> System.out.println(p.getName() + " - " + p.getQuantity()));
    }

    // Pagination
    public static void getFirstThreeProducts(Session session) {
        String hql = "FROM Product";
        Query<Product> query = session.createQuery(hql, Product.class);

        query.setFirstResult(0);
        query.setMaxResults(3);

        List<Product> list = query.list();

        System.out.println("\n--- First 3 Products ---");
        list.forEach(System.out::println);
    }

    // Count
    public static void countTotalProducts(Session session) {
        String hql = "SELECT COUNT(*) FROM Product";
        Long count = session.createQuery(hql, Long.class).uniqueResult();

        System.out.println("\nTotal Products: " + count);
    }

    // Min Max
    public static void findMinMaxPrice(Session session) {
        String hql = "SELECT MIN(price), MAX(price) FROM Product";
        Object[] result = session.createQuery(hql).uniqueResult();

        System.out.println("\nMin Price: " + result[0]);
        System.out.println("Max Price: " + result[1]);
    }
}