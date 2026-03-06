package com.tashmatov.petproject.tgbot.springbot.bot.commands;

import com.tashmatov.petproject.tgbot.springbot.bot.events.MessageEvent;
import com.tashmatov.petproject.tgbot.springbot.bot.model.UserSession;
import com.tashmatov.petproject.tgbot.springbot.bot.model.UserState;
import com.tashmatov.petproject.tgbot.springbot.bot.service.AiService;
import com.tashmatov.petproject.tgbot.springbot.bot.service.KeyboardService;
import com.tashmatov.petproject.tgbot.springbot.bot.service.LocalizationService;
import com.tashmatov.petproject.tgbot.springbot.bot.service.UserSessionService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.Locale;

@Component
public class AskExpertCommand implements Command {
    private final ApplicationEventPublisher eventPublisher;
    private final UserSessionService userSessionService;
    private final KeyboardService keyboardService;
    private final AiService aiService;

    public AskExpertCommand(ApplicationEventPublisher eventPublisher, LocalizationService localizationService, UserSessionService userSessionService, KeyboardService keyboardService, AiService aiService) {
        this.eventPublisher = eventPublisher;
        this.userSessionService = userSessionService;
        this.keyboardService = keyboardService;
        this.aiService = aiService;
    }

    @Override
    public boolean canHandle(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return false;
        }
        Long chatId = update.getMessage().getChatId();
        UserState userState = userSessionService.getUserState(chatId);
        return userState != null &&
                userState.equals(UserState.WAITING_FOR_EXPERT_QUESTION);
    }

    @Override
    public void handle(Update update) {
        Long chatId = update.getMessage().getChatId();
        String question = update.getMessage().getText();
        String selectedExpertId = userSessionService.getSelectedExpertId(chatId);
        Locale locale = userSessionService.getLocale(chatId);
        String answerAsExpert = aiService.answerAsExpert(
                selectedExpertId,
                question,
                locale
        );
        //Сбрасываем состояние пользователя
        userSessionService.setUserState(chatId, UserState.IDLE);
        SendMessage message = SendMessage.builder()
                        .chatId(chatId.toString())
                        .text(answerAsExpert)
                        .replyMarkup(keyboardService.mainMenu(chatId))
                        .build();
            eventPublisher.publishEvent(new MessageEvent(this, message));
        }

    @Override
    public String getCommand() {
        return CommandName.ASK_EXPERT.getName();
    }
}