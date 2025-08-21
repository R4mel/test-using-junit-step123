package com.nhnacademy.member.exception;

public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(String email) {
        super("%s가 이미 존재합니다".formatted(email));
    }
}
