package com.vcrypto.service.bot.menu;

import com.vcrypto.service.bot.user.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MenuConfiguration {

    @Bean
    public MenuService menuService(UserService userService) {
        return new MenuService(userService);
    }
}
