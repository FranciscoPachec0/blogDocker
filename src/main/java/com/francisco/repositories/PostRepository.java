package com.francisco.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.francisco.entities.Post;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

	@Query(value = "SELECT FROM Post WHERE author = ?1", nativeQuery = true)
	List<Post> findByAuthor(String author);
	
    @Query("SELECT p FROM Post p ORDER BY p.viewCount DESC")
    List<Post> findMostPopular();
    
    @Query("SELECT p FROM Post p ORDER BY p.createdAt DESC")
    List<Post> findRecent();

}
