package com.example.bot.telegrambot;

import com.example.bot.GeminiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.Arrays;


@Component
public class MyEchoBot extends TelegramLongPollingBot {

    @Value("${TELEGRAM_BOT_TOKEN}")
    private String botToken;

    @Value("${TELEGRAM_BOT_USERNAME}")
    private String botUsername;

    @Override
    public String getBotToken() {
        return botToken;
    }

    @Override
    public String getBotUsername() {
        return botUsername;
    }

    @Autowired
    private GeminiService geminiService;

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            Long chatId = update.getMessage().getChatId();
            String text = update.getMessage().getText();

            SendMessage message = new SendMessage();
            message.setChatId(chatId.toString());

            if ("/start".equals(text) || "/menu".equals(text)) {
                message.setText("🤖 AI-бот с Gemini готов!\nЗадавай любые вопросы:");
                message.setReplyMarkup(createMainMenu());
            } else {
                // Показываем "думаю..."
                try {
                    SendMessage thinking = new SendMessage(chatId.toString(), "🤖 Думаю...");
                    execute(thinking);

                    // AI отвечает
                    String aiAnswer = geminiService.ask(text);
                    message.setText(aiAnswer);
                    execute(message);
                } catch (TelegramApiException e) {
                    e.printStackTrace();
                }
            }
        }
    }


    private ReplyKeyboardMarkup createMainMenu() {
        ReplyKeyboardMarkup markup = new ReplyKeyboardMarkup();
        markup.setSelective(true);
        markup.setResizeKeyboard(true);

        KeyboardRow row1 = new KeyboardRow();
        row1.add(new KeyboardButton("🔄 Эхо"));
        row1.add(new KeyboardButton("📝 Тест"));

        KeyboardRow row2 = new KeyboardRow();
        row2.add(new KeyboardButton("/menu"));
        row2.add(new KeyboardButton("/start"));

        markup.setKeyboard(Arrays.asList(row1, row2));
        return markup;
    }


}
