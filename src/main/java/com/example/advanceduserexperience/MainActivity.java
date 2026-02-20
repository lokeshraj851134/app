package com.example.advanceduserexperience;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Android automatically selects correct layout based on screen size
        setContentView(R.layout.activity_main);
    }
}
