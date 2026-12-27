package com.recipick.member.repository;

import static org.junit.jupiter.api.Assertions.*;

import com.recipick.member.domain.Member;
import com.recipick.member.domain.Provider;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Transactional
class MemberRepositoryTest {

    @Autowired
    private MemberRepository memberRepository;

    @PersistenceContext
    private EntityManager en;

    @Test
    void findMemberByProviderAndProviderUserId(){
        String providerUserId = UUID.randomUUID().toString();
        String nickname = "테스트_" + providerUserId.substring(0, 5);

        Member member = Member.register(Provider.KAKAO, providerUserId, nickname);
        memberRepository.saveAndFlush(member);
        en.clear();

        assertTrue(memberRepository.findByProviderAndProviderUserId(Provider.KAKAO, providerUserId).isPresent());
        assertTrue(memberRepository.findByProviderAndProviderUserId(Provider.TOSS, providerUserId).isEmpty());


    }

}