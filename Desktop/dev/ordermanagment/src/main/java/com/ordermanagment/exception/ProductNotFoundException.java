package com.ordermanagment.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class ProductNotFoundException extends RuntimeException {
    public static final Double serialNumber=4567890876d;
    public String massage;
}
