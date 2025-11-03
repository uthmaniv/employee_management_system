package com.encentral.user.api;

import com.encentral.scaffold.commons.util.ApiResponse;
import com.encentral.user.model.*;

import java.util.List;

public interface IUserService {
    LoginResponse signIn(LoginRequest request);
    UserResponse addEmployee(String adminToken, UserRequest request);
    ApiResponse removeEmployee(String adminToken, Long employeeId);
    List<UserResponse> getEmployees(String adminToken);
    ApiResponse updatePassword(UpdatePasswordRequest request);
    String generatePin();
}
