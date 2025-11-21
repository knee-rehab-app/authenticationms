package com.knee_rehab.authenticationms.rest;

import com.knee_rehab.authenticationms.dto.ResponseDTO;
import com.knee_rehab.authenticationms.dto.UserDTO;
import com.knee_rehab.authenticationms.dto.UserMsDTO;
import com.knee_rehab.authenticationms.responses.GeneralResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "user-service")
public interface UserServiceClient {

    @GetMapping("/userms/user/getByEmail")
    ResponseDTO<UserMsDTO> findUserByEmail(@RequestParam("email") String email);
}
