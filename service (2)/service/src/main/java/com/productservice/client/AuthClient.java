package com.productservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(
        name="AUTH-SERVICE"
)
public interface AuthClient {

    @GetMapping("/auth/validate")
    String validateToken(
            @RequestHeader(
                    "Authorization"
            ) String token
    );

}