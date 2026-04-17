package com.web.web.mapper;

import com.web.web.dto.request.ClassRequest;
import com.web.web.dto.response.ClassResponse;
import com.web.web.entity.Class;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-12T19:24:31+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class ClassMapperImpl implements ClassMapper {

    @Override
    public void updateEntityFromDto(ClassRequest dto, Class entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getName() != null ) {
            entity.setName( dto.getName() );
        }
    }

    @Override
    public ClassResponse toDTO(Class c) {
        if ( c == null ) {
            return null;
        }

        ClassResponse classResponse = new ClassResponse();

        classResponse.setId( c.getId() );
        classResponse.setName( c.getName() );

        return classResponse;
    }
}
