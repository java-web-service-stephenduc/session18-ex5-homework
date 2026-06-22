package com.re.ex.service;

import com.re.ex.dto.RoleUpdateRequest;
import com.re.ex.dto.UserResponse;
import com.re.ex.entity.User;
import com.re.ex.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private static final Set<String> VALID_ROLES = Set.of("ROLE_USER", "ROLE_STAFF", "ROLE_ADMIN");

    @Transactional
    public UserResponse changeUserRole(Long targetUserId, RoleUpdateRequest request, User currentUser) {
        if (currentUser.getId().equals(targetUserId)) {
            throw new RuntimeException("Cannot change your own role");
        }

        User targetUser = userRepository.findById(targetUserId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + targetUserId));

        String newRole = request.getRole();
        if (!newRole.startsWith("ROLE_")) {
            newRole = "ROLE_" + newRole;
        }
        if (!VALID_ROLES.contains(newRole)) {
            throw new RuntimeException("Invalid role: " + request.getRole());
        }

        targetUser.setRole(newRole);
        userRepository.save(targetUser);

        return toUserResponse(targetUser);
    }

    public UserResponse getCurrentUser(User currentUser) {
        return toUserResponse(currentUser);
    }

    private UserResponse toUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .build();
    }
}
