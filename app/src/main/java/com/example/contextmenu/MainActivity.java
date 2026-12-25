package com.example.contextmenu;

import static java.lang.Integer.parseInt;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.contextmenu.R;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MainActivity extends AppCompatActivity {
    private static final int plus = 1, minus = 2, times = 3, div = 4;
    EditText text1, text2;
    TextView text3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        text1 = findViewById(R.id.number1);
        text2 = findViewById(R.id.number2);
        text3 = findViewById(R.id.result);

        registerForContextMenu(text3);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Choose an operation");
        menu.add(Menu.NONE, plus, Menu.NONE, "Add (+)");
        menu.add(Menu.NONE, minus, Menu.NONE, "Subtract (-)");
        menu.add(Menu.NONE, times, Menu.NONE, "Multiply (×)");
        menu.add(Menu.NONE, div, Menu.NONE, "Divide (÷)");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        int id = item.getItemId();

        String num1 = text1.getText().toString();
        String num2 = text2.getText().toString();
        if (!isValid(num1) || !isValid(num2)) {
            text3.setText("Enter two whole numbers (up to 9 digits)");
            return true;
        }
        int num3 = parseInt(num1);
        int num4 = parseInt(num2);

        String result;
        if (id == plus) {
            result = String.valueOf((long) num3 + num4);
        } else if (id == minus) {
            result = String.valueOf((long) num3 - num4);
        } else if (id == times) {
            result = String.valueOf((long) num3 * num4);
        } else if (id == div) {
            if (num4 == 0) {
                text3.setText("Cannot divide by zero");
                return true;
            }
            result = String.valueOf((long) num3 / num4);
        } else {
            return super.onContextItemSelected(item);
        }

        text3.setText(result);
        text1.setText("");
        text2.setText("");
        return true;
    }
// 3rd commit
    private boolean isValid(String s) {
        Pattern pattern = Pattern.compile("-?\\d{1,9}");
        Matcher m = pattern.matcher(s);
        return m.matches();
    }
}