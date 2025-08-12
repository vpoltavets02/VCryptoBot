package com.vcrypto.service.bot.handler;

import com.vcrypto.common.enums.VCryptoInfoBotState;
import com.vcrypto.service.bot.menu.MenuService;
import com.vcrypto.service.bot.user.UserService;
import lombok.RequiredArgsConstructor;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.objects.Message;

@RequiredArgsConstructor
public class TextMessageHandler {

    private final UserService userService;
    private final MenuService menuService;
    private final ActionHandler actionHandler;

    private static final String MENU_MESSAGE = "Chose the function from the menu below";

    public BotApiMethod<?> handle(Message message, VCryptoInfoBotState state) {
        long userId = message.getFrom().getId();

        if(!userService.isUserRegistered(userId)) {
            return actionHandler.saveNewUser(userId);
        }

        String username = message.getFrom().getUserName();

        switch (state) {
            case ADD -> {
                return menuService.getAddTokenMessage(userId, 0);
            }
            case REMOVE -> {
                return menuService.getRemoveTokenMessage(userId);
            }
            case PROFILE -> {
                return actionHandler.getUserProfile(userId, username);
            }
            case RATES -> {
                return actionHandler.getUserTokensRate(userId);
            }
            case ANALYTIC -> {
                return actionHandler.getUserTokenAnalytic(userId);
            }
            default -> {
                return menuService.getMenuMessage(userId, MENU_MESSAGE);
            }
        }
    }
}
