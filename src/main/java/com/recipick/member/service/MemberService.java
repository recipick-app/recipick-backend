package com.recipick.member.service;

import com.recipick.global.error.BaseException;
import com.recipick.member.domain.Member;
import com.recipick.member.domain.MemberStatus;
import com.recipick.member.dto.response.MemberProfileResponse;
import com.recipick.member.error.MemberErrorCode;
import com.recipick.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberProfileResponse getMyProfile(Long memberId){

        Member member = memberRepository.findById(memberId).orElseThrow(() -> new BaseException(
                        MemberErrorCode.MEMBER_NOT_FOUND));

        if(member.getStatus() == MemberStatus.SUSPENDED){
            throw new BaseException(MemberErrorCode.MEMBER_SUSPENDED);
        }

        if(member.getStatus() == MemberStatus.WITHDRAWN){
            throw new BaseException(MemberErrorCode.MEMBER_NOT_FOUND);
        }

        return new MemberProfileResponse(memberId, member.getNickname(), member.getProvider(), member.getRole(), member.getStatus(), member.getcreatedAt());
    }

}
