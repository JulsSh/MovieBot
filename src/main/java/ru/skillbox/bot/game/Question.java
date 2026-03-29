package ru.skillbox.bot.game;

import java.util.List;

public record Question(
        Movie secretMovie,
        List<String> answerOptions
) {
    public Question {
        if (!answerOptions.contains(secretMovie.title())) {
            throw new IllegalArgumentException("Correct answer is not included %s"
                    .formatted(answerOptions, secretMovie)
            );
        }
    }

    public boolean isRightAnswer(String guess) {
        return guess.equals(secretMovie.title());
    }
}
