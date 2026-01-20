# GitHub Repository Listing API

A Spring Boot REST API that retrieves GitHub user repositories (excluding forks) along with their branch information.

## Overview

This API provides an endpoint to fetch non-fork repositories for a given GitHub username, including details about each repository's branches and their last commit SHA.

## Features

-  Fetch all non-fork repositories for a GitHub user
-  Retrieve branch information for each repository
-  Include last commit SHA for each branch
-  Proper error handling for non-existent users (404)
-  Integration tests with WireMock

## Technology Stack

- **Java**: 25
- **Spring Boot**: 4.0.0
- **Build Tool**: Maven
- **Testing**: JUnit 5, WireMock
- **API**: RESTful Web Services

## Prerequisites

- Java 25 or higher
- Maven 3.6+ (or use the included Maven Wrapper)

## Getting Started

### Building the Project

```bash
# Using Maven Wrapper (Windows)
mvnw.cmd clean install

# Using Maven Wrapper (Linux/Mac)
./mvnw clean install

# Or using Maven directly
mvn clean install
```

### Running the Application

```bash
# Using Maven Wrapper (Windows)
mvnw.cmd spring-boot:run

# Using Maven Wrapper (Linux/Mac)
./mvnw spring-boot:run

# Or using Maven directly
mvn spring-boot:run
```

The application will start on `http://localhost:8080` by default.

## API Endpoints

### Get User Repositories

Retrieves all non-fork repositories for a GitHub user along with branch information.

**Endpoint:** `GET /api/repositories/{username}`

**Path Parameters:**
- `username` (required): GitHub username

**Success Response (200 OK):**
```json
[
  {
    "repositoryName": "example-repo",
    "ownerLogin": "username",
    "branches": [
      {
        "name": "main",
        "lastCommitSha": "abc123def456..."
      },
      {
        "name": "develop",
        "lastCommitSha": "def456ghi789..."
      }
    ]
  }
]
```

**Error Response (404 Not Found):**
```json
{
  "status": 404,
  "message": "GitHub user not found"
}
```

**Example Request:**
```bash
curl http://localhost:8080/api/repositories/octocat
```

## Project Structure

```
src/
├── main/
│   ├── java/com/atiper/Assignment_github_repository_listing_api/
│   │   ├── AssignmentGithubRepositoryListingApiApplication.java  # Main application class
│   │   ├── RepositoryController.java                            # REST controller
│   │   ├── RepositoryService.java                               # Business logic
│   │   ├── GithubApiClient.java                                 # GitHub API client
│   │   ├── GitHubRepoResponse.java                              # Response DTO
│   │   ├── BranchInfo.java                                      # Branch information DTO
│   │   ├── ErrorResponse.java                                   # Error response DTO
│   │   └── UserNotFoundException.java                           # Custom exception
│   └── resources/
│       └── application.properties                               # Application configuration
└── test/
    └── java/com/atiper/Assignment_github_repository_listing_api/
        └── RepositoryControllerIntegrationTest.java             # Integration tests
```

## How It Works

1. **RepositoryController** receives the GET request with a username
2. **RepositoryService** processes the request:
   - Fetches all repositories for the user via `GithubApiClient`
   - Filters out forked repositories
   - For each non-fork repository, fetches branch information
   - Constructs the response with repository and branch details
3. **GithubApiClient** makes HTTP requests to GitHub's REST API:
   - `GET /users/{username}/repos` - to get user repositories
   - `GET /repos/{owner}/{repo}/branches` - to get repository branches
4. Returns a JSON response with repository and branch information

## Testing

Run the integration tests:

```bash
# Using Maven Wrapper
mvnw.cmd test

# Or using Maven
mvn test
```

The test suite includes:
- Integration tests using WireMock to mock GitHub API responses
- Tests for handling non-existent users (404 errors)

## Error Handling

The API handles the following scenarios:

- **User Not Found (404)**: Returns a structured error response when the GitHub user doesn't exist

