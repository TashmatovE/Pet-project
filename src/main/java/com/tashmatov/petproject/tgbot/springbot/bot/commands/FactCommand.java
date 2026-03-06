package com.tashmatov.petproject.tgbot.springbot.bot.commands;

import com.tashmatov.petproject.tgbot.springbot.bot.events.MessageEvent;
import com.tashmatov.petproject.tgbot.springbot.bot.service.AiService;
import com.tashmatov.petproject.tgbot.springbot.bot.service.LocalizationService;
import com.tashmatov.petproject.tgbot.springbot.bot.service.UserSessionService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Service
public class FactCommand implements Command {
    private final LocalizationService localizationService;
    private final ApplicationEventPublisher eventPublisher;
    private final UserSessionService userSessionService;
    private final AiService aiService;

    public FactCommand(LocalizationService localization,
                       ApplicationEventPublisher eventPublisher,
                       UserSessionService userSessionService,
                       AiService aiService) {
        this.localizationService = localization;
        this.eventPublisher = eventPublisher;
        this.userSessionService = userSessionService;
        this.aiService = aiService;
    }

    @Override
    public boolean canHandle(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return false;
        }
        String messageText = update.getMessage().getText();
        Long chatId = update.getMessage().getChatId();
        return messageText.equals(localizationService.getLocalMessage(chatId, "menu.fact"));
    }

    @Override
    public void handle(Update update) {
        Long chatId = update.getMessage().getChatId();
        String fact = aiService.randomFact(userSessionService.getLocale(chatId));
        SendMessage message = SendMessage.builder()
                .chatId(chatId.toString())
                .text(fact)
                .build();
        eventPublisher.publishEvent(new MessageEvent(this, message));
    }

    @Override
    public String getCommand() {
        return CommandName.FACT.getName();
    }
}