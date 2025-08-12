package com.vcrypto.service.bot.handler;

import com.vcrypto.service.bot.menu.MenuService;
import com.vcrypto.service.bot.user.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HandlerConfiguration {

    @Bean
    public TextMessageHandler textMessageHandler(UserService userService, ActionHandler actionHandler, MenuService menuService) {
        return new TextMessageHandler(userService, menuService, actionHandler);
    }

    @Bean
    public ActionHandler actionHandler(UserService userService, MenuService menuService) {
        return new ActionHandler(userService, menuService);
    }

    @Bean
    public CallbackQueryHandler callbackQueryHandler(MenuService menuService, ActionHandler actionHandler) {
        return new CallbackQueryHandler(menuService, actionHandler);
    }
}
