package com.web.web.mapper;

import com.web.web.dto.response.AccessFolderResponse;
import com.web.web.entity.AccessFolder;
import com.web.web.entity.Folder;
import com.web.web.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-12T19:24:31+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class AccessFolderMapperImpl implements AccessFolderMapper {

    @Override
    public AccessFolderResponse toDTO(AccessFolder af) {
        if ( af == null ) {
            return null;
        }

        AccessFolderResponse accessFolderResponse = new AccessFolderResponse();

        accessFolderResponse.setFolderId( afFolderId( af ) );
        accessFolderResponse.setUserId( afUserId( af ) );
        accessFolderResponse.setUsername( afUserUsername( af ) );
        accessFolderResponse.setFolderName( afFolderName( af ) );
        accessFolderResponse.setRole( af.getRole() );

        return accessFolderResponse;
    }

    private Integer afFolderId(AccessFolder accessFolder) {
        Folder folder = accessFolder.getFolder();
        if ( folder == null ) {
            return null;
        }
        return folder.getId();
    }

    private Integer afUserId(AccessFolder accessFolder) {
        User user = accessFolder.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getId();
    }

    private String afUserUsername(AccessFolder accessFolder) {
        User user = accessFolder.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getUsername();
    }

    private String afFolderName(AccessFolder accessFolder) {
        Folder folder = accessFolder.getFolder();
        if ( folder == null ) {
            return null;
        }
        return folder.getName();
    }
}
