package game;

import org.junit.jupiter.api.Test;
import ru.skillbox.bot.game.Movie;
import ru.skillbox.bot.game.Question;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class QuestionTest {
    @Test
    public void whenOtionsContainSecretMovie_themQuestionIsCreated(){
        var question = new Question(
                new Movie("a", "p"),
                        List.of("a", "b")
        );
        assertNotEquals(null, question);
    }

}
