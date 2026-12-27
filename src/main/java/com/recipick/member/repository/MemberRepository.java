package com.recipick.member.repository;

import com.recipick.member.domain.Member;
import com.recipick.member.domain.Provider;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {

    Optional<Member> findByProviderAndProviderUserId(Provider provider, String providerUserId);

}
