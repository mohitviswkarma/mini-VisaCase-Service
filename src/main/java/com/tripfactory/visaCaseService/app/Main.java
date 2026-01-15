package com.tripfactory.visaCaseService.app;

import com.tripfactory.visaCaseService.controller.AuthController;
import com.tripfactory.visaCaseService.controller.VisaCaseController;
import com.tripfactory.visaCaseService.enums.UserType;
import com.tripfactory.visaCaseService.model.User;
import com.tripfactory.visaCaseService.repository.UserRepository;
import com.tripfactory.visaCaseService.repository.VisaCaseRepository;
import com.tripfactory.visaCaseService.repository.impl.UserRepositoryImpl;
import com.tripfactory.visaCaseService.repository.impl.VisaCaseRepositoryImpl;
import com.tripfactory.visaCaseService.service.AuthService;
import com.tripfactory.visaCaseService.service.VisaCaseService;
import com.tripfactory.visaCaseService.util.HibernateUtil;
import jakarta.persistence.EntityManager;
import org.hibernate.SessionFactory;

public class Main {

    public static void main(String[] args) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        EntityManager entityManager = sessionFactory.createEntityManager();

        try {
            entityManager.getTransaction().begin();

            UserRepository userRepository = new UserRepositoryImpl(entityManager);
            VisaCaseRepository visaCaseRepository = new VisaCaseRepositoryImpl(entityManager);
            AuthService authService = new AuthService(userRepository);
            AuthController authController = new AuthController(authService);
            VisaCaseService visaCaseService = new VisaCaseService(visaCaseRepository);
            VisaCaseController visaCaseController = new VisaCaseController(visaCaseService); 


            System.out.println("Processing Registration...");
           /* 
            authController.registerUser(
                "mohit1", 
                "mohit1@gmail.com",
                "12345678",
                UserType.CUSTOMER, 
                25, 
                "Mohit", 
                "Vish"
            );
*/
          //  authController.loginUser("mohit1@gmail.com", "12345678");

          //create VisaCases
          System.out.println("VIsaCase Creating...");
          User user = authController.getLoggedInUser("mohit1@gmail.com");
          visaCaseController.CreateVisaCase(user, "USA", "2026-12-02", "2026-12-03");
        System.out.println("Visacase Creation Done!");


        } catch (Exception e) {
            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
                System.err.println("Transaction Rolled Back due to error.");
            }
            e.printStackTrace();
            
        } finally {
            if (entityManager.isOpen()) {
                entityManager.close();
            }
            HibernateUtil.shutdown();
        }
    }
}


/* 
package com.tripfactory.visaCaseService.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
//src/main/resources/logging.properties

import com.tripfactory.visaCaseService.model.User;
import com.tripfactory.visaCaseService.repository.UserRepository;
import com.tripfactory.visaCaseService.repository.impl.UserRepositoryImpl;
import com.tripfactory.visaCaseService.controller.AuthController;
import com.tripfactory.visaCaseService.enums.UserType;

public class Main {
        public static void main(String[] args) {


        //dependecy injection for repository
        //controler layer
        //service layer

            private   UserRepository userRepository = new UserRepositoryImpl() ;
                        
                //controller call
        
        AuthController authController = new AuthController();
        authController.registerUser("mohit1", "mohit1@gmail.com",
                 "1234", UserType.CUSTOMER, 25, "Mohit", "Vish");

        
        





             
            
            
            
            
            
            
            
            
            
            
            /*
                 * System.out.println("Visa Case Service Application Started");
                 * User user = new User("mohit1", "Mohit1@gmail.com", UserType.CUSTOMER, 25,
                 * "Mohit", "VIsh");
                 * 
                 * Configuration config = new Configuration();
                 * config.configure("hibernate.cfg.xml");
                 * config.addAnnotatedClass(User.class);
                 * 
                 * SessionFactory sessionFactory = config.buildSessionFactory();
                 * Session session = sessionFactory.openSession();
                 * Transaction transaction = session.beginTransaction();
                 * session.persist(user);
                 * transaction.commit();
                 * System.out.println("User ID: " + user.getUserId());
                 * 
                 * 
                 

        }
}
*/