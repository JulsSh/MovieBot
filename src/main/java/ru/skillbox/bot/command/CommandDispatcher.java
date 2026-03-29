package ru.skillbox.bot.command;

import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.util.HashMap;
import java.util.Map;

public class CommandDispatcher {
    private final Map<String, Command> commandMap = new HashMap<>();

    public CommandDispatcher(TelegramClient telegramClient){
        commandMap.put("/start", new StartCommand(telegramClient));
        commandMap.put("/myid", new UserIdCommand(telegramClient));
    }

    public void dispatch(String commandText, Update update) {
        String commandKey = commandText.split("\\s+")[0].toLowerCase();
        Command command = commandMap.get(commandKey);

        System.out.printf("Processing command: %s%n", commandText);

        if (command != null) {
            command.execute(update);
        } else {
            System.out.printf("Command not found: %s%n", commandText);
        }
    }
}
