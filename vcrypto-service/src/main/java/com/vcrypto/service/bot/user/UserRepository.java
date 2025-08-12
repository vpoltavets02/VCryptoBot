package com.vcrypto.service.bot.user;

import com.vcrypto.common.user.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
