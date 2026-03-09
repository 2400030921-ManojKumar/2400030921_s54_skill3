package hql;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.fsad.entity.Product;
import com.fsad.util.HibernateUtil;

public class HQLDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        System.out.println("---- PRODUCTS SORTED BY PRICE (ASCENDING) ----");

        Query<Product> query = session.createQuery(
                "FROM Product p ORDER BY p.price DESC",
                Product.class
        );

        List<Product> products = query.list();

        for (Product p : products) {
            System.out.println(
                    p.getName() + " | " +
                    p.getDescription() + " | " +
                    p.getPrice() + " | " +
                    p.getQuantity()
            );
        }

        session.close();
    }
}
