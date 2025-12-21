package com.atiper.Assignment_github_repository_listing_api;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class GitHubRepoResponse {
    @JsonProperty("Repository Name")
    private String repositoryName;

    @JsonProperty("Owner Login")
    private String ownerLogin;

    @JsonProperty("Branches")
    private List<BranchInfo> branches;

    // Constructor
    public GitHubRepoResponse(String repositoryName, String ownerLogin, List<BranchInfo> branches) {
        this.repositoryName = repositoryName;
        this.ownerLogin = ownerLogin;
        this.branches = branches;
    }

    // Getters
    public String getRepositoryName() { return repositoryName; }
    public String getOwnerLogin() { return ownerLogin; }
    public List<BranchInfo> getBranches() { return branches; }

    // Setters
    public void setRepositoryName(String repositoryName) { this.repositoryName = repositoryName; }
    public void setOwnerLogin(String ownerLogin) { this.ownerLogin = ownerLogin; }
    public void setBranches(List<BranchInfo> branches) { this.branches = branches; }
}

