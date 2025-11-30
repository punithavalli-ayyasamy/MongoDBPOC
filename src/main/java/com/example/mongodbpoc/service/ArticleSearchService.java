package com.example.mongodbpoc.service;

import com.example.mongodbpoc.repository.ArticleSearchRepositoryCustom;
import com.example.mongodbpoc.repository.model.ArticleSearchDocument;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ArticleSearchService {

    private final ArticleSearchRepositoryCustom articleSearchRepository;

    public ArticleSearchService(ArticleSearchRepositoryCustom articleSearchRepository) {
        this.articleSearchRepository = articleSearchRepository;
    }

    public List<ArticleSearchDocument> searchArticles(String text, int limit) {
        return articleSearchRepository.searchFullText(text, limit);
    }
}
