package ropository.db;

import model.entity.CustomerEntity;
import model.entity.RepairsEntity;
import model.entity.SparePartsEntity;
import model.entity.UsersEntity;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    public static Session getSession() {

        Configuration configuration = new Configuration().configure()
                .addAnnotatedClass(UsersEntity.class)
                .addAnnotatedClass(CustomerEntity.class)
                .addAnnotatedClass(RepairsEntity.class)
                .addAnnotatedClass(SparePartsEntity.class);

        SessionFactory sessionFactory = configuration.buildSessionFactory();

        return sessionFactory.openSession();

    }

}
