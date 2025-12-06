package com.francisco.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PostRequest {
    @NotBlank(message = "Title is required")
    @Size(min = 5, max = 200)
    private String title;
    
    @NotBlank(message = "Content is required")
    @Size(min = 10)
    private String content;
    
    @NotBlank(message = "Author is required")
    private String author;
}