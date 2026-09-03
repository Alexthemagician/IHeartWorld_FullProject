package com.myfirstapp.i_heart_world.dao;

import com.myfirstapp.i_heart_world.entity.GroupPost;
import com.myfirstapp.i_heart_world.entity.UserPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.Optional;

@CrossOrigin("https://iheart-world.com")
public interface GroupPostRepository extends JpaRepository<GroupPost, Long> {

}