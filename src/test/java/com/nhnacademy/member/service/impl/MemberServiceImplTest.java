package com.nhnacademy.member.service.impl;

import com.nhnacademy.member.domain.Member;
import com.nhnacademy.member.exception.EmailAlreadyExistsException;
import com.nhnacademy.member.exception.MemberAlreadyExistsException;
import com.nhnacademy.member.repository.MemberRepository;
import com.nhnacademy.member.repository.impl.MemoryMemberRepository;
import com.nhnacademy.member.service.MemberService;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.platform.commons.function.Try;
import org.junit.platform.commons.util.ReflectionUtils;
import org.mockito.Mockito;

class MemberServiceImplTest {
    private MemberService memberService;
    private MemberRepository memberRepository;

    @BeforeEach
    void setUp() {
        memberRepository = Mockito.mock(MemberRepository.class);
        memberService = new MemberServiceImpl(memberRepository);
    }

    @Test
    void precondition() {
        MemoryMemberRepository memoryMemberRepository = new MemoryMemberRepository();
        MemberServiceImpl memberService = new MemberServiceImpl(memoryMemberRepository);
        Try<Object> result = ReflectionUtils.tryToReadFieldValue(MemberServiceImpl.class, "memberRepository", memberService);
        try {
            MemoryMemberRepository memoryMemberRepository1 = (MemoryMemberRepository) result.get();
            Assertions.assertInstanceOf(MemoryMemberRepository.class, memoryMemberRepository1);
        } catch (Throwable e) {
            throw new RuntimeException();
        }
    }

    @Test
    void createMember() {
        /*
        1. 아이디 중복
        2. 이메일 검증
         */
        Member member = new Member("1", "testpassword", "marco", "marco@nhna", 30);

        Mockito.when(memberRepository.existsById(Mockito.anyString())).thenReturn(false);
        Mockito.when(memberRepository.existsByEmail(Mockito.anyString())).thenReturn(false);
        Mockito.when(memberRepository.save(Mockito.any())).thenReturn(member);

        memberService.createMember(member);

        Mockito.verify(memberRepository, Mockito.times(1)).existsById(Mockito.anyString());
        Mockito.verify(memberRepository, Mockito.times(1)).existsByEmail(Mockito.anyString());
        Mockito.verify(memberRepository, Mockito.times(1)).save(Mockito.any());
    }

    @Test
    @DisplayName("회원가입 시 아이디 중복")
    void failCreateMember_case1() {
        Member member = new Member("1", "testpassword", "marco", "marco@nhna", 30);

        Mockito.when(memberRepository.existsById(Mockito.anyString())).thenReturn(true);


        Executable executable = new Executable() {
            @Override
            public void execute() throws Throwable {
                memberService.createMember(member);
            }
        };

        Assertions.assertThrows(MemberAlreadyExistsException.class, executable);
    }


    @Test
    @DisplayName("회원가입 시 이메일 중복")
    void failCreateMember_case2() {

        Member member = new Member("1", "testpassword", "marco", "marco@nhna", 30);

        Mockito.when(memberRepository.existsByEmail(Mockito.anyString())).thenReturn(true);


        Executable executable = new Executable() {
            @Override
            public void execute() throws Throwable {
                memberService.createMember(member);
            }
        };

        Executable executable1 = () -> memberService.createMember(member);

        Assertions.assertThrows(EmailAlreadyExistsException.class, () -> memberService.createMember(member));
    }

    @Test
    @DisplayName("멤버가 null일 때 IllegalArgumentException")
    void failCreateMember_case3() {
        Member member = null;


        Executable executable = new Executable() {
            @Override
            public void execute() throws Throwable {
                memberService.createMember(member);
            }
        };

        Assertions.assertThrows(IllegalArgumentException.class, executable);
    }

    @Test
    void getMember() {
    }

    @Test
    void getAllMembers() {
    }

    @Test
    void updateMember() {
    }

    @Test
    void deleteMember() {
    }
}