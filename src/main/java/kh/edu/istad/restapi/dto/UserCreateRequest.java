package kh.edu.istad.restapi.dto;

public record UserCreateRequest(
        String username,
        String password,
        String email,
        Boolean isActive

) {
}
