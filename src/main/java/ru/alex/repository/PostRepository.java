package ru.alex.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.alex.entity.Post;

@Repository
public interface PostRepository extends JpaRepository<Post,Integer>{

}
