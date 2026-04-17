package com.web.web.mapper;

import com.web.web.dto.request.UserInClassRequest;
import com.web.web.dto.response.UserInClassResponse;
import com.web.web.entity.Class;
import com.web.web.entity.User;
import com.web.web.entity.UserInClass;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-12T19:24:31+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class UserInClassMapperImpl implements UserInClassMapper {

    @Override
    public void updateEntityFromDto(UserInClassRequest dto, UserInClass entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getClassId() != null ) {
            entity.setClasss( mapClass( dto.getClassId() ) );
        }
        if ( dto.getUserId() != null ) {
            entity.setUser( mapUser( dto.getUserId() ) );
        }
    }

    @Override
    public UserInClassResponse toDTO(UserInClass uic) {
        if ( uic == null ) {
            return null;
        }

        UserInClassResponse userInClassResponse = new UserInClassResponse();

        userInClassResponse.setClassId( uicClasssId( uic ) );
        userInClassResponse.setUserId( uicUserId( uic ) );
        userInClassResponse.setUsername( uicUserUsername( uic ) );
        userInClassResponse.setClassName( uicClasssName( uic ) );
        userInClassResponse.setRole( uic.getRole() );

        return userInClassResponse;
    }

    private Integer uicClasssId(UserInClass userInClass) {
        Class classs = userInClass.getClasss();
        if ( classs == null ) {
            return null;
        }
        return classs.getId();
    }

    private Integer uicUserId(UserInClass userInClass) {
        User user = userInClass.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getId();
    }

    private String uicUserUsername(UserInClass userInClass) {
        User user = userInClass.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getUsername();
    }

    private String uicClasssName(UserInClass userInClass) {
        Class classs = userInClass.getClasss();
        if ( classs == null ) {
            return null;
        }
        return classs.getName();
    }
}
