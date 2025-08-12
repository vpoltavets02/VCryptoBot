package com.vcrypto.service.bot.handler;

import com.vcrypto.common.user.UserEntity;
import com.vcrypto.service.bot.menu.MenuService;
import com.vcrypto.service.bot.user.UserService;
import lombok.RequiredArgsConstructor;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

import java.util.Collections;
import java.util.List;

@RequiredArgsConstructor
public class ActionHandler {

    private final UserService userService;
    private final MenuService menuService;

    private static final int MAX_TOKENS_NUM = 5;

    private static final String WELCOME_MESSAGE = """
            Welcome to VCryptoInfoBot!
            This bot was developed for informing you about actual crypto currencies rate.
            Please use the menu below for managing the bot.""";
    public static final String TOKEN_ALREADY_ADDED = "You have already added %s to your list.\n" +
            "Please chose another one to add";
    public static final String SUCCESSFULLY_ADDED_TOKEN = "%s was successfully added to your token list";
    public static final String TOKEN_ALREADY_REMOVED = "You have already removed %s from your token list.\n" +
            "Please chose another one to remove";
    public static final String SUCCESSFULLY_REMOVED_TOKEN = "%s was successfully removed from your token list";
    private static final String MAX_SIZE_TOKENS = "You have already added the maximum number of tokens to your list.\n" +
            "Please remove one or more token for having an opportunity to add new tokens";
    private static final String PROFILE_TEMPLATE = "<b>Username:</b> %s\n" +
            "<b>Tokens list:</b> %s";

    public SendMessage saveNewUser(long userId) {
        userService.saveNewUser(userId);
        return menuService.getMenuMessage(userId, WELCOME_MESSAGE);
    }

    public SendMessage addToken(long userId, String tokenName) {
        String chatId = String.valueOf(userId);
        UserEntity user = userService.getUserById(userId);
        List<String> userTokens = user.getTokens();
        if (userTokens.contains(tokenName)) {
            return new SendMessage(chatId, String.format(TOKEN_ALREADY_ADDED, tokenName));
        } else if (userTokens.size() == MAX_TOKENS_NUM) {
            return new SendMessage(chatId, MAX_SIZE_TOKENS);
        } else {
            userTokens.add(tokenName);
            userService.updateUserTokens(userId, userTokens);
            return new SendMessage(chatId, String.format(SUCCESSFULLY_ADDED_TOKEN, tokenName));
        }
    }

    public SendMessage removeToken(long userId, String tokenName) {
        String chatId = String.valueOf(userId);
        UserEntity user = userService.getUserById(userId);
        List<String> userTokens = user.getTokens();
        if (!userTokens.contains(tokenName)) {
            return new SendMessage(chatId, String.format(TOKEN_ALREADY_REMOVED, tokenName));
        } else {
            userTokens.remove(tokenName);
            userService.updateUserTokens(userId, userTokens);
            return new SendMessage(chatId, String.format(SUCCESSFULLY_REMOVED_TOKEN, tokenName));
        }
    }

    public SendMessage getUserProfile(long userId, String username) {
        UserEntity user = userService.getUserById(userId);
        Collections.sort(user.getTokens());
        String tokens = user.getTokens().isEmpty() ? "Your tokens list is empty" :
                String.join(", ", user.getTokens());
        SendMessage sendMessage = new SendMessage(String.valueOf(userId),
                String.format(PROFILE_TEMPLATE, username, tokens));
        sendMessage.enableHtml(true);
        return sendMessage;
    }

    public SendMessage getUserTokensRate(long userId) {
        String response = userService.getUserCurrenciesRate(userId);
        SendMessage sendMessage = new SendMessage(String.valueOf(userId), response);
        sendMessage.enableHtml(true);
        return sendMessage;
    }

    public SendMessage getUserTokenAnalytic(long userId) {
        SendMessage sendMessage = new SendMessage(String.valueOf(userId), userService.getUserCurrenciesAnalytic(userId));
        sendMessage.enableHtml(true);
        return sendMessage;
    }
}
