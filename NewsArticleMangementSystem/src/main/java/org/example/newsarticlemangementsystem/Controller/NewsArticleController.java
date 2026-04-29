package org.example.newsarticlemangementsystem.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.newsarticlemangementsystem.Api.ApiResponse;
import org.example.newsarticlemangementsystem.Model.NewsArticle;
import org.example.newsarticlemangementsystem.Service.NewsArticleService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/newsArticle")
public class NewsArticleController {

    private final NewsArticleService newsArticleService;


    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid NewsArticle newsArticle, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());

        newsArticleService.add(newsArticle);
        return ResponseEntity.status(200).body(new ApiResponse("New Added successfully"));

        }

    @GetMapping("/get")
    public ResponseEntity<?> get() {
        return ResponseEntity.status(200).body(newsArticleService.get());
    }

    @PutMapping("/put/{id}")
    public ResponseEntity<?> updateBlog(@PathVariable String id,@RequestBody @Valid NewsArticle newsArticle,Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        boolean isUpdated=newsArticleService.update(id,newsArticle);
        if(isUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("blog Updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("blog not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable String id){

        if(newsArticleService.delete(id)){
            return ResponseEntity.status(200).body(new ApiResponse("New Article deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("New Article not found"));

    }

    @PutMapping("/publish/{id}")
    public ResponseEntity<?> publishNewsArticle(@PathVariable String id) {
        String result = newsArticleService.publish(id);
        if (result.equalsIgnoreCase("is published")) {
            return ResponseEntity.status(200).body(new ApiResponse("Article published successfully"));
        }
        if (result.equalsIgnoreCase("already published")) {
            return ResponseEntity.status(400).body(new ApiResponse("Article is already published"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Article not found"));
    }

    @GetMapping("allPublish")
    public ResponseEntity<?> allPublish(){
        if(newsArticleService.allPublish()!=null)
            return ResponseEntity.status(200).body(newsArticleService.allPublish());

        return ResponseEntity.status(400).body(new ApiResponse("not found News Article"));
    }

    @GetMapping("/articleByCategory/{category}")
    public ResponseEntity<?> ArticleByCategory(@PathVariable String category){

        if(newsArticleService.articleByCategory(category)!= null){
            return ResponseEntity.status(200).body(newsArticleService.articleByCategory(category));}

        return ResponseEntity.status(400).body(new ApiResponse("New Article not found"));
    }




}
