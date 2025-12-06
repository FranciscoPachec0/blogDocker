package com.francisco.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "posts")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Post {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

    @NotBlank(message = "Title is required")
    @Size(min = 5, max = 200, message = "Title must be between 5 and 200 characters")
    @Column(nullable = false, length = 200)
	private String title;
    
    @NotBlank(message = "Content is required")
    @Size(min = 10, message = "Title must be at least 10 characters")
    @Column(nullable = false, columnDefinition = "TEXT")
	private String content;
    
    @Column(nullable = false)
	private String author;
    
    @Column(name = "created_at", nullable = false, updatable = false)
	private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
	private LocalDateTime updatedAt;
    
    @Column(name = "view_count")
	private Long viewCount;
	
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
