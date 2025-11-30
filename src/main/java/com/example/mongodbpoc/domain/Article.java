package com.example.mongodbpoc.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "articles")
public class Article {

    @Id
    private String id;

    private String title;

    private String body;

    private List<String> tags = new ArrayList<>();

    /**
     * Vector embedding generated offline and stored with the document. MongoDB Atlas vector
     * search uses this to perform ANN queries.
     */
    private List<Double> embedding = new ArrayList<>();

    private Instant createdAt = Instant.now();

    public Article() {
    }

    public Article(String id, String title, String body, List<String> tags, List<Double> embedding,
            Instant createdAt) {
        this.id = id;
        this.title = title;
        this.body = body;
        if (tags != null) {
            this.tags = tags;
        }
        if (embedding != null) {
            this.embedding = embedding;
        }
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags != null ? tags : new ArrayList<>();
    }

    public List<Double> getEmbedding() {
        return embedding;
    }

    public void setEmbedding(List<Double> embedding) {
        this.embedding = embedding != null ? embedding : new ArrayList<>();
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
