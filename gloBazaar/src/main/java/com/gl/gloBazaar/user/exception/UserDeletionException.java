package com.gl.gloBazaar.user.exception;

public class UserDeletionException extends RuntimeException {
    public UserDeletionException(Long userId) {
        super("User with ID " + userId + " cannot be deleted.");
    }
}
