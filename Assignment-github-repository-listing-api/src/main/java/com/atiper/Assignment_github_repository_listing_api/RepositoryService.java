package com.atiper.Assignment_github_repository_listing_api;

import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RepositoryService {

    private final GithubApiClient apiClient;

    public RepositoryService(GithubApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public List<GitHubRepoResponse> getNonForkReposWithBranches(String username) {
        // 1. Get all repositories from GitHub
        List<Map<String, Object>> allRepos = apiClient.getUserRepositories(username);

        // 2. Filter out forked repositories
        List<Map<String, Object>> nonForkRepos = allRepos.stream()
                .filter(repo -> Boolean.FALSE.equals(repo.get("fork")))
                .collect(Collectors.toList());

        List<GitHubRepoResponse> result = new ArrayList<>();

        for (Map<String, Object> repo : nonForkRepos) {
            String repoName = (String) repo.get("name");

            Map<String, Object> owner = (Map<String, Object>) repo.get("owner");
            if (owner == null || owner.get("login") == null) continue; // null-safety
            String ownerLogin = (String) owner.get("login");

            // 3. Get branches for this repository
            List<Map<String, Object>> branchesData = apiClient.getRepositoryBranches(ownerLogin, repoName);

            // 4. Convert branch data to BranchInfo objects
            List<BranchInfo> branches = branchesData.stream()
                    .map(branch -> {
                        String branchName = (String) branch.get("name");
                        Map<String, Object> commit = (Map<String, Object>) branch.get("commit");
                        String lastCommitSha = commit != null ? (String) commit.get("sha") : null;
                        return new BranchInfo(branchName, lastCommitSha);
                    })
                    .collect(Collectors.toList());

            // 5. Add to result
            result.add(new GitHubRepoResponse(repoName, ownerLogin, branches));
        }

        return result;
    }
}
