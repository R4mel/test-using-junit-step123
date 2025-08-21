package com.nhnacademy.member.domain;

import java.util.Objects;

public class Member {

    private final String id;
    private String password;
    private String name;
    private String email;
    private int age;

    public Member(final String id, final String password, final String name, final String email, final int age) {
        //TODO#1-1 Member 생성자 구현
        this.id = id;
        this.password = password;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public String getId() {
        //TODO#1-2 id를 반환 합니다.
        return id;
    }

    public String getPassword() {
        //TODO#1-3 password를 반환 합니다.
        return password;
    }

    public String getName() {
        //TODO#1-4 이름을 반환 합니다.
        return name;
    }

    public String getEmail() {
        //TODO#1-5 이메일을 반환 합니다.
        return email;
    }

    public int getAge() {
        //TODO#1-6 나이를 반환 합니다.
        return age;
    }

    public void updateMember(Member member) {
        this.age = member.age;
        this.email = member.email;
        this.name = member.name;
        this.password = member.password;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Member member = (Member) o;
        return age == member.age && Objects.equals(id, member.id) && Objects.equals(password, member.password) && Objects.equals(name, member.name) && Objects.equals(email, member.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, password, name, email, age);
    }
}
