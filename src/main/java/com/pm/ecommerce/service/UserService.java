package com.pm.ecommerce.service;

import com.pm.ecommerce.dto.AddressDTO;
import com.pm.ecommerce.dto.UserRequest;
import com.pm.ecommerce.dto.UserResponse;
import com.pm.ecommerce.entity.Address;
import com.pm.ecommerce.entity.User;
import com.pm.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<UserResponse> getAllUsers(){
        return userRepository.findAll().stream()
                .map(this::mapToUserResponse)
                .toList();
    }

    private UserResponse mapToUserResponse(User user){
        UserResponse res=new UserResponse();
        res.setFirstName(user.getFirstName());
        res.setLastName(user.getLastName());
        res.setEmail(user.getEmail());
        res.setPhone(user.getPhone());

        AddressDTO addressDTO=new AddressDTO();
        addressDTO.setCity(user.getAddress().getCity());
        addressDTO.setStreet(user.getAddress().getStreet());
        addressDTO.setPincode(user.getAddress().getPincode());
        res.setAddressDTO(addressDTO);
        return res;
    }


    public void saveUser(UserRequest userRequest){
        User user=updateUserFromRequest(userRequest);
        userRepository.save(user);
    }

    private User updateUserFromRequest(UserRequest userReq){
        User user=new User();
        user.setFirstName(userReq.getFirstName());
        user.setFirstName(userReq.getFirstName());
        user.setLastName(userReq.getLastName());
        user.setEmail(userReq.getEmail());
        user.setPhone(userReq.getPhone());
        Address address=new Address();
        address.setCity(userReq.getAddress().getCity());
        address.setStreet(userReq.getAddress().getStreet());
        address.setPincode(userReq.getAddress().getPincode());
        user.setAddress(address);
        return user;
    }
}