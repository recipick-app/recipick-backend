package com.recipick.member.controller;

import com.recipick.global.security.MemberPrincipal;
import com.recipick.member.dto.response.MemberProfileResponse;
import com.recipick.member.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/members")
public class MemberController {

    private final MemberService memberService;

    @GetMapping("/me")
    public ResponseEntity<MemberProfileResponse> getMyProfile(
            @AuthenticationPrincipal MemberPrincipal principal
    ){
        return ResponseEntity.ok(memberService.getMyProfile(principal.memberId()));
    }

}
