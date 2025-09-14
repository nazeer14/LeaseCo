package com.pack.service.impl;

import com.pack.entity.User;
import com.pack.repository.UserRepository;
import com.pack.service.AuthService;
import com.pack.utils.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final OtpService otpService;

    private final UserRepository userRepository;

    @Override
    public void sendOtp(String phoneNumber){
        otpService.generateAndStoreOtp(phoneNumber);
    }

    @Override
    public User verifyUser(String phoneNumber) {
        Optional<User> user=userRepository.findByPhoneNumber(phoneNumber);
        if(user.isPresent()){
            return user.get();
        }
        User newUser=new User();
        newUser.setPhoneNumber(phoneNumber);
        newUser.setCreatedAt(LocalDateTime.now());
        return userRepository.save(newUser);
    }

    @Override
    public User createUser(String phoneNumber) {
        Optional<User> user=userRepository.findByPhoneNumber(phoneNumber);
        if(user.isPresent()){
            return user.get();
        }
        User newUser=new User();
        newUser.setPhoneNumber(phoneNumber);
        newUser.setCreatedAt(LocalDateTime.now());
        return userRepository.save(newUser);
    }


}
