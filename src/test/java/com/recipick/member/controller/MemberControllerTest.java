package com.recipick.member.controller;

import com.recipick.global.config.JacksonConfig;
import com.recipick.global.error.BaseException;
import com.recipick.global.security.MemberPrincipal;
import com.recipick.member.domain.Member;
import com.recipick.member.domain.MemberRole;
import com.recipick.member.domain.MemberStatus;
import com.recipick.member.domain.Provider;
import com.recipick.member.error.MemberErrorCode;
import com.recipick.member.repository.MemberRepository;
import com.recipick.member.service.MemberService;
import jakarta.servlet.ServletException;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import org.hamcrest.Matchers;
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
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.http.MediaType;

@WebMvcTest(MemberController.class)
@Import({MemberService.class, JacksonConfig.class})
public class MemberControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private MemberRepository memberRepository;

    /**
     * GlobalExceptionHandler 구현 전.
    //@Test
    //@DisplayName("내 정보 조회 실패 테스트 - MemberNotFound")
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
    */

    @Test
    @DisplayName("인증된 회원의 내 정보를 UTC 시각과 함께 반환한다")
    void getMyProfile() throws Exception {

        long memberId = 15L;
        Member member = Mockito.mock(Member.class);
        Mockito.when(member.getNickname()).thenReturn("레시픽요리사");
        Mockito.when(member.getProvider()).thenReturn(Provider.KAKAO);
        Mockito.when(member.getRole()).thenReturn(MemberRole.USER);
        Mockito.when(member.getStatus()).thenReturn(MemberStatus.ACTIVE);
        Mockito.when(member.getcreatedAt())
                .thenReturn(OffsetDateTime.parse("2026-12-20T18:30:00+09:00"));

        Mockito.when(memberRepository.findById(memberId))
                .thenReturn(Optional.of(member));

        var loggedIn = UsernamePasswordAuthenticationToken.authenticated(new MemberPrincipal(memberId), null, List.of());

        mockMvc.perform(
                MockMvcRequestBuilders.get("/api/v1/members/me")
                        .with(SecurityMockMvcRequestPostProcessors.authentication(loggedIn))
        ).andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(15))
                .andExpect(MockMvcResultMatchers.jsonPath("$.nickname").value("레시픽요리사"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.provider").value("KAKAO"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.createdAt").value("2026-12-20T09:30:00Z"));
    }

    @Test
    @DisplayName("인증된 회원이 존재하지 않으면 404와 오류 JSON을 반환한다")
    void returns404WhenAuthenticatedMemberDoesNotExist() throws Exception {
        long memberId = 15L;

        Mockito.when(memberRepository.findById(memberId))
                .thenReturn(Optional.empty());

        var loggedIn = UsernamePasswordAuthenticationToken.authenticated(
                new MemberPrincipal(memberId), null, List.of()
        );

        mockMvc.perform(
                        MockMvcRequestBuilders.get("/api/v1/members/me")
                                .with(SecurityMockMvcRequestPostProcessors
                                        .authentication(loggedIn))
                ).andDo(MockMvcResultHandlers.print())
                .andExpect(MockMvcResultMatchers.status().isNotFound())
                .andExpect(MockMvcResultMatchers.content()
                        .contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.jsonPath("$.status").value(404))
                .andExpect(MockMvcResultMatchers.jsonPath("$.code")
                        .value("MEMBER_NOT_FOUND"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.message")
                        .value("회원을 찾을 수 없습니다."))
                .andExpect(MockMvcResultMatchers.jsonPath("$.path")
                        .value("/api/v1/members/me"))
                .andExpect(MockMvcResultMatchers.jsonPath("$.details").isMap())
                .andExpect(MockMvcResultMatchers.jsonPath("$.traceId").isNotEmpty())
                .andExpect(MockMvcResultMatchers.jsonPath(
                        "$.timestamp", Matchers.endsWith("Z")));
    }


}
