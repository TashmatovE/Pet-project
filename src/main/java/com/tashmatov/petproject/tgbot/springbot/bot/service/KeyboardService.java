package com.tashmatov.petproject.tgbot.springbot.bot.service;

import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;

@Service
public class KeyboardService {
    public final LocalizationService localizationService;

    public KeyboardService(LocalizationService localizationService) {
        this.localizationService = localizationService;
    }

    public ReplyKeyboard mainMenu(Long chatId) {
        List<KeyboardRow> keyboard = new ArrayList<>();
        KeyboardRow row1 = new KeyboardRow();
        // First row
        row1.add(localizationService.getLocalMessage(chatId, "menu.about"));
        row1.add(localizationService.getLocalMessage(chatId, "menu.fact"));
        keyboard.add(row1);
        // Second row
        KeyboardRow row2 = new KeyboardRow();
        row2.add(localizationService.getLocalMessage(chatId, "menu.language"));
        row2.add(localizationService.getLocalMessage(chatId, "menu.luck"));
        keyboard.add(row2);
        // Third row
        KeyboardRow row3 = new KeyboardRow();
        row3.add(localizationService.getLocalMessage(chatId, "menu.experts"));
        row3.add(localizationService.getLocalMessage(chatId, "menu.ask"));
        keyboard.add(row3);
        // Keyboard settings
        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup(keyboard);
        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setOneTimeKeyboard(false);

        return replyKeyboardMarkup;
    }
}
