package com.vcrypto.service.bot;

import com.vcrypto.service.bot.telegram.TelegramFacade;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.telegram.telegrambots.bots.DefaultBotOptions;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.updates.SetWebhook;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.starter.SpringWebhookBot;

@Getter
@Setter
public class VCryptoInfoBot extends SpringWebhookBot {

    @Value("${telegram.api.bot.webhook-path}")
    private String botPath;

    @Value("${telegram.api.bot.username}")
    private String botUsername;
    private TelegramFacade telegramFacade;

    public VCryptoInfoBot(DefaultBotOptions options, SetWebhook setWebhook, String botToken, TelegramFacade telegramFacade) {
        super(options, setWebhook, botToken);
        this.telegramFacade = telegramFacade;
    }

    @Override
    public BotApiMethod<?> onWebhookUpdateReceived(Update update) {
        return telegramFacade.handleUpdate(update);
    }

    @Override
    public String getBotPath() {
        return botPath;
    }

    @Override
    public String getBotUsername() {
        return botUsername;
    }
}
