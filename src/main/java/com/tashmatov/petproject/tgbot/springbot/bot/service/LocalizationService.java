package com.tashmatov.petproject.tgbot.springbot.bot.service;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class LocalizationService {
    private final UserSessionService userSessionService;
    private final MessageSource messageSource;

    LocalizationService(UserSessionService userSessionService, MessageSource messageSource) {
        this.userSessionService = userSessionService;
        this.messageSource = messageSource;
    }

    public String getLocalMessage(
            Long chatId,
            String key,
            Object... args
    ) {
        Locale locale = userSessionService.getLocale(chatId);
        return messageSource.getMessage(key, args, locale);
    }

    public String getLocalMessage(String key, Locale locale, Object... args) {
        return messageSource.getMessage(key, args, locale);
    }
}