package com.recipick.member.dto.response;

import com.recipick.member.domain.MemberRole;
import com.recipick.member.domain.MemberStatus;
import com.recipick.member.domain.Provider;
import java.time.OffsetDateTime;

public record MemberProfileResponse(
        Long id,
        String nickname,
        Provider provider,
        MemberRole role,
        MemberStatus status,
        OffsetDateTime createdAt
) {
}
