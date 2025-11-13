package com.usermangment.mapping;

import com.usermangment.dto.RestRequest;
import com.usermangment.entity.User;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class RequestToEntity {

    public User getUser(RestRequest<User> request) {
        User user = new User();
        user.setEmail(request.getData().getEmail());
        user.setPassword(request.getData().getPassword());
        user.setDeleted(false);
        user.setUserName(request.getData().getUserName());

        return user;
    }
}
