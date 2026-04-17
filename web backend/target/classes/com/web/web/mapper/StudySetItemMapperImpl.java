package com.web.web.mapper;

import com.web.web.dto.request.StudySetItemRequest;
import com.web.web.dto.response.StudySetItemResponse;
import com.web.web.entity.StudySet;
import com.web.web.entity.StudySetItem;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-12T19:24:32+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class StudySetItemMapperImpl implements StudySetItemMapper {

    @Override
    public void updateEntityFromDto(StudySetItemRequest dto, StudySetItem entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getConcept() != null ) {
            entity.setConcept( dto.getConcept() );
        }
        if ( dto.getDefine() != null ) {
            entity.setDefine( dto.getDefine() );
        }
    }

    @Override
    public StudySetItemResponse toDTO(StudySetItem t) {
        if ( t == null ) {
            return null;
        }

        StudySetItemResponse studySetItemResponse = new StudySetItemResponse();

        studySetItemResponse.setStudySetId( tStudySetId( t ) );
        studySetItemResponse.setId( t.getId() );
        studySetItemResponse.setConcept( t.getConcept() );
        studySetItemResponse.setDefine( t.getDefine() );
        studySetItemResponse.setImageSource( t.getImageSource() );

        return studySetItemResponse;
    }

    private Integer tStudySetId(StudySetItem studySetItem) {
        StudySet studySet = studySetItem.getStudySet();
        if ( studySet == null ) {
            return null;
        }
        return studySet.getId();
    }
}
