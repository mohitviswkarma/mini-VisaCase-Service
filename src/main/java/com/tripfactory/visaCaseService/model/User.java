
package com.tripfactory.visaCaseService.model;

import java.time.LocalDateTime;
import java.util.UUID;

import com.tripfactory.visaCaseService.enums.UserType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "users") 
public class User {
        
        @Id
        @GeneratedValue(strategy = GenerationType.UUID)   
        @Column(name = "user_id", updatable = false, nullable = false)
        private UUID userId;

        //@Id
        //private  String userId;

        @Column(name = "username", nullable = false, unique = true)
        private String userName;

        @Column(name ="email", nullable = false, unique = true)
        private String email;

        private  int age;
        private  UserType userType;

        private String fullName;

       @Column(name = "created_at", nullable = false, updatable = false)
        private LocalDateTime createdAt;

        @Column(name = "is_active", nullable = false)
        private boolean isActive = true;

        @PrePersist
        protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.isActive = true;
    }

        public User() {}

        public User( String userName, String email, UserType userType, int age,String fullName) {
                this.userName = userName;
                this.email = email;
                this.userType = userType;
                this.age = age;
                this.fullName=fullName;
            }
            
        public UUID getUserId() {
                return userId;
        }
        public String getUserName() {
                return userName;
        }
        public int getAge() {
                return age;
        }
        public String getEmail() {
                return email;   
        }

        public UserType getUserType() {
                return userType;
        }
        public String getFullName() {
                return fullName;
        }       



}
