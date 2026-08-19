package com.pm.ecommerce.dto;

import lombok.Data;

@Data
public class AddressDTO {
    private String street;
    private String city;
    private String pincode;
}
