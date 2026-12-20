package ru.alex.entity.dto.request;

import ru.alex.entity.Post;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class UpdatePostRequest {
    private final String author;
    private final int numberOfLikes;
    private final int numberOfDislikes;
    private final String title;

    public UpdatePostRequest(String author, int numberOfLikes, int numberOfDislikes, String title) {
        this.author = author;
        this.numberOfLikes = numberOfLikes;
        this.numberOfDislikes = numberOfDislikes;
        this.title = title;
    }
    public Post toEntity(int id, LocalDate creationDate){
        return new Post(
                id,
                author,
                creationDate,
                numberOfLikes,
                numberOfDislikes,
                title

        );
    }
}
