package ru.alex.entity;

import jakarta.persistence.*;
import ru.alex.entity.dto.PostDto;

import java.time.LocalDate;

@Entity
@Table(name = "posts")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "author", nullable = false, length = 30)
    private String author;

    @Column(name = "creation_date", nullable = false)
    private LocalDate creationDate;

    @Column(name = "number_of_likes", nullable = false)
    private int numberOfLikes;

    @Column(name="number_of_dislikes", nullable = false)
    private int numberOfDislikes;

    @Column(name = "title", nullable = false, length = 100)
    private String title;

    public Post() {
    }

    public Post(int id, String author, LocalDate creationDate, int numberOfLikes, int numberOfDislikes, String title) {
        this.id = id;
        this.author = author;
        this.creationDate = creationDate;
        this.numberOfLikes = numberOfLikes;
        this.numberOfDislikes = numberOfDislikes;
        this.title = title;
    }

    public Post(String author, LocalDate creationDate, int numberOfLikes, int numberOfDislikes, String title) {
        this.author = author;
        this.creationDate = creationDate;
        this.numberOfLikes = numberOfLikes;
        this.numberOfDislikes = numberOfDislikes;
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public int getNumberOfLikes() {
        return numberOfLikes;
    }

    public void setNumberOfLikes(int numberOfLikes) {
        this.numberOfLikes = numberOfLikes;
    }

    public int getNumberOfDislikes() {
        return numberOfDislikes;
    }

    public void setNumberOfDislikes(int numberOfDislikes) {
        this.numberOfDislikes = numberOfDislikes;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public PostDto toPostDto(){
        return new PostDto(
                id,
                author,
                creationDate.atStartOfDay().toLocalDate(),
                numberOfLikes,
                numberOfDislikes,
                title);
    }
}
