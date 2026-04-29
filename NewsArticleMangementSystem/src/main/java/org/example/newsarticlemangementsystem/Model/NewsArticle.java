package org.example.newsarticlemangementsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.AssertFalse;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class NewsArticle {

    @NotEmpty
    private String id;

    @NotEmpty
    @Size(max = 100,message = "Maximum letter in title is 100 letters")
    private String title;

    @NotEmpty
    @Size(min=5,max = 20,message = "The Author must between 5 to 20 letters")
    private String author;

    @NotEmpty
    @Size(min = 201,message = "The content must be more than 200 letters")
    private String content;

    @NotEmpty
    @Pattern(regexp = "(?i)politics|sports|technology",message = "The category must be either (politics,sport,technology) only")
    private String category;

    @NotEmpty
    private String imageUrl;

    @AssertFalse(message = "is published Must be initially false")
    private boolean isPublished;

    @JsonFormat(pattern ="yyyy-MM-dd" )
    private LocalDate publishDate;

}
