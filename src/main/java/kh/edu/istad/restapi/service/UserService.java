package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.UserResponse;
import kh.edu.istad.restapi.model.User;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserService {

    // YOUR LOGIC
    Page<UserResponse> getAllUserWithPagination(int pageNumber, int pageSize);

    UserResponse getById(UUID id);

    void deleteById(UUID id);

    UserResponse findByName(String name);

    UserResponse updateByNameAndActive(
            String name,
            Boolean isActive
    );

}
