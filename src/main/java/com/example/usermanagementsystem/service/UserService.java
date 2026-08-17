package com.example.usermanagementsystem.service;

import com.example.usermanagementsystem.entity.UserEntity;
import com.example.usermanagementsystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserEntity createUser(UserEntity userEntity) {
        return userRepository.save(userEntity);
    }

    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    public UserEntity getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found with id: "+id));
    }

    public UserEntity updateUser(Long id, UserEntity userInformation) {
        UserEntity existUser=getUserById(id);
        existUser.setName(userInformation.getName());
        existUser.setGender(userInformation.getGender());
        existUser.setEmail(userInformation.getEmail());
        existUser.setAddress(userInformation.getAddress());
        return userRepository.save(existUser);
    }

    public void deleteUser(Long id) {
        UserEntity existUser=getUserById(id);
        userRepository.delete(existUser);
    }
}
