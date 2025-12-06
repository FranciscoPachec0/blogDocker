package com.francisco.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.francisco.dtos.PostRequest;
import com.francisco.entities.Post;
import com.francisco.repositories.PostRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class PostService {

	@Autowired
	private PostRepository postRepo;
	
    @Transactional
    @CacheEvict(value = "posts", allEntries = true)
	public Post createPost(Post request) {
    	log.info("Creating post: {}", request.getTitle());

    	return postRepo.save(request);
	}
    
    @Cacheable(value = "posts", key = "'all'")
    public List<Post> getAllPosts() {
        log.info("Fetching all posts");
        
        return postRepo.findAll();
    }
    
    @Transactional
    public Post getPostById(Long id) {
        log.info("Fetching post by id: {}", id);
        
        Post post = postRepo.findById(id).orElseThrow(() -> new RuntimeException("Post not found"));
        post.setViewCount(post.getViewCount() + 1);
        
        postRepo.save(post);
        
        return post;
    }
    
    @Transactional
    @CacheEvict(value = "posts", allEntries = true)
	public Post updatePost(Long id, PostRequest request) {
    	log.info("Update post id: {}", id);

        Post post = postRepo.findById(id).orElseThrow(() -> new RuntimeException("Post not found"));
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setAuthor(request.getAuthor());
        
    	return postRepo.save(post);
	}
    
    @Transactional
    @CacheEvict(value = "posts", allEntries = true)
	public void deletePost(Long id) {
    	log.info("Delete post id: {}", id);
    	
    	postRepo.deleteById(id);
	}
    
    @Cacheable(value = "posts", key = "'popular'")
    public List<Post> getMostPopular() {
        log.info("Fetching most popular posts");
                
        return postRepo.findMostPopular().stream().limit(10).collect(Collectors.toList());
    }
}
