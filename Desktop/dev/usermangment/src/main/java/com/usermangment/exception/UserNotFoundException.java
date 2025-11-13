package com.usermangment.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class UserNotFoundException extends RuntimeException {

    private String massage;
    private static final Long serial_number=23456789L;
}
