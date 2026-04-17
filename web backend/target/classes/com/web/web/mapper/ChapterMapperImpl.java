package com.web.web.mapper;

import com.web.web.dto.request.ChapterRequest;
import com.web.web.dto.response.ChapterResponse;
import com.web.web.entity.Chapter;
import com.web.web.entity.TextBook;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-12T19:24:32+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class ChapterMapperImpl implements ChapterMapper {

    @Override
    public void updateEntityFromDto(ChapterRequest dto, Chapter entity) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getName() != null ) {
            entity.setName( dto.getName() );
        }
    }

    @Override
    public ChapterResponse toDTO(Chapter t) {
        if ( t == null ) {
            return null;
        }

        ChapterResponse chapterResponse = new ChapterResponse();

        chapterResponse.setTextBookId( tTextBookId( t ) );
        chapterResponse.setTextBookName( tTextBookName( t ) );
        chapterResponse.setId( t.getId() );
        chapterResponse.setName( t.getName() );
        chapterResponse.setSolveFile( t.getSolveFile() );

        return chapterResponse;
    }

    private Integer tTextBookId(Chapter chapter) {
        TextBook textBook = chapter.getTextBook();
        if ( textBook == null ) {
            return null;
        }
        return textBook.getId();
    }

    private String tTextBookName(Chapter chapter) {
        TextBook textBook = chapter.getTextBook();
        if ( textBook == null ) {
            return null;
        }
        return textBook.getName();
    }
}
