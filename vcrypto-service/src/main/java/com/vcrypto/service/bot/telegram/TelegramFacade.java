package com.vcrypto.service.bot.telegram;

import com.vcrypto.common.enums.VCryptoInfoBotState;
import com.vcrypto.service.bot.handler.CallbackQueryHandler;
import com.vcrypto.service.bot.handler.TextMessageHandler;
import lombok.RequiredArgsConstructor;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;

import static com.vcrypto.common.enums.VCryptoInfoBotState.*;

@RequiredArgsConstructor
public class TelegramFacade {

    private final TextMessageHandler textMessageHandler;
    private final CallbackQueryHandler callbackQueryHandler;

    public BotApiMethod<?> handleUpdate(Update update) {
        if (update != null && update.hasMessage()) {
            return handleTextMessage(update.getMessage());
        } else if (update != null && update.hasCallbackQuery()) {
            return callbackQueryHandler.handleCallbackQuery(update.getCallbackQuery());
        }
        return null;
    }

    private BotApiMethod<?> handleTextMessage(Message message) {
        VCryptoInfoBotState state = START;
        String messageText = message.getText();
        switch (messageText) {
            case "Add" -> state = ADD;
            case "Remove" -> state = REMOVE;
            case "Profile" -> state = PROFILE;
            case "Rates" -> state = RATES;
            case "Analytic" -> state = ANALYTIC;
        }
        return textMessageHandler.handle(message, state);
    }
}
