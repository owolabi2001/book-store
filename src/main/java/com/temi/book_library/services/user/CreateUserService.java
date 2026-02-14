package com.temi.book_library.services.user;

import com.temi.book_library.dto.CreateUserDto;
import com.temi.book_library.exceptions.ResourceConflictException;
import com.temi.book_library.model.Profile;
import com.temi.book_library.model.User;

import com.temi.book_library.repositories.UserRepository;
import com.temi.book_library.utils.SnowflakeIdGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class CreateUserService {
    private  final UserRepository userRepository;
    private  final SnowflakeIdGenerator snowflakesGenerator;

    public User execute(CreateUserDto data){
        log.info("Received request to create a new user with email: {}", data.getEmail());

        Optional<User> existingUser = this.userRepository.findByEmail(data.getEmail());

        existingUser
                .ifPresent((user)-> {throw new ResourceConflictException("User already exist");});

        //TODO: Password should be hashed with argon
        User newUser = new User(data.getEmail(),data.getPassword(), snowflakesGenerator.nextId() );

        Profile profile = new Profile(data.getFirstName(),snowflakesGenerator.nextId());
        profile.setPicture(data.getPicture());
        profile.setBio(data.getBio());
        profile.setLastName(data.getLastName());
        profile.setPhoneNumber(data.getPhoneNumber());

        newUser.setProfile(profile);

        return userRepository.save(newUser);
    }
}
