package auth_service.auth.controller;

import auth_service.auth.dto.LoginDto;
import auth_service.auth.dto.RegisterDto;
import auth_service.auth.security.JwtService;
import auth_service.auth.service.AuthService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;
    private final JwtService jwtService;

    public AuthController(
            AuthService service,
            JwtService jwtService){

        this.service = service;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public String register(
            @Valid
            @RequestBody RegisterDto dto){

        return service.register(dto);
    }

    @PostMapping("/login")
    public String login(
            @RequestBody LoginDto dto){

        return service.login(dto);
    }

    @GetMapping("/validate")
    public String validate(
            @RequestHeader("Authorization")
            String token){

        token = token.replace(
                "Bearer ",
                ""
        );

        return jwtService.validateToken(token)
                ? "Valid Token"
                : "Invalid Token";
    }
}