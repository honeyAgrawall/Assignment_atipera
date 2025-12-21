package com.atiper.Assignment_github_repository_listing_api;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class RepositoryController {
    private final RepositoryService repositoryService;

    public RepositoryController(RepositoryService repositoryService) {
        this.repositoryService = repositoryService;
    }

    @GetMapping("/repositories/{username}")
    public ResponseEntity<?> getUserRepositories(@PathVariable String username) {
        try {
            // Call service to get repositories
            var repos = repositoryService.getNonForkReposWithBranches(username);

            // If user exists but has no non-fork repos, return empty array
            return ResponseEntity.ok(repos);

        } catch (Exception e) {
            // Handle GitHub user not found (404)
            ErrorResponse error = new ErrorResponse(
                    404,
                    "GitHub user not found: " + username
            );
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }
}