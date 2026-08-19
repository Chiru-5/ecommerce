package com.pm.ecommerce.dto;

import com.pm.ecommerce.entity.Address;
import lombok.Data;

@Data
public class UserRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Address address;
}
