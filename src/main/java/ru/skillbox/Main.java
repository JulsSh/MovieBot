package ru.skillbox;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import ru.skillbox.bot.GuessMovieBot;
import ru.skillbox.bot.MovieParser;
import ru.skillbox.bot.config.Config;
import ru.skillbox.bot.config.ConfigReader;
import ru.skillbox.bot.config.ConfigReaderEnvironment;
import ru.skillbox.bot.game.GameManager;
import ru.skillbox.bot.game.Movie;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        ConfigReader configReader =new ConfigReaderEnvironment();
        Config config = configReader.read();

        TelegramClient telegramClient = new OkHttpTelegramClient(config.botApiToken());
        GameManager gameManager = new GameManager();

        List<Movie> movies= new MovieParser().parseMovies("/movies.csv");
        System.out.println(movies);

        try (TelegramBotsLongPollingApplication telegramBotsLongPollingApplication= new TelegramBotsLongPollingApplication()){
            telegramBotsLongPollingApplication.registerBot(config.botApiToken(), new GuessMovieBot(telegramClient, gameManager, movies));
            System.out.println("Bot started");
            Thread.currentThread().join();
        } catch (Exception e) {
           e.printStackTrace();
        }
    }
}