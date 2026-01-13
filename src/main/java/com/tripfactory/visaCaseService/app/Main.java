
package com.tripfactory.visaCaseService.app;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
//src/main/resources/logging.properties

import com.tripfactory.visaCaseService.model.User;
import com.tripfactory.visaCaseService.enums.UserType;

public class Main {
        public static void main(String[] args) {
                System.out.println("Visa Case Service Application Started");
                User user = new User("mohit5",
                                "mohit5@gmail.com",
                                UserType.AGENT,
                                22,
                                "Mohit5");

               
                Configuration config = new Configuration();
                config.configure("hibernate.cfg.xml");
                config.addAnnotatedClass(User.class);
                SessionFactory sessionFactory = config.buildSessionFactory();
                Session session = sessionFactory.openSession();
                Transaction transaction = session.beginTransaction();
                session.persist(user);
                transaction.commit();
                System.out.println("User ID: " + user.getUserId());

        }
}
