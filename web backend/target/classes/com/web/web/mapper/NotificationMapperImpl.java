package com.web.web.mapper;

import com.web.web.dto.request.NotificationRequest;
import com.web.web.dto.response.NotificationResponse;
import com.web.web.entity.Notification;
import com.web.web.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-12T19:24:32+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class NotificationMapperImpl implements NotificationMapper {

    @Override
    public void updateEntityFromDto(NotificationRequest dto, Notification entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getUserId() != null ) {
            entity.setUser( mapUser( dto.getUserId() ) );
        }
        if ( dto.getNotification() != null ) {
            entity.setNotification( dto.getNotification() );
        }
    }

    @Override
    public NotificationResponse toDTO(Notification n) {
        if ( n == null ) {
            return null;
        }

        NotificationResponse notificationResponse = new NotificationResponse();

        notificationResponse.setUserId( nUserId( n ) );
        notificationResponse.setId( n.getId() );
        notificationResponse.setNotification( n.getNotification() );

        return notificationResponse;
    }

    private Integer nUserId(Notification notification) {
        User user = notification.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getId();
    }
}
