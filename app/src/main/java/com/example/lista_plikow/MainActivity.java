package com.example.lista_plikow;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.io.*;

public class MainActivity extends AppCompatActivity {

    private final String FILE_NAME = "my_note.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView textView = findViewById(R.id.textViewFiles);

        //do zd4
        String[] files = fileList();

        StringBuilder builder = new StringBuilder();
        for (String file : files) {
            builder.append(file).append("\n");
        }

        textView.setText(builder.toString());

        //do zd5
        loadNoteSafe();
    }

    private void loadNoteSafe() {
        File file = new File(getFilesDir(), FILE_NAME);

        if (!file.exists()) {
            Toast.makeText(this, "Plik nie istnieje", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            FileInputStream fis = openFileInput(FILE_NAME);
            fis.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}