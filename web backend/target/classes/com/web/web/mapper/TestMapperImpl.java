package com.web.web.mapper;

import com.web.web.dto.request.TestRequest;
import com.web.web.dto.response.TestResponse;
import com.web.web.entity.StudySet;
import com.web.web.entity.Test;
import com.web.web.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-12T19:24:32+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class TestMapperImpl implements TestMapper {

    @Override
    public void updateEntityFromDto(TestRequest dto, Test entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getStudySetId() != null ) {
            entity.setStudySet( mapStudySet( dto.getStudySetId() ) );
        }
        if ( dto.getName() != null ) {
            entity.setName( dto.getName() );
        }
    }

    @Override
    public TestResponse toDTO(Test t) {
        if ( t == null ) {
            return null;
        }

        TestResponse testResponse = new TestResponse();

        testResponse.setStudySetId( tStudySetId( t ) );
        testResponse.setUserId( tUserId( t ) );
        testResponse.setId( t.getId() );
        testResponse.setName( t.getName() );
        testResponse.setSuccessPercent( t.getSuccessPercent() );

        return testResponse;
    }

    private Integer tStudySetId(Test test) {
        StudySet studySet = test.getStudySet();
        if ( studySet == null ) {
            return null;
        }
        return studySet.getId();
    }

    private Integer tUserId(Test test) {
        User user = test.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getId();
    }
}
