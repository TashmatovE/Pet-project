package com.tashmatov.petproject.tgbot.springbot.bot.commands;

import com.tashmatov.petproject.tgbot.springbot.bot.events.MessageEvent;
import com.tashmatov.petproject.tgbot.springbot.bot.model.UserState;
import com.tashmatov.petproject.tgbot.springbot.bot.service.KeyboardService;
import com.tashmatov.petproject.tgbot.springbot.bot.service.LocalizationService;
import com.tashmatov.petproject.tgbot.springbot.bot.service.MessageTrackerService;
import com.tashmatov.petproject.tgbot.springbot.bot.service.UserSessionService;
import com.tashmatov.petproject.tgbot.springbot.bot.service.expert.ExpertService;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;

@Component
public class ExpertSelectCallbackCommand implements Command {
    private final ApplicationEventPublisher eventPublisher;
    private final LocalizationService localizationService;
    private final UserSessionService userSessionService;
    private final ExpertService expertService;
    private final MessageTrackerService messageTrackerService;

    public ExpertSelectCallbackCommand(ApplicationEventPublisher eventPublisher, LocalizationService localizationService, UserSessionService userSessionService, KeyboardService keyboardService, ExpertService expertService, MessageTrackerService messageTrackerService) {
        this.eventPublisher = eventPublisher;
        this.localizationService = localizationService;
        this.userSessionService = userSessionService;
        this.expertService = expertService;
        this.messageTrackerService = messageTrackerService;
    }

    @Override
    public boolean canHandle(Update update) {
        if (!update.hasCallbackQuery()) {
            return false;
        }
        String callbackData = update.getCallbackQuery().getData();
        return callbackData.startsWith(ExpertsCommand.EXPERT_PREFIX);
    }

    @Override
    public void handle(Update update) {
        Long chatId = update.getCallbackQuery().getMessage().getChatId();
        messageTrackerService.deleteLastMessage(chatId);
        String callbackData = update.getCallbackQuery().getData();
        String expertId = callbackData.substring(ExpertsCommand.EXPERT_PREFIX.length());
        userSessionService.setSelectedExpertId(chatId, expertId);
        userSessionService.setUserState(chatId, UserState.WAITING_FOR_EXPERT_QUESTION);
        var expert = expertService.getExpertById(
                expertId,
                userSessionService.getLocale(chatId)
        );
        String selectedExpertText = localizationService.getLocalMessage(
                chatId,
                "ask.expert.selected",
                expert
        );
        userSessionService.getLocale(chatId);
        SendMessage message = SendMessage.builder()
                .chatId(chatId.toString())
                .text(selectedExpertText)
                .build();
        eventPublisher.publishEvent(new MessageEvent(this, message));
    }

    @Override
    public String getCommand() {
        return CommandName.EXPERTS.getName() + "_SELECT_CALLBACK";
    }
}
