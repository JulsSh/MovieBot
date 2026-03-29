package ru.skillbox.bot.game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class GameSession {
    public static final int ANSWER_OPTIONS=5;
    private final List<Movie> movies;
    private final String playerId;
    private int score;
    private int currentMovieIndex;
    private Question lastQuestion;

    public GameSession(List<Movie> movies, String playerId) {
        this.movies = movies;
        this.playerId=playerId;
    }

    public Optional<Question> getNextQuestion(){
        if(currentMovieIndex>=movies.size()){
            lastQuestion=null;
            return Optional.empty();
        }
        Movie secretMovie = movies.get(currentMovieIndex);
        Question question = new Question(secretMovie, generateAnswerOptions(secretMovie));
        currentMovieIndex++;
        lastQuestion = question;
        return Optional.of(question);
    }

    private List<String> generateAnswerOptions(Movie secretMovie) {
        ArrayList<Movie> answerOptions = new ArrayList<>(movies);
        answerOptions.remove(secretMovie);

        Collections.shuffle(answerOptions);
        List<Movie> subMoviesForAnswer = new ArrayList<>(answerOptions.subList(0,
                Math.min(ANSWER_OPTIONS-1, answerOptions.size())));
        subMoviesForAnswer.add(secretMovie);
        Collections.shuffle(subMoviesForAnswer);
        return subMoviesForAnswer.stream()
                .map(Movie::title)
                .toList();
    }

    public Optional<Question> getLastQuestion(){
        return Optional.ofNullable(lastQuestion);
    }

    public boolean isGameFinished(){
        return currentMovieIndex>=movies.size();
    }

    public int getScore(){
        return score;
    }

    public void incrementScore(){
    score++;
    }

    public String getPlayerId() {
        return playerId;
    }
}
