package hql;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.fsad.entity.Product;
import com.fsad.util.HibernateUtil;

public class PaginationDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        System.out.println("---- PAGINATION (FIRST 3 PRODUCTS) ----");

        Query<Product> query = session.createQuery(
                "FROM Product p ORDER BY p.price ASC",
                Product.class
        );

        // Pagination logic
        query.setFirstResult(0);   // start from first record
        query.setMaxResults(3);    // fetch 3 records only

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
