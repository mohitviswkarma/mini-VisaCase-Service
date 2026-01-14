
/*
NOTE: Password is stored in Plain text format for simplicity.
*/
package com.tripfactory.visaCaseService.model;

import java.time.LocalDateTime;
import java.util.UUID;

import com.tripfactory.visaCaseService.enums.UserType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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


        @Column(name ="password", nullable = false)
        private String password;

        @Column(name ="age", nullable = false)
        private  int age;

        @Enumerated(EnumType.STRING)
        @Column(name = "user_type", nullable = false)
        private  UserType userType;

        @Column(name ="firstName", nullable = true)
        private String firstName;

        @Column(name ="lastName", nullable = true)
        private String lastName;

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

        public User( String userName, String email,String password, UserType userType, int age,String firstName,String lastName) {
                this.userName = userName;
                this.email = email;
                this.password=password;
                this.userType = userType;
                this.age = age;
                this.firstName=firstName;
                this.lastName=lastName;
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
        public String getEmailId() {
                return email;   
        }

        public String getPassword() {
                return password;
        }

        public UserType getUserType() {
                return userType;
        }
        public String getFirstName() {
                return firstName;
        }       
        public String getLastName() {
                return lastName;
        }



}
