# MongoDBPOC

Spring Boot proof-of-concept showcasing MongoDB Enterprise (Atlas) full-text and vector search.

## Prerequisites

- Java 17+
- Maven 3.9+
- MongoDB Enterprise/Atlas cluster with Search and Vector Search enabled

## Configuration

Environment variables can override defaults from `src/main/resources/application.properties`:

| Property | Description | Default |
| --- | --- | --- |
| `MONGODB_URI` | Mongo connection string with credentials | `mongodb://localhost:27017` |
| `MONGODB_DATABASE` | Database containing the `articles` collection | `mongodbpoc` |
| `mongodb.search.fulltext.index` | Atlas Search full-text index name | `articleTextIndex` |
| `mongodb.search.vector.index` | Atlas Vector Search index name | `articleVectorIndex` |
| `mongodb.search.vector.path` | Field containing embedding array | `embedding` |
| `mongodb.search.vector.numCandidates` | ANN candidate count | `100` |
| `mongodb.search.defaultLimit` | Default max docs returned | `10` |

### Atlas Search index example

```json
{
  "mappings": {
    "dynamic": false,
    "fields": {
      "title": { "type": "string" },
      "body": { "type": "string" },
      "tags": { "type": "string" }
    }
  }
}
```

### Atlas Vector Search index example

```json
{
  "fields": [
    {
      "type": "vector",
      "path": "embedding",
      "numDimensions": 1536,
      "similarity": "cosine"
    }
  ]
}
```

## Running locally

```bash
mvn spring-boot:run
```

### Sample request

```
GET http://localhost:8080/api/articles/search?q=genomics&limit=5
```

The endpoint returns a JSON array of matched articles with their search score.
