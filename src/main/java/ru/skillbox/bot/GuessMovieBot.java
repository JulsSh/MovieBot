package ru.skillbox.bot;

import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import ru.skillbox.bot.command.CommandDispatcher;
import ru.skillbox.bot.game.GameManager;
import ru.skillbox.bot.game.GameSession;
import ru.skillbox.bot.game.Movie;
import ru.skillbox.bot.game.Question;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;

public class GuessMovieBot implements LongPollingSingleThreadUpdateConsumer {

    public static final int COLUMN_COUNT = 3;
    private final TelegramClient telegramClient;
    private final GameManager gameManager;
    private final List<Movie> movies;
    private final CommandDispatcher commandDispatcher;

    public GuessMovieBot(TelegramClient telegramClient, GameManager gameManager, List<Movie> movies) {
        this.telegramClient = telegramClient;
        this.commandDispatcher = new CommandDispatcher(telegramClient);
        this.gameManager = gameManager;
        this.movies = movies;
    }

    @Override
    public void consume(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            System.out.println("Message HAS NO TEXT in Update" + update.getUpdateId());
            return;
        }
        Message message = update.getMessage();
        String chatId = message.getChatId().toString();
        String userMessageText = message.getText();
        if (userMessageText.equalsIgnoreCase("/start")) {
            startNewGame(chatId);
        } else if (userMessageText.startsWith("/")) {
            commandDispatcher.dispatch(userMessageText, update);
        } else {
            handleUserGuess(chatId, userMessageText);
        }
    }

    private void handleUserGuess(String chatId, String userMessageText) {
        GameSession gameSession = gameManager.findGameSession(chatId);
        if (gameSession == null) {
            sendMessage(chatId,"Game not started. To start use command /start ");
            return;
        }

        Optional<Question> optionalQuestion = gameSession.getLastQuestion();
        if (optionalQuestion.isEmpty()) {
            sendMessage(chatId, "Questions are up. You balance : %d".formatted(gameSession.getScore()));
            gameManager.endGame(chatId);
            return;
        }
        Question lastQuestion = optionalQuestion.get();
        if (lastQuestion.isRightAnswer(userMessageText)) {
            gameSession.incrementScore();
            sendMessage(chatId, "Correct!, you current score: %d".formatted(gameSession.getScore()));
        } else {
            sendMessage(chatId, "Unfortunately, the answer is not correct. the correct answer is:  %s"
                    .formatted(lastQuestion.secretMovie().title()));
        }
        if(gameSession.isGameFinished()){
            sendMessage(chatId, "The game is over, your final score:  %d.".formatted(gameSession.getScore()));
            return;
        }
        sendNextMovie(chatId, gameSession);
    }

    private void sendMessage(String chatId, String text) {
        SendMessage message = SendMessage.builder()
                .chatId(chatId)
                .text(text)
                .build();
        try {
            telegramClient.execute(message);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    private void startNewGame(String chatId) {
        GameSession gameSession = gameManager.startNewGame(movies, chatId);
        sendNextMovie(chatId, gameSession);
    }

    private void sendNextMovie(String chatId, GameSession gameSession) {
        gameSession.getNextQuestion()
                .ifPresent(question -> sendPhoto(chatId, question.secretMovie().pathToImage(),
                        "Guess the movie title", new KeyboardBuilder().build(question.answerOptions(), COLUMN_COUNT)));
    }

    private void sendPhoto(String chatId, String imagePath, String caption, ReplyKeyboard replyKeyboard) {
        try {
            InputStream inputStream = getClass().getResourceAsStream(imagePath);
            if (inputStream == null) {
                System.out.println("image %s not found".formatted(imagePath));
                return;
            }
            InputFile inputFile = new InputFile(inputStream, imagePath);
            SendPhoto.SendPhotoBuilder photo = SendPhoto.builder()
                    .chatId(chatId)
                    .photo(inputFile)
                    .caption(caption);
            if(replyKeyboard != null){
                photo.replyMarkup(replyKeyboard);
            }


            telegramClient.execute(photo.build());
        } catch (TelegramApiException e) {
            e.printStackTrace();

        }
    }
}