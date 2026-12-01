package ropository;

import model.dto.LoginDTO;
import model.entity.UsersEntity;
import org.hibernate.Session;
import org.hibernate.query.Query;
import ropository.db.HibernateUtil;

public class LoginRepository {

    public UsersEntity getLoginDetails(String Username,String Password) {

        Session session = HibernateUtil.getSession();

        String HQL = "FROM UsersEntity l WHERE l.username = : userName AND l.password = :password";

        try {

           Query<UsersEntity> users = session.createQuery(HQL, UsersEntity.class);
                    users.setParameter("userName",Username);
                    users.setParameter("password",Password);

           return users.uniqueResult();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
