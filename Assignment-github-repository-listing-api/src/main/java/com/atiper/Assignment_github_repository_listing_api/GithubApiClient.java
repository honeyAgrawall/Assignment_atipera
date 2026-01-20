package com.atiper.Assignment_github_repository_listing_api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.HttpClientErrorException;
import java.util.*;

@Component
public class GithubApiClient {

    private final RestTemplate restTemplate;
    private final String githubApiBaseUrl;

    public GithubApiClient(@Value("${github.api.base-url:https://api.github.com}") String githubApiBaseUrl) {
        this.restTemplate = new RestTemplate();
        this.githubApiBaseUrl = githubApiBaseUrl;
    }

    public List<Map<String, Object>> getUserRepositories(String username) {
        try {
            return Arrays.asList(restTemplate.getForObject(
                    githubApiBaseUrl + "/users/{username}/repos", Map[].class, username));
        } catch (HttpClientErrorException.NotFound e) {
            throw new UserNotFoundException(username); // Custom exception
        } catch (HttpClientErrorException e) {
            throw new RuntimeException("GitHub API request failed: " + e.getStatusCode());
        } catch (Exception e) {
            throw new RuntimeException("Error connecting to GitHub API: " + e.getMessage());
        }
    }

    public List<Map<String, Object>> getRepositoryBranches(String owner, String repo) {
        try {
            return Arrays.asList(restTemplate.getForObject(
                    githubApiBaseUrl + "/repos/{owner}/{repo}/branches",
                    Map[].class, owner, repo));
        } catch (HttpClientErrorException.NotFound e) {
            throw new RuntimeException("Repository not found: " + owner + "/" + repo);
        } catch (HttpClientErrorException e) {
            throw new RuntimeException("GitHub API request failed: " + e.getStatusCode());
        } catch (Exception e) {
            throw new RuntimeException("Error connecting to GitHub API: " + e.getMessage());
        }
    }
}
