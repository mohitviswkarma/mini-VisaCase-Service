package com.tripfactory.visaCaseService.repository.impl;

import com.tripfactory.visaCaseService.model.User;
import com.tripfactory.visaCaseService.repository.UserRepository;

import jakarta.persistence.EntityManager;


public class UserRepositoryImpl implements UserRepository {
    

  //      User findUserByUserId(String userId);


  private EntityManager entityManager;
    
  public UserRepositoryImpl(EntityManager entityManager) {
    this.entityManager = entityManager;
}
  @Override
  public boolean isUserExistByEmailId(String emailId) {
      try {
          Long count = entityManager.createQuery(
                  "SELECT COUNT(u) FROM User u WHERE u.email = :email",
                  Long.class)
                  .setParameter("email", emailId)
                  .getSingleResult();

          return count > 0;
      } catch (Exception e) {
          return false;
      }

  }

  @Override
  public void save(User user) {
    try {
        if (isUserExistByEmailId(user.getEmailId())) {
            throw new IllegalArgumentException("User with email " + user.getEmailId() + " already exists.");
        }
        entityManager.persist(user);
    } catch (Exception e) {
        throw new RuntimeException("Error checking user existence: " + e.getMessage());
    }
     

  }

  @Override
  public User findUserByEmailId(String emailId) {

      try {
          return entityManager.createQuery(
                  "SELECT u FROM User u WHERE u.email = :email",
                  User.class)
                  .setParameter("email", emailId)
                  .getSingleResult();
      } catch (Exception e) {
          return null;
      }

  }

    @Override
    public User findUserByUserId(String userId) {
        try {
            return entityManager.createQuery(
                "SELECT u FROM User u WHERE u.userId = :userId",
                User.class
        )
        .setParameter("userId", userId)
        .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
}
