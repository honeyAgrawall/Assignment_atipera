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
        // 1. Get ALL repositories from GitHub
        List<Map<String, Object>> allRepos = apiClient.getUserRepositories(username);

        // 2. Filter out FORKS (keep only non-fork repositories)
        List<Map<String, Object>> nonForkRepos = allRepos.stream()
                .filter(repo -> {
                    Boolean isFork = (Boolean) repo.get("fork");
                    return isFork != null && !isFork;  // Keep if NOT a fork
                })
                .collect(Collectors.toList());

        // 3. For each non-fork repo, get branches and create response
        List<GitHubRepoResponse> result = new ArrayList<>();

        for (Map<String, Object> repo : nonForkRepos) {
            String repoName = (String) repo.get("name");
            String ownerLogin = (String) ((Map) repo.get("owner")).get("login");

            // 4. Get branches for this specific repository
            List<Map<String, Object>> branchesData = apiClient.getRepositoryBranches(ownerLogin, repoName);

            // 5. Convert branch data to BranchInfo objects
            List<BranchInfo> branches = new ArrayList<>();
            for (Map<String, Object> branch : branchesData) {
                String branchName = (String) branch.get("name");
                String lastCommitSha = (String) ((Map) branch.get("commit")).get("sha");
                branches.add(new BranchInfo(branchName, lastCommitSha));
            }

            // 6. Create final response object
            result.add(new GitHubRepoResponse(repoName, ownerLogin, branches));
        }

        return result;
    }
}