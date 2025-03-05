package com.kongruksiam.crudapi.services;

import com.kongruksiam.crudapi.entity.user.User;
import com.kongruksiam.crudapi.entity.user.UserDTO;

import java.util.List;

public interface UserService {
    User save(User user);
    List<User> findAll();
    User findById(Integer id);
    void deleteById(Integer id);
    List<UserDTO> getAllUsersWithFullName();

}
