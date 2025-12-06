package com.francisco.controlleres;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.francisco.dtos.PostRequest;
import com.francisco.entities.Post;
import com.francisco.services.PostService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/posts")
//@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PostController {

	@Autowired
	private PostService postService;
	
    @PostMapping
    public ResponseEntity<Post> createPost(@Valid @RequestBody Post request) {
        Post response = postService.createPost(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping
    public ResponseEntity<List<Post>> getAllPosts() {
    	List<Post> posts = postService.getAllPosts();
        return ResponseEntity.ok(posts);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable Long id) {
    	Post post = postService.getPostById(id);
        return ResponseEntity.ok(post);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost(
            @PathVariable Long id,
            @Valid @RequestBody PostRequest request) {
    	Post response = postService.updatePost(id, request);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/popular")
    public ResponseEntity<List<Post>> getMostPopular() {
        List<Post> posts = postService.getMostPopular();
        return ResponseEntity.ok(posts);
    }
}
