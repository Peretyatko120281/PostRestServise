package ru.alex.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import ru.alex.entity.Post;
import ru.alex.entity.dto.PostDto;
import ru.alex.entity.dto.PostsContainerDto;
import ru.alex.entity.dto.request.CreatePostRequest;
import ru.alex.entity.dto.request.UpdatePostRequest;
import ru.alex.service.PostService;

@RestController
@RequestMapping("/api")
public class PostController {
    private final PostService postService;

    @Autowired
    public PostController(PostService postService) {
        this.postService = postService;
    }


    @GetMapping("/posts")
    public PostsContainerDto findAll(){
        return postService.findAll();
    }


    @GetMapping("/posts/{id}")
    public PostDto finById(@PathVariable int id){
        return postService.findById(id);
    }


    @PostMapping("/posts")
    public PostDto save(@RequestBody CreatePostRequest request){
        return postService.save(request);

    }


    @PutMapping("/posts/{id}")
    public PostDto update(@PathVariable int id, @RequestBody UpdatePostRequest request){
        return postService.update(id, request);

    }


    @DeleteMapping("/posts/{id}")
    public void delete(@PathVariable int id){
        postService.delete(id);

    }
}
