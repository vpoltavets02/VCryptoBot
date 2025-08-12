package com.vcrypto.service.bot;

import com.vcrypto.service.bot.telegram.TelegramFacade;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.bots.DefaultBotOptions;
import org.telegram.telegrambots.meta.api.methods.updates.SetWebhook;

@Configuration
public class VCryptoInfoBotConfiguration {

    @Bean
    public VCryptoInfoBot vCryptoInfoBot(DefaultBotOptions options, SetWebhook setWebhook,
                                         @Value("${telegram.api.bot.secret-token}") String token, TelegramFacade facade) {
        return new VCryptoInfoBot(options, setWebhook, token, facade);
    }
}
