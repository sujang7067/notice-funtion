package com.cote.notice.exception;

public class NoticeNotFoundException extends RuntimeException {
    public NoticeNotFoundException(String message) {
        super(message);
    }
    
    public NoticeNotFoundException(Long id) {
        super("Notice not found with id: " + id);
    }
}