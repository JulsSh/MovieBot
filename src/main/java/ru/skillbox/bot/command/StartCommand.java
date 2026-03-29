package ru.skillbox.bot.command;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import ru.skillbox.bot.keyboard.MainKeyboard;

public class StartCommand implements Command {
    private final String startText = """
            Этот _бот_ позволяет узнать свой *ID* в мессенджере Telegram.
            Для этого используйте команду /myid""";
    private final TelegramClient client;

    public StartCommand(TelegramClient client) {
        this.client = client;
    }

    @Override
    public void execute(Update update) {

        SendMessage sendMessage = SendMessage.builder()
                .chatId(update.getMessage().getChatId())
                .text(startText)
                .replyMarkup(MainKeyboard.createKeyboard())
                .build();

        try {
            client.execute(sendMessage);
        } catch (TelegramApiException e) {
            System.err.println("Could not send message in response of command /start");
            e.printStackTrace();
        }
    }
}
