package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.UserCreateRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import kh.edu.istad.restapi.dto.UserUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface UserService {

    /**
     * Delete an existing user by ID
     */
    void deleteById(UUID id);


    /**
     * Update an existing user by ID
     */

    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest);

    /**
     * Create a new user
     */
    UserResponse create(UserCreateRequest userCreateRequest);


    /**
     * Get all users with pagination
     * @param pageNumber is the page number to retrieve
     * @param pageSize is the number of users to retrieve per page
     * @return Page of UserResponse
     */
    Page<UserResponse> getAllUserWithPaging(int pageNumber, int pageSize);

    // YOUR LOGIC
    List<UserResponse> getAll();

    UserResponse getById(UUID id);

    boolean existsByUsername(String username);

}
