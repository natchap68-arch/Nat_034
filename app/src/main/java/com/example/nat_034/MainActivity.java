package com.example.nat_034;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Note note1 = new Note();
        Note note2 = new Note();
        User user1 = new User();

        note1.title = "Do Lab3";
        note1.content = "desing diagram,create class and odjectt";
        note1.getSummary();

        note2.title = "Share to github";

        user1.uselogin ="034";
        user1.usemame ="NAM";
        user1.password ="123456";

    }
}