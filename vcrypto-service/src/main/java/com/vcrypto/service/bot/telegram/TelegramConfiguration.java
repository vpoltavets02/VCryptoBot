package com.vcrypto.service.bot.telegram;

import com.vcrypto.service.bot.handler.CallbackQueryHandler;
import com.vcrypto.service.bot.handler.TextMessageHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.bots.DefaultBotOptions;
import org.telegram.telegrambots.meta.api.methods.updates.SetWebhook;

@Configuration
public class TelegramConfiguration {

    @Bean
    public TelegramFacade telegramFacade(TextMessageHandler textMessageHandler, CallbackQueryHandler callbackQueryHandler) {
        return new TelegramFacade(textMessageHandler, callbackQueryHandler);
    }

    @Bean
    public DefaultBotOptions defaultBotOptions() {
        return new DefaultBotOptions();
    }

    @Bean
    public SetWebhook setWebhook() {
        return new SetWebhook();
    }
}
