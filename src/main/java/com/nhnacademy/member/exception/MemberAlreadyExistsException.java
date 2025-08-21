package com.nhnacademy.member.exception;

public class MemberAlreadyExistsException extends RuntimeException { // checkedException

    public MemberAlreadyExistsException(String id) {
        super("%s가 이미 존재합니다".formatted(id));
    }
}
