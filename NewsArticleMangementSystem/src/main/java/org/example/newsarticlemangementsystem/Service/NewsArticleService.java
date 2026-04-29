package org.example.newsarticlemangementsystem.Service;

import org.example.newsarticlemangementsystem.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class NewsArticleService {

    ArrayList<NewsArticle> newsArticles=new ArrayList<>();

    public void add(NewsArticle newsArticle){
        newsArticles.add(newsArticle);
    }

    public ArrayList<NewsArticle> get(){
        return newsArticles;
    }

    public boolean update(String id,NewsArticle newsArticle){

        for(int i =0;i<newsArticles.size();i++){
            if(newsArticles.get(i).getId().equalsIgnoreCase(id)){
                newsArticles.set(i,newsArticle);
            return true;}
        }
        return false;
    }

    public boolean delete(String id){
        for(int i =0;i<newsArticles.size();i++){
            if(newsArticles.get(i).getId().equalsIgnoreCase(id)){
                newsArticles.remove(newsArticles.get(i));
            return true;}
        }
        return false;
    }

    public String publish(String id){
        for(int i =0;i<newsArticles.size();i++){
            if(newsArticles.get(i).getId().equalsIgnoreCase(id)){
                if(newsArticles.get(i).isPublished()){
                    return "already published";}

               newsArticles.get(i).setPublished(true);
                    return "is published";

            }
        }
        return "not found new Article";
    }

    public ArrayList<NewsArticle> allPublish(){
        ArrayList<NewsArticle> newsArticlesPublish =new ArrayList<>();

        for(int i =0;i<newsArticles.size();i++){
            if(newsArticles.get(i).isPublished())
                newsArticlesPublish.add(newsArticles.get(i));
        }
        if(newsArticlesPublish.isEmpty())
            return null;

        return newsArticlesPublish;
    }

    public ArrayList<NewsArticle> articleByCategory(String category){
        ArrayList<NewsArticle> foundArticle =new ArrayList<>();
        for(int i =0;i<newsArticles.size();i++){
            if(newsArticles.get(i).getCategory().equalsIgnoreCase(category))
                foundArticle.add(newsArticles.get(i));
        }
        if(foundArticle.isEmpty()){
        return null;}

        return foundArticle;
    }
}
