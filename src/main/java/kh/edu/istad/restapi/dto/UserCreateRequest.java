package kh.edu.istad.restapi.dto;

import jakarta.validation.constraints.NotBlank;

public record UserCreateRequest(
        @NotBlank (message = "Username is required")
        String username,

        @NotBlank (message = "Password must be include with symbol, 5-10 character and number")
        String password,

        @NotBlank
        String email,

        Boolean isActive

){

}
