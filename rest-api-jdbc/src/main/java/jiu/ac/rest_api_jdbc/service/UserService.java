package jiu.ac.rest_api_jdbc.service;

import jiu.ac.rest_api_jdbc.model.User;
import jiu.ac.rest_api_jdbc.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(int id) {
        User user = userRepository.findById(id);
        String newUsername = user.getUsername() + "_checked";
        user.setUsername(newUsername);
        return user;
    }

    public int addUser(User user) {
        return userRepository.save(user);
    }

    public int updateUser(User user) {
        return userRepository.update(user);
    }

    public int deleteUser(int id) {
        return userRepository.delete(id);
    }
}
