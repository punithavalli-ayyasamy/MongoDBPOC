package com.example.mongodbpoc.web.controller;

import com.example.mongodbpoc.repository.model.ArticleSearchDocument;
import com.example.mongodbpoc.service.ArticleSearchService;
import com.example.mongodbpoc.web.dto.ArticleSearchResponse;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/articles")
@Validated
public class ArticleSearchController {

    private final ArticleSearchService articleSearchService;

    public ArticleSearchController(ArticleSearchService articleSearchService) {
        this.articleSearchService = articleSearchService;
    }

    @GetMapping("/search")
    public List<ArticleSearchResponse> search(@RequestParam("q") @NotBlank String query,
            @RequestParam(value = "limit", defaultValue = "10") @PositiveOrZero int limit) {
        List<ArticleSearchDocument> articles = articleSearchService.searchArticles(query, limit);
        return articles.stream().map(doc -> new ArticleSearchResponse(doc.getId(), doc.getTitle(),
                doc.getBody(), doc.getTags(), doc.getCreatedAt(), doc.getScore())).collect(
                        Collectors.toList());
    }
}
