package com.myfirstapp.i_heart_world.controllers;

import com.myfirstapp.i_heart_world.dao.UserPostRepository;
import com.myfirstapp.i_heart_world.entity.UserPost;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class PostControllerTest {

    @InjectMocks
    private PostController postController;

    @Mock
    private UserPostRepository userPostRepository;

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @DisplayName("Test for creating a post")
    @Test
    public void createPost() {
        UserPost userPost = new UserPost();
        userPost.setPostId(1L);
        userPost.setUserId("worldmaster");
        userPost.setPostCategory("General");
        userPost.setPostTitle("Test Title");
        userPost.setPostText("This is a test post.");
        userPost.setPostImgUrl("https://res.cloudinary.com/dpevuiym0/image/upload/v1755036092/iheartworld_storage/pixel-art-old-bearded-wizard-260nw-2352003815_kve05q.webp");
        userPost.setPostVideoUrl("https://www.youtube.com/watch?v=QNYT9wVwQ8A&list=RDQNYT9wVwQ8A&start_radio=1");

        given(userPostRepository.save(userPost)).willReturn(userPost);
        UserPost savedPost = postController.createPost(userPost);
        assertNotNull(savedPost);
        assertThat(savedPost.getPostId()).isEqualTo(userPost.getPostId());
        assertThat(savedPost.getUserId()).isEqualTo(userPost.getUserId());
        assertThat(savedPost.getPostCategory()).isEqualTo(userPost.getPostCategory());
        assertThat(savedPost.getPostTitle()).isEqualTo(userPost.getPostTitle());
        assertThat(savedPost.getPostText()).isEqualTo(userPost.getPostText());
        assertThat(savedPost.getPostImgUrl()).isEqualTo(userPost.getPostImgUrl());
        assertThat(savedPost.getPostVideoUrl()).isEqualTo(userPost.getPostVideoUrl());
    }

    @DisplayName("Test for getting post info by postId")
    @Test
    public void getUserPostById() {
        UserPost userPost = new UserPost();
        userPost.setPostId(1L);
        userPost.setUserId("worldmaster");
        userPost.setPostCategory("General");
        userPost.setPostTitle("Test Title");
        userPost.setPostText("This is a test post.");
        userPost.setPostImgUrl("https://res.cloudinary.com/dpevuiym0/image/upload/v1755036092/iheartworld_storage/pixel-art-old-bearded-wizard-260nw-2352003815_kve05q.webp");
        userPost.setPostVideoUrl("https://www.youtube.com/watch?v=QNYT9wVwQ8A&list=RDQNYT9wVwQ8A&start_radio=1");


        given(userPostRepository.findById(1L)).willReturn(Optional.of(userPost));
        given(userPostRepository.findById(2L)).willReturn(Optional.empty());

        ResponseEntity<UserPost> fetchedPost = postController.getUserPostById(1L);
        ResponseEntity<UserPost> fetchedPost2 = postController.getUserPostById(2L);

        assertNotNull(fetchedPost);
        assertThat(fetchedPost.getStatusCodeValue()).isEqualTo(200);
        assertThat(fetchedPost.getBody().getPostId()).isEqualTo(1L);
        assertThat(fetchedPost.getBody().getUserId()).isEqualTo(userPost.getUserId());
        assertThat(fetchedPost.getBody().getPostCategory()).isEqualTo(userPost.getPostCategory());
        assertThat(fetchedPost.getBody().getPostTitle()).isEqualTo(userPost.getPostTitle());
        assertThat(fetchedPost.getBody().getPostText()).isEqualTo(userPost.getPostText());
        assertThat(fetchedPost.getBody().getPostImgUrl()).isEqualTo(userPost.getPostImgUrl());
        assertThat(fetchedPost.getBody().getPostVideoUrl()).isEqualTo(userPost.getPostVideoUrl());

        assertThat(fetchedPost2.getStatusCodeValue()).isEqualTo(404);
        assertThat(fetchedPost2.getBody()).isNull();
    }


}