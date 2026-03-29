package ru.skillbox.bot.keyboard;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;

public class MainKeyboard {

    public static ReplyKeyboardMarkup createKeyboard() {
       var keyboardRowList =  new ArrayList<KeyboardRow>();

       var row1 = new KeyboardRow();
        row1.add("/myid");
        row1.add("button 2");

        var row2 = new KeyboardRow();
        row2.add("button 3");


        keyboardRowList.add(row1);
        keyboardRowList.add(row2);


        return new ReplyKeyboardMarkup(keyboardRowList);
    }
}

