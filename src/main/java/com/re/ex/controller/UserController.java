package com.re.ex.controller;

import com.re.ex.dto.RoleUpdateRequest;
import com.re.ex.dto.UserResponse;
import com.re.ex.entity.User;
import com.re.ex.repository.UserRepository;
import com.re.ex.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getMe(Authentication authentication) {
        User currentUser = getCurrentUser(authentication);
        return ResponseEntity.ok(userService.getCurrentUser(currentUser));
    }

    @PutMapping("/{id}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> updateUserRole(@PathVariable Long id,
                                                        @Valid @RequestBody RoleUpdateRequest request,
                                                        Authentication authentication) {
        User currentUser = getCurrentUser(authentication);
        return ResponseEntity.ok(userService.changeUserRole(id, request, currentUser));
    }

    private User getCurrentUser(Authentication authentication) {
        String email = authentication.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
