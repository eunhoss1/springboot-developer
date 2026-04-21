package me.spark.springDeveloper.service;

import lombok.RequiredArgsConstructor;
import me.spark.springDeveloper.dao.Article;
import me.spark.springDeveloper.dto.AddArticleRequest;
import me.spark.springDeveloper.dto.UpdateArticleRequest;
import me.spark.springDeveloper.repository.BlogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BlogService {

    private final BlogRepository blogRepository;

    public Article save(AddArticleRequest request) {
        return blogRepository.save(Article.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .build());
    }

    public List<Article> findAll() {
        return blogRepository.findAll();
    }

    public Article findById(long id) {
        return blogRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("not found:" + id));
    }

    public void delete(long id) {
        blogRepository.deleteById(id);
    }

    @Transactional
    public Article update(long id, UpdateArticleRequest request) {
        Article article = blogRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("not found:" + id
        ));
        article.update(request.getTitle(), request.getContent());
        return article;

    }
}