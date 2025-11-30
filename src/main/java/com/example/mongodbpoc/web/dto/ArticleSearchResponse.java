package com.example.mongodbpoc.web.dto;

import java.time.Instant;
import java.util.List;

public class ArticleSearchResponse {

    private String id;
    private String title;
    private String body;
    private List<String> tags;
    private Instant createdAt;
    private Double score;

    public ArticleSearchResponse(String id, String title, String body, List<String> tags,
            Instant createdAt, Double score) {
        this.id = id;
        this.title = title;
        this.body = body;
        this.tags = tags;
        this.createdAt = createdAt;
        this.score = score;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    public List<String> getTags() {
        return tags;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Double getScore() {
        return score;
    }
}
