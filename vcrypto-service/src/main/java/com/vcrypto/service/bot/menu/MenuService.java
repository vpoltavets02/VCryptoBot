package com.vcrypto.service.bot.menu;

import com.vcrypto.common.user.UserEntity;
import com.vcrypto.service.bot.user.UserService;
import lombok.RequiredArgsConstructor;
import org.telegram.telegrambots.meta.api.methods.BotApiMethod;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageReplyMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.vcrypto.common.constant.TokenConstants.tokens;

@RequiredArgsConstructor
public class MenuService {

    private final UserService userService;

    private static final String MAX_SIZE_TOKENS = "You have already added the maximum number of tokens to your list.\n" +
            "Please remove one or more token for having an opportunity to add new tokens";
    private static final String ADD_TOKEN = "Please chose the token that you would like to add:";
    private static final String EMPTY_TOKEN_LIST = "I can not perform deletion from your token list because it is empty";
    private static final String REMOVE_TOKEN = "Please chose the token that you would like to add:";

    public SendMessage getMenuMessage(long chatId, String messageText) {
        ReplyKeyboardMarkup replyKeyboardMenu = getReplyKeyboardMenu();
        return createMessageWithKeyboard(chatId, messageText, replyKeyboardMenu);
    }

    public SendMessage getAddTokenMessage(long chatId, int pageNum) {
        UserEntity user = userService.getUserById(chatId);
        List<String> userTokens = user.getTokens();
        if (userTokens.size() == 5) {
            return new SendMessage(String.valueOf(chatId), MAX_SIZE_TOKENS);
        }

        InlineKeyboardMarkup inlineKeyboardMarkup = getAddInlineKeyboard(pageNum);
        SendMessage sendMessage = new SendMessage(String.valueOf(chatId), ADD_TOKEN);
        sendMessage.enableMarkdown(true);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    public BotApiMethod<?> updateAddTokenKeyboard(long chatId, int pageNum, int messageId, String inlineMessageId) {
        InlineKeyboardMarkup inlineKeyboardMarkup = getAddInlineKeyboard(pageNum);
        return new EditMessageReplyMarkup(String.valueOf(chatId), messageId, inlineMessageId, inlineKeyboardMarkup);
    }

    public BotApiMethod<?> getRemoveTokenMessage(long userId) {
        String chatId = String.valueOf(userId);
        UserEntity user = userService.getUserById(userId);
        List<String> userTokens = user.getTokens();
        if (userTokens.isEmpty()) {
            return new SendMessage(chatId, EMPTY_TOKEN_LIST);
        }
        InlineKeyboardMarkup inlineKeyboardMarkup = getRemoveInlineKeyboard(userTokens);
        SendMessage sendMessage = new SendMessage(chatId, REMOVE_TOKEN);
        sendMessage.setReplyMarkup(inlineKeyboardMarkup);
        return sendMessage;
    }

    private SendMessage createMessageWithKeyboard(long chatId, String messageText,
                                                  ReplyKeyboardMarkup replyKeyboardMarkup) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.enableMarkdown(true);
        sendMessage.setChatId(String.valueOf(chatId));
        sendMessage.setText(messageText);
        sendMessage.setReplyMarkup(replyKeyboardMarkup);
        return sendMessage;
    }

    private ReplyKeyboardMarkup getReplyKeyboardMenu() {
        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        replyKeyboardMarkup.setSelective(true);
        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setOneTimeKeyboard(false);


        List<KeyboardRow> keyboard = new ArrayList<>();

        KeyboardRow row1 = new KeyboardRow();
        KeyboardRow row2 = new KeyboardRow();
        row1.add(new KeyboardButton("Add"));
        row1.add(new KeyboardButton("Remove"));
        row1.add((new KeyboardButton("Profile")));
        row2.add(new KeyboardButton("Rates"));
        row2.add(new KeyboardButton("Analytic"));
        keyboard.add(row1);
        keyboard.add(row2);
        replyKeyboardMarkup.setKeyboard(keyboard);
        return replyKeyboardMarkup;
    }

    private InlineKeyboardMarkup getAddInlineKeyboard(int pageNum) {
        int index = pageNum * 10;
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();
        List<InlineKeyboardButton> buttonsRow;
        InlineKeyboardButton button;
        Collections.sort(tokens);

        for (int i = 0; i < 5; i++) {
            buttonsRow = new ArrayList<>();
            for (int j = 0; j < 2; j++) {
                String token = tokens.get(index);
                button = new InlineKeyboardButton(token);
                button.setCallbackData("add " + token);
                buttonsRow.add(button);
                index++;
            }
            rows.add(buttonsRow);
        }

        if (pageNum == 0) {
            buttonsRow = new ArrayList<>();
            button = new InlineKeyboardButton(">>");
            button.setCallbackData("page " + (pageNum + 1));
            buttonsRow.add(button);
        } else if (pageNum == 9) {
            buttonsRow = new ArrayList<>();
            button = new InlineKeyboardButton("<<");
            button.setCallbackData("page " + (pageNum - 1));
            buttonsRow.add(button);
        } else {
            buttonsRow = new ArrayList<>();
            button = new InlineKeyboardButton("<<");
            button.setCallbackData("page " + (pageNum - 1));
            buttonsRow.add(button);
            button = new InlineKeyboardButton(">>");
            button.setCallbackData("page " + (pageNum + 1));
            buttonsRow.add(button);
        }
        rows.add(buttonsRow);

        return new InlineKeyboardMarkup(rows);
    }

    private InlineKeyboardMarkup getRemoveInlineKeyboard(List<String> userTokens) {
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();
        List<InlineKeyboardButton> row = userTokens.stream()
                .map(tokenName -> {
                    InlineKeyboardButton button = new InlineKeyboardButton(tokenName);
                    button.setCallbackData("remove " + tokenName);
                    return button;
                })
                .toList();
        rows.add(row);
        return new InlineKeyboardMarkup(rows);
    }
}
