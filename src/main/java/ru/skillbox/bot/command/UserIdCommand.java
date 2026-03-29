package ru.skillbox.bot.command;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

public class UserIdCommand implements Command {
    private final String answerPattern = "<u>Your id</u>: <code>%s</code>";
    private final TelegramClient client;

    public UserIdCommand(TelegramClient client) {
        this.client = client;
    }

    @Override
    public void execute(Update update) {
        long senderId = update.getMessage().getChatId();
        SendMessage sendMessage = SendMessage.builder()
                .chatId(senderId)
                .text(answerPattern.formatted(senderId))
                .build();
        sendMessage.enableHtml(true);
        try {
            client.execute(sendMessage);
        } catch (TelegramApiException e) {
            System.err.println("Could not send message in response of command /myId");
            e.printStackTrace();
        }
    }
}
