package com.vcrypto.service.bot.webhook;

import com.vcrypto.service.bot.VCryptoInfoBot;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.objects.Update;

@RestController
@RequiredArgsConstructor
public class WebhookController {

    private final VCryptoInfoBot vCryptoInfoBot;

    @PostMapping
    public BotApiMethod<?> handleWebhook(@RequestBody Update update) {
        return vCryptoInfoBot.onWebhookUpdateReceived(update);
    }
}
