package com.temi.book_library.controllers;

import com.temi.book_library.dto.CreateUserDto;
import com.temi.book_library.response.ApiResponse;
import com.temi.book_library.services.user.CreateUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("user")
public class UserController {
    private final CreateUserService createUserService;

    @GetMapping("")
    public ResponseEntity<?> sayHello(){
        return ResponseEntity.ok("Hello there we are right here with you");
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse> createUser(@RequestBody @Valid CreateUserDto userDetails){
        var user = createUserService.execute(userDetails);

        return ResponseEntity.ok(new ApiResponse("User successfully created", user));
    }
}
