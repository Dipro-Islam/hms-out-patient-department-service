package com.egen.hsms.common.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.egen.hsms.common.dto.UserDto;
import com.egen.hsms.common.entity.User;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.SharedResponse;
import com.egen.hsms.common.proxy.AdminServiceProxy;
import com.egen.hsms.common.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final AdminServiceProxy adminServiceProxy;

    @Autowired
    public UserService( UserRepository userRepository,
    					AdminServiceProxy adminServiceProxy) {
        this.userRepository = userRepository;
        this.adminServiceProxy = adminServiceProxy;
    }
    
    public Page<UserDto> findAll() throws Exception{
    	
    	return userRepository.findAll(PageRequest.of(0, 10))
    						   .map(obj->new ModelMapper().map(obj, UserDto.class));
    	
		
    }

    public List<UserDto> getActiveUserList() {
        return userRepository.findAllByStatus(1).stream()
                .map(user -> new ModelMapper().map(user, UserDto.class))
                .collect(Collectors.toList());
    }

    public void changeUserStatus(Long id) {

        Optional<User> userOptional = userRepository.findById(id);

        if(userOptional.isPresent()) {
            throw new NotFoundException(String.format("User not found with id [%s]", id));
        }

        userOptional.ifPresent(user -> {
            user.setStatus(0);
            userRepository.save(user);
        });
    }

}
