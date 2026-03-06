package com.tashmatov.petproject.tgbot.springbot.bot.service.expert;

import com.tashmatov.petproject.tgbot.springbot.bot.service.LocalizationService;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ExpertService {
    private static final List<String> EXPERT_IDS = Arrays.asList(
            "alexandr-shustanov",
            "pavel-kislov",
            "mikhail-polivaha",
            "fedor-sazonov",
            "ilya-sazonov",
            "rustam-kuramshin",
            "alexandr-kuchuk"
    );

    private final Map<String, Expert> expertsByLocale = new ConcurrentHashMap<>();
    private final LocalizationService localizationService;

    public ExpertService(LocalizationService localizationService) {
        this.localizationService = localizationService;
        initializeExperts();
    }

    private void initializeExperts() {
        for (Locale locale : Arrays.asList(Locale.of("ru"), Locale.of("en"))) {
            for (String expertId : EXPERT_IDS) {
                getExpertById(expertId, locale); // теперь используем кеширующий метод
            }
        }
    }

    public Expert createExpertFromMessages(String expertId, Locale locale) {
        try {
            String fullNameKey = "expert." + expertId + ".fullName";
            String bioKey = "expert." + expertId + ".bio";
            String contactsKey = "expert." + expertId + ".contacts";
            String personaPromptKey = "expert." + expertId + ".personaPrompt";
            String fullName = localizationService.getLocalMessage(fullNameKey, locale);
            String bio = localizationService.getLocalMessage(bioKey, locale);
            String contacts = localizationService.getLocalMessage(contactsKey, locale);
            String personaPrompt = localizationService.getLocalMessage(personaPromptKey, locale);
            return new Expert(expertId, fullName, bio, contacts, personaPrompt);
            // ⚠️ НЕТ ВЫЗОВА expertsByLocale.put() – computeIfAbsent сделает это сам
        } catch (Exception exception) {
            throw new RuntimeException(
                    "Failed to load expert " + expertId + " for locale " + locale,
                    exception
            );
        }
    }

    public List<Expert> listExperts(Locale locale) {
        return EXPERT_IDS.stream().map(id -> getExpertById(id, locale)).toList();
    }

    public Expert getExpertById(String id, Locale locale) {
        final String expertId = (id == null) ? "default" : id;
        String cacheKey = locale.toLanguageTag() + "_" + expertId;
        return expertsByLocale.computeIfAbsent(
                cacheKey,
                k -> createExpertFromMessages(expertId, locale)
        );
    }
}