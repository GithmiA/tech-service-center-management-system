package ropository.db;

import model.entity.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    public static Session getSession() {

        Configuration configuration = new Configuration().configure()
                .addAnnotatedClass(UsersEntity.class)
                .addAnnotatedClass(CustomerEntity.class)
                .addAnnotatedClass(RepairEntity.class)
                .addAnnotatedClass(SparePartsEntity.class)
                .addAnnotatedClass(RepairPartsEntity.class)
                .addAnnotatedClass(InvoiceEntity.class)
                .addAnnotatedClass(PaymentEntity.class);

        SessionFactory sessionFactory = configuration.buildSessionFactory();

        return sessionFactory.openSession();

    }

}
