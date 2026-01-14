package com.tripfactory.visaCaseService.repository;

import com.tripfactory.visaCaseService.model.User;

public interface UserRepository {

        boolean isUserExistByEmailId(String emailId);
        void save(User user);
        User findUserByEmailId(String emailId);
        User findUserByUserId(String userId);
        
    
} 

/*  
{
    

    




}
*/