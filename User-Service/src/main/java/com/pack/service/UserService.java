package com.pack.service;

public interface UserService{

    void deleteUser(Long id);

    void lockUser(Long id);

    void unlockUser(Long id);

}
