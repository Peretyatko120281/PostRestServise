package ru.alex.entity.dto.request;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import ru.alex.entity.Post;

import java.time.LocalDate;

public class CreatePostRequest {
    private final String author;
    private final String title;

    @JsonCreator
    public CreatePostRequest(
            @JsonProperty("author") String author,
            @JsonProperty("title") String title) {
        this.author = author;
        this.title = title;
    }


    public Post toEntity(){
        return new Post(
                author,
                LocalDate.now(),
                0,
                0,
                title);
    }
}
