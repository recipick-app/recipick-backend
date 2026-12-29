package com.recipick.member.controller;

import com.recipick.global.error.BaseException;
import com.recipick.global.security.MemberPrincipal;
import com.recipick.member.error.MemberErrorCode;
import com.recipick.member.repository.MemberRepository;
import com.recipick.member.service.MemberService;
import jakarta.servlet.ServletException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@WebMvcTest(MemberController.class)
@Import(MemberService.class)
public class MemberControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private MemberRepository memberRepository;

    @Test
    @DisplayName("내 정보 조회 실패 테스트 - MemberNotFound")
    void throwsMemberNotFoundWhenAuthenticatedMemberDoesNotExist() {
        long memberId = 15L;
        Mockito.when(memberRepository.findById(memberId)).thenReturn(Optional.empty());

        var loggedIn = UsernamePasswordAuthenticationToken.authenticated(
                new MemberPrincipal(memberId), null, List.of()
        );

        ServletException thrown = Assertions.assertThrows(
                ServletException.class,
                () -> mockMvc.perform(
                        MockMvcRequestBuilders.get("/api/v1/members/me").with(
                                SecurityMockMvcRequestPostProcessors.authentication(loggedIn))
                )
        );

        BaseException cause = Assertions.assertInstanceOf(BaseException.class, thrown.getCause());
        Assertions.assertEquals(MemberErrorCode.MEMBER_NOT_FOUND, cause.getErrorCode());
    }
}
