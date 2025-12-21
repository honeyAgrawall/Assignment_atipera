package com.atiper.Assignment_github_repository_listing_api;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@Component
public class GithubApiClient {
    private final RestTemplate restTemplate;
    private static final String GITHUB_API_URL = "https://api.github.com";

    public GithubApiClient() {
        this.restTemplate = new RestTemplate();
    }

    public List<Map<String, Object>> getUserRepositories(String username) {
        String url = GITHUB_API_URL + "/users/" + username + "/repos";

        // GitHub API requires specific headers
        HttpHeaders headers = new HttpHeaders();
        headers.set("Accept", "application/vnd.github+json");
        headers.set("User-Agent", "Atipera-Task");  // GitHub requires User-Agent

        HttpEntity<String> entity = new HttpEntity<>(headers);

        // Make the API call
        ResponseEntity<Map[]> response = restTemplate.exchange(
                url, HttpMethod.GET, entity, Map[].class
        );

        return Arrays.asList(response.getBody());
    }

    public List<Map<String, Object>> getRepositoryBranches(String owner, String repo) {
        String url = String.format("%s/repos/%s/%s/branches", GITHUB_API_URL, owner, repo);

        HttpHeaders headers = new HttpHeaders();
        headers.set("Accept", "application/vnd.github+json");
        headers.set("User-Agent", "Atipera-Task");

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<Map[]> response = restTemplate.exchange(
                url, HttpMethod.GET, entity, Map[].class
        );

        return Arrays.asList(response.getBody());
    }
}