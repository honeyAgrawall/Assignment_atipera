package com.atiper.Assignment_github_repository_listing_api;

import java.util.List;

public class GitHubRepoResponse {

    private String repositoryName;
    private String ownerLogin;
    private List<BranchInfo> branches;

    public GitHubRepoResponse(String repositoryName, String ownerLogin, List<BranchInfo> branches) {
        this.repositoryName = repositoryName;
        this.ownerLogin = ownerLogin;
        this.branches = branches;
    }

    public String getRepositoryName() {
        return repositoryName;
    }

    public String getOwnerLogin() {
        return ownerLogin;
    }

    public List<BranchInfo> getBranches() {
        return branches;
    }

    public void setRepositoryName(String repositoryName) {
        this.repositoryName = repositoryName;
    }

    public void setOwnerLogin(String ownerLogin) {
        this.ownerLogin = ownerLogin;
    }

    public void setBranches(List<BranchInfo> branches) {
        this.branches = branches;
    }
}
