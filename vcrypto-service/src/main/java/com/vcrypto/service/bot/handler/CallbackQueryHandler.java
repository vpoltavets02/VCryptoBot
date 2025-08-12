package com.vcrypto.service.bot.handler;

import com.vcrypto.service.bot.menu.MenuService;
import lombok.RequiredArgsConstructor;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;

@RequiredArgsConstructor
public class CallbackQueryHandler {

    private final MenuService menuService;
    private final ActionHandler actionHandler;

    public BotApiMethod<?> handleCallbackQuery(CallbackQuery callbackQuery) {
        long userId = callbackQuery.getFrom().getId();
        String data = callbackQuery.getData();

        if (data.contains("page")) {
            int messageId = callbackQuery.getMessage().getMessageId();
            String inlineMessageId = callbackQuery.getInlineMessageId();
            int pageNum = Integer.parseInt(String.valueOf(data.charAt(data.length() - 1)));
            return menuService.updateAddTokenKeyboard(userId, pageNum, messageId, inlineMessageId);
        } else if (data.startsWith("add")) {
            String tokenName = data.split(" ")[1].trim();
            return actionHandler.addToken(userId, tokenName);
        } else if (data.startsWith("remove")) {
            String tokenName = data.split(" ")[1].trim();
            return actionHandler.removeToken(userId, tokenName);
        }

        return null;
    }
}
