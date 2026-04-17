package com.web.web.mapper;

import com.web.web.dto.request.FolderRequest;
import com.web.web.dto.response.FolderResponse;
import com.web.web.entity.Class;
import com.web.web.entity.Folder;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-12T19:24:32+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class FolderMapperImpl implements FolderMapper {

    @Override
    public void updateEntityFromDto(FolderRequest dto, Folder entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getClassId() != null ) {
            entity.setBelongToClass( mapClass( dto.getClassId() ) );
        }
        if ( dto.getName() != null ) {
            entity.setName( dto.getName() );
        }
        if ( dto.getIsPrivate() != null ) {
            entity.setIsPrivate( dto.getIsPrivate() );
        }
    }

    @Override
    public FolderResponse toDTO(Folder f) {
        if ( f == null ) {
            return null;
        }

        FolderResponse folderResponse = new FolderResponse();

        folderResponse.setClassId( fBelongToClassId( f ) );
        folderResponse.setId( f.getId() );
        folderResponse.setName( f.getName() );
        folderResponse.setIsPrivate( f.getIsPrivate() );

        return folderResponse;
    }

    private Integer fBelongToClassId(Folder folder) {
        Class belongToClass = folder.getBelongToClass();
        if ( belongToClass == null ) {
            return null;
        }
        return belongToClass.getId();
    }
}
