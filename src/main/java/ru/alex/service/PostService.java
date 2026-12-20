package ru.alex.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.alex.entity.Post;
import ru.alex.entity.dto.PostDto;
import ru.alex.entity.dto.PostsContainerDto;
import ru.alex.entity.dto.request.CreatePostRequest;
import ru.alex.entity.dto.request.UpdatePostRequest;
import ru.alex.repository.PostRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class PostService {
    private final PostRepository postRepository;

    @Autowired
    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }
    public PostsContainerDto findAll(){
        List<PostDto> posts = postRepository.findAll().stream()
                .map(Post::toPostDto).toList();
        return new PostsContainerDto(posts);
    }
    public PostDto findById(int id){
        return postRepository.findById(id)
                .map(Post::toPostDto)
                .orElseThrow(()->new IllegalArgumentException("Post with id" + id + "not found"));
    }
    public PostDto save(CreatePostRequest request){
        Post post = request.toEntity();
        return postRepository.save(post).toPostDto();
    }
    public PostDto update(int id, UpdatePostRequest request){
        return postRepository.findById(id)
                .map(existingPost->{
                    Post updetedPost = request.toEntity(existingPost.getId(),existingPost.getCreationDate());
                    return postRepository.save(updetedPost).toPostDto();
                })
                .orElseThrow(()->new IllegalArgumentException("Post with id" + id + "not found"));
    }

    public void delete(int id){
        postRepository.deleteById(id);
    }
}
