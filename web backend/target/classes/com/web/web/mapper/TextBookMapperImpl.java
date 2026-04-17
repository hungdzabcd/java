package com.web.web.mapper;

import com.web.web.dto.response.TextBookResponse;
import com.web.web.entity.TextBook;
import com.web.web.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-12T19:24:32+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class TextBookMapperImpl implements TextBookMapper {

    @Override
    public TextBookResponse toDTO(TextBook book) {
        if ( book == null ) {
            return null;
        }

        TextBookResponse textBookResponse = new TextBookResponse();

        textBookResponse.setAuthorId( bookUserId( book ) );
        textBookResponse.setAuthorName( bookUserUsername( book ) );
        textBookResponse.setId( book.getId() );
        textBookResponse.setName( book.getName() );

        return textBookResponse;
    }

    private Integer bookUserId(TextBook textBook) {
        User user = textBook.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getId();
    }

    private String bookUserUsername(TextBook textBook) {
        User user = textBook.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getUsername();
    }
}
