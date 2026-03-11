package com.example.connectthreegame;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Store game button in variable
        Button gameBtn = findViewById(R.id.gameButton);
        //Edit text field in variable
        EditText usernameField = findViewById(R.id.username);

        //Create event listener for button
        gameBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            //Define logic for what happens on button click
            public void onClick(View v) {
                if(usernameField.getText().toString().isEmpty()){
                    usernameField.setError("Please Enter a Username!");
                }else {
                    Intent intentObj = new Intent(MainActivity.this, GameActivity.class); //create intent object and passes from main activity to game activity
                    String username = usernameField.getText().toString(); //Gets username from edit text field as string and store it in variable
                    intentObj.putExtra("username", username); //Adds key to access username from intent object
                    startActivity(intentObj); //Start activity passing the intent object
                }
            }
        });
    }
}