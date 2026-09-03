package com.myfirstapp.i_heart_world.dao;

import com.myfirstapp.i_heart_world.entity.UserPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.Optional;

@CrossOrigin("https://iheart-world.com")
public interface UserPostRepository extends JpaRepository<UserPost, Long> {


    Optional<UserPost> findByPostCategory(String category);
}
