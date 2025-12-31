package com.atiper.Assignment_github_repository_listing_api;

// Must extend RuntimeException
public class UserNotFoundException extends RuntimeException {

    // Constructor that accepts username
    public UserNotFoundException(String username) {
        super("GitHub user '" + username + "' not found");
    }
}
