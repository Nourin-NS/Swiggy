package com.ust.swiggy.dto;
import lombok.*;

@Data
public class AddressDto {
    private int streetId;
    private String firstName;
    private String lastName;
    private int pinCode;
}
