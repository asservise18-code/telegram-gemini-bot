package com.example.bot;

import com.example.bot.telegrambot.MyEchoBot;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Component
public class BotInitializer {

    private final MyEchoBot myEchoBot;

    public BotInitializer(MyEchoBot myEchoBot) {
        this.myEchoBot = myEchoBot;
    }

    @EventListener
    public void handleContextRefresh(ContextRefreshedEvent event) {
        try {
            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            botsApi.registerBot(myEchoBot);
            System.out.println("✅ Бот зарегистрирован: " + myEchoBot.getBotUsername());
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}
