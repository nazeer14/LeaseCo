package com.pack.service;

import com.pack.entity.User;

public interface AuthService {

   void sendOtp(String phoneNumber);

   User verifyUser(String phoneNumber);
   User createUser(String phoneNumber);

}
