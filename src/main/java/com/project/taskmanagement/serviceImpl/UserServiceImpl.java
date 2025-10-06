package com.project.taskmanagement.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.project.taskmanagement.entity.Users;
import com.project.taskmanagement.payload.UserDto;
import com.project.taskmanagement.repo.UserRepository;
import com.project.taskmanagement.service.UserService;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;


    @Override
    public UserDto createUser(UserDto userDto) {
    	userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));
        Users userEntity = userDtoToEntity(userDto);
        Users savedUser = userRepository.save(userEntity);
        return entityToUserDto(savedUser);
    }

    private Users userDtoToEntity(UserDto userDto) {
        Users user = new Users();
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        return user;
    }

    private UserDto entityToUserDto(Users user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPassword(user.getPassword());
        return dto;
    }


}


