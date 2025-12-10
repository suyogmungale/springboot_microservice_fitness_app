package com.fitness.userservice;

import com.fitness.userservice.dto.UserResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepository userRepository;
    public @Nullable UserResponse register() {

//        if(userRepository.existsByEmail((register().getEmail()));

        User user = new User();
        user.setEmail(register().getEmail());
        user.setFirstName(register().getFirstName());
        user.setFirstName(register().getLastName());
        user.setPassword(register().getPassword());

        User savedUser = new User();
        UserResponse userResponse = new UserResponse();

        userResponse.setId(savedUser.getId());
        userResponse.setPassword(savedUser.getPassword());
        userResponse.setEmail(savedUser.getEmail());
        userResponse.setFirstName(savedUser.getFirstName());
        userResponse.setLastName(savedUser.getLastName());
        userResponse.setCreatedAt(savedUser.getCreatedAt());
        userResponse.setUpdatedAt(savedUser.getUpdatedAt());

        return userResponse;


    }
}
