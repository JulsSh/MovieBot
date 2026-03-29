package ru.skillbox.bot;
import java.util.ArrayList;
import java.util.List;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

public class KeyboardBuilder {
    public ReplyKeyboard build(List<String> answerOptions, int columnCount){
        List<KeyboardRow> keyboardRows = new ArrayList<>();
        int index=0;
        while (index<answerOptions.size()){
            KeyboardRow  row = new KeyboardRow();
            for(int i=0; i<columnCount && index <answerOptions.size(); i++){
                row.add(new KeyboardButton(answerOptions.get(index++)));
            }
            keyboardRows.add(row);
        }
        return ReplyKeyboardMarkup.builder()
                .keyboard(keyboardRows)
                .resizeKeyboard(true)
                .oneTimeKeyboard(true)
                .build();
    }
}