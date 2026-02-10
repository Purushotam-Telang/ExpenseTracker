package com.purushotam.ExpenseTracker.Services;

import com.purushotam.ExpenseTracker.DTO.UserDTO;
import com.purushotam.ExpenseTracker.Entities.UserEntity;
import com.purushotam.ExpenseTracker.Exceptions.ResourceNotFoundException;
import com.purushotam.ExpenseTracker.Repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public UserService(UserRepository userRepository, ModelMapper modelMapper){
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }

    public List<UserDTO> getAllUserProfiles() {
        List<UserEntity> allUserProfiles = userRepository.findAll();

        return allUserProfiles.stream()
                .map(userEntity -> modelMapper.map(userEntity, UserDTO.class))
                .collect(Collectors.toList());

    }

    public UserDTO createNewUser(UserDTO newUser) {
        UserEntity createdUser = userRepository.save(modelMapper.map(newUser,UserEntity.class));
        return modelMapper.map(createdUser, UserDTO.class);
    }

    public void isExistsByUserId(Long userId) {
        boolean exists = userRepository.existsById(userId);
        if(!exists) throw new ResourceNotFoundException("User not found with id: "+userId);
    }

    public UserDTO getUserProfile(Long userId) {
        isExistsByUserId(userId);

        return modelMapper.map(userRepository.findById(userId),UserDTO.class);

    }

    public UserDTO updateUserProfile(Long userId, Map<String, Object> updateUser) {
        isExistsByUserId(userId);

        UserEntity userEntity = userRepository.findById(userId).get();

        updateUser.forEach((field, value) -> {
            Field fieldToBeUpdated = ReflectionUtils.getRequiredField(UserEntity.class, field);
            fieldToBeUpdated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdated, userEntity, value);
        });
        return modelMapper.map(userRepository.save(userEntity), UserDTO.class);
    }
}
