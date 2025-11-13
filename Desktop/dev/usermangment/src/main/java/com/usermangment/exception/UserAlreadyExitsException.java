package com.usermangment.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class UserAlreadyExitsException extends RuntimeException {

    private String massage;
    private static  final Long serial_number =12345678765_87L;
}
