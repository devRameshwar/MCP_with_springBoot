package com.usermangment.controller;

import com.usermangment.dto.RestRequest;
import com.usermangment.dto.RestResponse;
import com.usermangment.entity.User;
import com.usermangment.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired()
    private UserService service;

    private static final Logger _LOGGER = LoggerFactory.getLogger(UserController.class);

    @ResponseBody
    @RequestMapping(method = RequestMethod.POST)
    ResponseEntity<RestResponse<User>> add(@RequestBody RestRequest<User> request) {
        _LOGGER.info("Add User data {}", request.getData());
        return ResponseEntity.ok(service.add(request));
    }

    @ResponseBody
    @RequestMapping(method = RequestMethod.GET)
    ResponseEntity<RestResponse<List<User>>> getAllUser() {
        _LOGGER.info("get All User ");
        return ResponseEntity.ok(service.getAllUser());
    }

    @ResponseBody
    @RequestMapping(path = "/{userId}", method = RequestMethod.GET)
    ResponseEntity<RestResponse<User>> findById(@PathVariable String userId) {
        _LOGGER.info("User ID : {}", userId);
        return ResponseEntity.ok(service.findById(userId));
    }

    @RequestMapping(method = RequestMethod.PUT)
    @ResponseBody
    ResponseEntity<RestResponse<String>> update(@RequestBody RestRequest<User> request) {
        _LOGGER.info("Update user data {}", request.getData());
        return ResponseEntity.ok(service.update(request));
    }

    @ResponseBody
    @RequestMapping(path = "/{userId}", method = RequestMethod.DELETE)
    ResponseEntity<RestResponse<String>> delete(@PathVariable String userId) {
        _LOGGER.info("delete user {}", userId);
        return ResponseEntity.ok(service.delete(userId));
    }


}
