package com.atiper.Assignment_github_repository_listing_api;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BranchInfo {
        @JsonProperty("Branch Name")
        private String branchName;

        @JsonProperty("Last Commit Sha")
        private String lastCommitSha;

        // Constructor
    public BranchInfo(String branchName, String lastCommitSha) {
            this.branchName = branchName;
            this.lastCommitSha = lastCommitSha;
        }

        // Getters
        public String getBranchName() { return branchName; }
        public String getLastCommitSha() { return lastCommitSha; }

        // Setters
        public void setBranchName(String branchName) { this.branchName = branchName; }
        public void setLastCommitSha(String lastCommitSha) { this.lastCommitSha = lastCommitSha; }
    }

