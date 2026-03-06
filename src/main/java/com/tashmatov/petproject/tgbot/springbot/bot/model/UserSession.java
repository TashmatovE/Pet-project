package com.tashmatov.petproject.tgbot.springbot.bot.model;

import jakarta.persistence.*;

@Entity
@Table(name = "user_session")
public class UserSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    private Long id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "chat_id", unique = true, nullable = false)
    private Long chatId;

    @Column(name = "locale")
    private String locale;

    @Column(name = "user_state")
    private UserState userState;

    @Column(name = "selected_expert_id")
    private String selectedExpertId;

    @Column(name = "is_promo_activated")
    private Boolean isPromoActivated;

    public Boolean getPromoActivated() {
        return isPromoActivated;
    }

    public void setPromoActivated(Boolean promoActivated) {
        isPromoActivated = promoActivated;
    }

    public UserState getUserState() {
        return userState;
    }

    public void setUserState(UserState userState) {
        this.userState = userState;
    }

    public String getSelectedExpertId() {
        return selectedExpertId;
    }

    public void setSelectedExpertId(String selectedExpertId) {
        this.selectedExpertId = selectedExpertId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public Long getChatId() {
        return chatId;
    }

    public void setChatId(Long chatId) {
        this.chatId = chatId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


}
