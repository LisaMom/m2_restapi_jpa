package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.UserCreateRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    // YOUR LOGIC
    Page<UserResponse> getAllUserWithPagination(int pageNumber, int pageSize);

    UserResponse getById(UUID id);


    UserResponse create(UserCreateRequest userCreateRequest);
}
