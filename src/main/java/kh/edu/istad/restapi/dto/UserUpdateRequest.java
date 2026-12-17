package kh.edu.istad.restapi.dto;

public record UserUpdateRequest(
        String name,
        Boolean isActive
) {
}
