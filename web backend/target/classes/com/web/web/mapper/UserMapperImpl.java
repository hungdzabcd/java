package com.web.web.mapper;

import com.web.web.dto.request.UserRequest;
import com.web.web.dto.response.UserResponse;
import com.web.web.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-12T19:24:32+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public void updateEntityFromDto(UserRequest dto, User entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getUsername() != null ) {
            entity.setUsername( dto.getUsername() );
        }
        if ( dto.getEmail() != null ) {
            entity.setEmail( dto.getEmail() );
        }
        if ( dto.getPassword() != null ) {
            entity.setPassword( dto.getPassword() );
        }
    }

    @Override
    public UserResponse toDTO(User u) {
        if ( u == null ) {
            return null;
        }

        UserResponse userResponse = new UserResponse();

        userResponse.setId( u.getId() );
        userResponse.setUsername( u.getUsername() );
        userResponse.setEmail( u.getEmail() );
        userResponse.setRole( u.getRole() );
        userResponse.setLoginBy( u.getLoginBy() );
        userResponse.setRegistered( u.getRegistered() );

        return userResponse;
    }
}
