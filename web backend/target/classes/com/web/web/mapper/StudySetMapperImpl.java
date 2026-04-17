package com.web.web.mapper;

import com.web.web.dto.request.StudySetRequest;
import com.web.web.dto.response.StudySetResponse;
import com.web.web.entity.Folder;
import com.web.web.entity.StudySet;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-12T19:24:31+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class StudySetMapperImpl implements StudySetMapper {

    @Override
    public void updateEntityFromDto(StudySetRequest dto, StudySet entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getName() != null ) {
            entity.setName( dto.getName() );
        }
    }

    @Override
    public StudySetResponse toDTO(StudySet ss) {
        if ( ss == null ) {
            return null;
        }

        StudySetResponse studySetResponse = new StudySetResponse();

        studySetResponse.setFolderId( ssFolderId( ss ) );
        studySetResponse.setFolderName( ssFolderName( ss ) );
        studySetResponse.setId( ss.getId() );
        studySetResponse.setName( ss.getName() );

        return studySetResponse;
    }

    private Integer ssFolderId(StudySet studySet) {
        Folder folder = studySet.getFolder();
        if ( folder == null ) {
            return null;
        }
        return folder.getId();
    }

    private String ssFolderName(StudySet studySet) {
        Folder folder = studySet.getFolder();
        if ( folder == null ) {
            return null;
        }
        return folder.getName();
    }
}
