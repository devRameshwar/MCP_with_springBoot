package com.usermangment.service;

import com.usermangment.dto.RestRequest;
import com.usermangment.dto.RestResponse;
import com.usermangment.entity.User;

import java.util.List;

public interface UserService {

    RestResponse<User> add(RestRequest<User> request);

    RestResponse<List<User>> getAllUser();

    RestResponse<User> findById(String userId);

    RestResponse<String> update(RestRequest<User> request);

    RestResponse<String> delete(String userId);
}
