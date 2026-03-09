package hql;

import org.hibernate.Session;
import org.hibernate.query.Query;
import com.fsad.util.HibernateUtil;

public class AggregateDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        // COUNT
        Query<Long> countQuery = session.createQuery(
                "select count(p) from Product p",
                Long.class
        );

        Long count = countQuery.uniqueResult();
        System.out.println("Total Products: " + count);

        // MIN & MAX
        Query<Object[]> minMaxQuery = session.createQuery(
                "select min(p.price), max(p.price) from Product p",
                Object[].class
        );

        Object[] result = minMaxQuery.uniqueResult();
        System.out.println("Minimum Price: " + result[0]);
        System.out.println("Maximum Price: " + result[1]);

        session.close();
    }
}
