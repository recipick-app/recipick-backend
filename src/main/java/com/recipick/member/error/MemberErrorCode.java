package com.recipick.member.error;

import com.recipick.global.error.ErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum MemberErrorCode implements ErrorCode {
    MEMBER_NOT_FOUND(HttpStatus.NOT_FOUND, "회원을 찾을 수 없습니다."),
    MEMBER_SUSPENDED(HttpStatus.FORBIDDEN, "정지된 회원입니다.");

    private final HttpStatus status;
    private final String message;

    public String getCode(){
        return name();
    }
}
