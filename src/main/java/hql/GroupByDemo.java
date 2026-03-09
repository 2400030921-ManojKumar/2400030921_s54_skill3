package hql;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.fsad.util.HibernateUtil;

public class GroupByDemo {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        System.out.println("---- PRODUCT COUNT GROUPED BY DESCRIPTION ----");

        Query<Object[]> query = session.createQuery(
                "select p.description, count(p) from Product p group by p.description",
                Object[].class
        );

        List<Object[]> results = query.list();

        for (Object[] row : results) {
            System.out.println(
                    "Description: " + row[0] +
                    " | Count: " + row[1]
            );
        }

        session.close();
    }
}
