package com.web.web.mapper;

import com.web.web.dto.response.VipUserResponse;
import com.web.web.entity.User;
import com.web.web.entity.VipUser;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-12T19:24:32+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class VipUserMapperImpl implements VipUserMapper {

    @Override
    public VipUserResponse toDTO(VipUser vu) {
        if ( vu == null ) {
            return null;
        }

        VipUserResponse vipUserResponse = new VipUserResponse();

        vipUserResponse.setUserId( vuUserId( vu ) );
        vipUserResponse.setUserName( vuUserUsername( vu ) );
        vipUserResponse.setId( vu.getId() );
        vipUserResponse.setExpired( vu.getExpired() );
        vipUserResponse.setPayValue( vu.getPayValue() );
        vipUserResponse.setLocale( vu.getLocale() );

        return vipUserResponse;
    }

    private Integer vuUserId(VipUser vipUser) {
        User user = vipUser.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getId();
    }

    private String vuUserUsername(VipUser vipUser) {
        User user = vipUser.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getUsername();
    }
}
