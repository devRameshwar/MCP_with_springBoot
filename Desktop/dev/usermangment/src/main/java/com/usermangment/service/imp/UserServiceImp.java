package com.usermangment.service.imp;

import com.usermangment.Constant.ExceptionMassageConstant;
import com.usermangment.dbHelper.UserDbHelper;
import com.usermangment.dto.RestRequest;
import com.usermangment.dto.RestResponse;
import com.usermangment.entity.User;
import com.usermangment.exception.SomethingWentWrongException;
import com.usermangment.exception.UserAlreadyExitsException;
import com.usermangment.exception.UserNotFoundException;
import com.usermangment.mapping.RequestToEntity;
import com.usermangment.service.UserService;
import com.usermangment.userEnums.Massage;
import com.usermangment.userEnums.Status;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImp implements UserService {

    @Autowired
    private RequestToEntity requestToEntity;
    @Autowired
    private UserDbHelper dbHelper;

    private static final Logger _LOGGER = LoggerFactory.getLogger(UserServiceImp.class);

    @Override
    public RestResponse<User> add(RestRequest<User> request) {

        if (dbHelper.findByEmail(request.getData().getEmail()).isPresent()) {
            throw new UserAlreadyExitsException(ExceptionMassageConstant.USER_ALREADY_EXITS);
        } else {
            User toSave = Optional.ofNullable(request.getData())
                    .orElseThrow(() -> new SomethingWentWrongException(ExceptionMassageConstant.SOMETHING_WENT_WRONG));
            User user = dbHelper.saveUser(toSave);
            if (user != null) {
                return new RestResponse<>(Massage.USER_ADDED, null, Status.SUCCESS.toString());
            } else {
                throw new SomethingWentWrongException(ExceptionMassageConstant.SOMETHING_WENT_WRONG);
            }
        }
    }

    @Override
    public RestResponse<List<User>> getAllUser() {
        List<User> users = dbHelper.getAllUsers().get();
        if (users != null) {
            return new RestResponse<>(Massage.ALL_USER, users, Status.SUCCESS.toString());
        } else {
            throw new SomethingWentWrongException(ExceptionMassageConstant.SOMETHING_WENT_WRONG);
        }
    }

    @Override
    public RestResponse<User> findById(String userId) {
        User user = dbHelper.findById(userId).orElseThrow(() -> new UserNotFoundException(ExceptionMassageConstant.USER_NOT_FOUND));
        return new RestResponse<>(Massage.USER_FOUND, user, Status.SUCCESS.toString());
    }

    @Override
    public RestResponse<String> update(RestRequest<User> request) {
        User user = dbHelper.findById(request.getData().getUserId().toString()).orElseThrow(() ->
                new UserNotFoundException(ExceptionMassageConstant.USER_NOT_FOUND));
        User update = request.getData();
        _LOGGER.info("getDataByTable {}", user);
        if (update != null) {
            user.setUserName(update.getUserName());
            user.setEmail(update.getEmail());
            //user.setPassword(user.getPassword());
            _LOGGER.info("afterSet {}", user);
            int updated = dbHelper.update(user);
            if (updated > 0) {
                return new RestResponse<>(Massage.USER_UPDATED, null, Status.SUCCESS.toString());
            } else {
                throw new UserNotFoundException(ExceptionMassageConstant.USER_NOT_FOUND);
            }
        } else {
            throw new SomethingWentWrongException(ExceptionMassageConstant.SOMETHING_WENT_WRONG);
        }

    }

    @Override
    public RestResponse<String> delete(String userId) {
        User user = dbHelper.findById(userId).orElseThrow(() ->
                new UserNotFoundException(ExceptionMassageConstant.USER_NOT_FOUND));
        int deleted = dbHelper.delete(user);
        if (deleted > 0) {
            return new RestResponse<>(Massage.USER_DELETED_SUCCESSFULLY, null, Status.SUCCESS.toString());
        } else {
            throw new SomethingWentWrongException(ExceptionMassageConstant.SOMETHING_WENT_WRONG);
        }
    }
}
