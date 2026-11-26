package kh.edu.istad.restapi.dto;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String name,
        String password,
        String email,
        Boolean isActive

) {

}
