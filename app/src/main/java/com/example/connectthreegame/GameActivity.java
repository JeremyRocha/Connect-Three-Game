package com.example.connectthreegame;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class GameActivity extends AppCompatActivity {
    //Create multi array for each space on the board
    String[][] board = new String[4][5]; //Creates new multi array with 4 arrays with 5 elements each to represent the "board"
    int[] increments = {0,0,0,0}; //Create variable to store increments for each row
    int playerScore = 0; //Variable for holding player score
    int computerScore = 0; //Variable for holding computer score
    ImageView[][] tokens = new ImageView[4][5]; //Empty Image view multi array to hold token images
    String username; //String to hold users names
    boolean winner = false; //Boolean to prevent computer from going first after win

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game); //Set view

        Intent intentObj = getIntent(); //Get intent object
        username = intentObj.getStringExtra("username"); //Gets username that was stored in intent
        TextView welcome = findViewById(R.id.welcome); //Variable for holding welcome text element
        welcome.setText("Welcome " + username); //Set text of welcom
        TextView score = findViewById(R.id.scoreboard); //Variable for holding scoreboard element
        score.setText(username + ": " + playerScore + " Comp: " + computerScore); //Set text of score board

        //Store each token element inside the multi array tokens
        tokens[0][0] = findViewById(R.id.tokenA1);
        tokens[0][1] = findViewById(R.id.tokenA2);
        tokens[0][2] = findViewById(R.id.tokenA3);
        tokens[0][3] = findViewById(R.id.tokenA4);
        tokens[0][4] = findViewById(R.id.tokenA5);
        tokens[1][0] = findViewById(R.id.tokenB1);
        tokens[1][1] = findViewById(R.id.tokenB2);
        tokens[1][2] = findViewById(R.id.tokenB3);
        tokens[1][3] = findViewById(R.id.tokenB4);
        tokens[1][4] = findViewById(R.id.tokenB5);
        tokens[2][0] = findViewById(R.id.tokenC1);
        tokens[2][1] = findViewById(R.id.tokenC2);
        tokens[2][2] = findViewById(R.id.tokenC3);
        tokens[2][3] = findViewById(R.id.tokenC4);
        tokens[2][4] = findViewById(R.id.tokenC5);
        tokens[3][0] = findViewById(R.id.tokenD1);
        tokens[3][1] = findViewById(R.id.tokenD2);
        tokens[3][2] = findViewById(R.id.tokenD3);
        tokens[3][3] = findViewById(R.id.tokenD4);
        tokens[3][4] = findViewById(R.id.tokenD5);

        //Variable for getting buttons
        Button share = findViewById(R.id.share); //Store share button
        Button backButton = findViewById(R.id.back); //Store back button
        Button columnAButton = findViewById(R.id.columnAButton); //Store column a button
        Button columnBButton = findViewById(R.id.columnBButton); //Store column b button
        Button columnCButton = findViewById(R.id.columnCButton); //Store column c button
        Button columnDButton = findViewById(R.id.columnDButton); //Store column d button
        share.setEnabled(false); //Disable share button till game is done
        share.setAlpha(0.5f); //Set opacity to half

        columnAButton.setOnClickListener(tokenButtonHandler); //Set click event for column button calling tokenButtonHandler function
        columnBButton.setOnClickListener(tokenButtonHandler); //Set click event for column button calling tokenButtonHandler function
        columnCButton.setOnClickListener(tokenButtonHandler); //Set click event for column button calling tokenButtonHandler function
        columnDButton.setOnClickListener(tokenButtonHandler); //Set click event for column button calling tokenButtonHandler function

        //Setup click event for share button
        share.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onShare(); //Call onShare function
            }
        });

        //Setup click event for back button
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentObj = new Intent(GameActivity.this, MainActivity.class);
                startActivity(intentObj); //Start activity passing the intent object
            }
        });
    }
    public void onShare() {
        Intent intentObj = new Intent(); //Create new intent obj
        intentObj.setAction(Intent.ACTION_SEND); //Set action to send
        intentObj.putExtra(Intent.EXTRA_TEXT, "The games score was: "+ username + ": " + playerScore + " - Computer: " + computerScore); //Adds the following text
        intentObj.setType("text/plain"); //Set text type

        Intent shareIntent = Intent.createChooser(intentObj, "Share Score"); //Shares score
        startActivity(shareIntent); //Starts activity
    }


    //tokenButtonHandler function to handle which column button was clicked
    private View.OnClickListener tokenButtonHandler = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Button backButton = findViewById(R.id.back); //Gets back button element
            backButton.setEnabled(false); //Disables back button on game start
            backButton.setAlpha(0.5f); //Set opacity to half
            //Checks which button was clicked
            if(v.getId() == R.id.columnAButton){
                tokenPlacer(increments[0], 0); //Calls tokenPlacer passing increment for that column and column "number"
            } else if (v.getId() == R.id.columnBButton) {
                tokenPlacer(increments[1], 1);  //Calls tokenPlacer passing increment for that column and column "number"
            } else if (v.getId() == R.id.columnCButton) {
                tokenPlacer(increments[2], 2);  //Calls tokenPlacer passing increment for that column and column "number"
            } else if (v.getId() == R.id.columnDButton) {
                tokenPlacer(increments[3], 3);  //Calls tokenPlacer passing increment for that column and column "number"
            }
            winner = false; //Set winner boolean to false so computer can play after player
        }
    };

    //Function for handling token placement
    public void tokenPlacer(int row, int column) {
        board[column][row] = "Player"; //Sets value of board tile to player
        tokens[column][row].setAlpha(1f); //Set opacity of token to 1
        tokens[column][row].setImageTintList(ColorStateList.valueOf(Color.parseColor("#F54927"))); //Set color of token to red for player
        increments[column]++; //Increase increment for specific column so token cant be place in same row
        if (increments[column] >= 5){ //If an increment is equal or great to 5
            columnFull(column); //Calls columnFull function passing the column "number"
        }

        decideWinner(); //Calls decide winner function to see if a win happened
        if(winner){return;} //If winner boolean is true returns to prevent computer from still playing
        computerPlacement(); //Calls computerPlacement function to handle computer move
    }

    //Function for handling if a column is full
    public void columnFull(int columnTracker){
        //If/else-if to check which column is full and disable corresponding button
        if(columnTracker == 0){
            Button buttonA = findViewById(R.id.columnAButton); //Get column a button
            buttonA.setEnabled(false); //Disable button from being pressed
            buttonA.setAlpha(0.5f); //Set opacity to half
        } else if (columnTracker == 1) {
            Button buttonB = findViewById(R.id.columnBButton); //Get column b button
            buttonB.setEnabled(false); //Disable button from being pressed
            buttonB.setAlpha(0.5f); //Set opacity to half
        }else if (columnTracker == 2) {
            Button buttonC = findViewById(R.id.columnCButton); //Get column c button
            buttonC.setEnabled(false); //Disable button from being pressed
            buttonC.setAlpha(0.5f); //Set opacity to half
        }else if (columnTracker == 3) {
            Button buttonD = findViewById(R.id.columnDButton); //Get column d button
            buttonD.setEnabled(false); //Disable button from being pressed
            buttonD.setAlpha(0.5f); //Set opacity to half
        }
        //If all columns are full and no winner, reset the board
        if(increments[0] == 5 && increments[1] == 5 && increments[2] == 5 && increments[3] == 5){
            resetBoard(); //Calls reset board function
        }
    }

    //Function for handling computer movement
    public void computerPlacement(){
        Random random = new Random(); //Creates a randomizer
        int columnChoice; //Variable for holding column choice
        do { //do the following
            columnChoice = random.nextInt(4); //Generate a random column choice
        }while (increments[columnChoice] >= 5); //Continues generating number if a column is full
        board[columnChoice][increments[columnChoice]] = "Computer"; //Set value of board tile to computer
        tokens[columnChoice][increments[columnChoice]].setAlpha(1f); //Set opacity of token to 1
        tokens[columnChoice][increments[columnChoice]].setImageTintList(ColorStateList.valueOf(Color.parseColor("#0C3FF7"))); //Set token color to blue for computer
        increments[columnChoice]++; //Increase increment for specific column so token cant be place in same row
        if(increments[columnChoice] >= 5){ //If an increment is equal or great to 5
            columnFull(columnChoice); //Calls columnFull function
        }
        decideWinner(); //Calls decideWinner function after each turn
    }

    //Function for determining if a winner was made
    public void decideWinner(){
        for (int i = 0; i <= 3; i++){ //Loop through each column
            for (int j = 0; j <= 4; j++){ //Loop through each row in the column
                if(board[i][j] == null){continue;} //If board tile has a value of null exits the for loop
                //Check for horizontal line win condition
                if(j <= 2 && !board[i][j].isEmpty() && board[i][j].equals(board[i][j+1]) && board[i][j].equals(board[i][j+2])){
                    if(board[i][j].equals("Player")){ //If the board tile value is equal to player
                        playerScore++; //Increases the players score
                    }else{ //Else increase computer as its the only other value it could be
                        computerScore++; //Increase computer scores
                    }
                    resetBoard(); //Calls resetBoard to rest board once winner is determined
                    return; //Returns so gameplay can continue
                }
                //Check Virtical Lines
                if(i <= 1 && !board[i][j].isEmpty() && board[i][j].equals(board[i+1][j]) && board[i][j].equals(board[i+2][j])){
                    if(board[i][j].equals("Player")){  //If the board tile value is equal to player
                        playerScore++; //Increases the players score
                    }else{ //Else increase computer as its the only other value it could be
                        computerScore++; //Increase computer scores
                    }
                    resetBoard(); //Calls resetBoard to rest board once winner is determined
                    return; //Returns so gameplay can continue
                }
                //Check diagonal line
                if(i <= 1 && j <= 2 && !board[i][j].isEmpty() && board[i][j].equals(board[i+1][j+1]) && board[i][j].equals(board[i+2][j+2])){
                    if(board[i][j].equals("Player")){  //If the board tile value is equal to player
                        playerScore++; //Increases the players score
                    }else{ //Else increase computer as its the only other value it could be
                        computerScore++; //Increase computer scores
                    }
                    resetBoard(); //Calls resetBoard to rest board once winner is determined
                    return; //Returns so gameplay can continue
                }
                //Check diagonal line left
                if(i >= 2 && j <= 2 && !board[i][j].isEmpty() && board[i][j].equals(board[i-1][j+1]) && board[i][j].equals(board[i-2][j+2])){
                    if(board[i][j].equals("Player")){  //If the board tile value is equal to player
                        playerScore++; //Increases the players score
                    }else{ //Else increase computer as its the only other value it could be
                        computerScore++; //Increase computer scores
                    }
                    resetBoard(); //Calls resetBoard to rest board once winner is determined
                    return; //Returns so gameplay can continue
                }
            }
        }
    }

    //Function to reset board after a winner has been determined
    public void resetBoard(){
        winner = true; //Set winner boolean to true to prevent computer from continuing turn
        TextView score = findViewById(R.id.scoreboard); //Get scoreboard element
        score.setText(username + ": " + playerScore + " Comp: " + computerScore); //Set text for scoreboard
        //Button array to hold each column button
        Button[] buttons = {findViewById(R.id.columnAButton), findViewById(R.id.columnBButton), findViewById(R.id.columnCButton), findViewById(R.id.columnDButton)};
        for (int i = 0; i <= 3; i++){ //Loops through each column
            for (int j = 0; j <= 4; j++) { //Loop through each row in the column
                board[i][j] = null; //Reset each board tile value to null
                tokens[i][j].setAlpha(0f); //Changes opacity to 0 so now tokens are "taken"
            }
            buttons[i].setEnabled(true); //Re-enables each column button
            buttons[i].setAlpha(1f); //Set opacity to full
            increments[i] = 0; //Set all increments back to 0 for each column
        }
        //Checks if player or computer reaches a score of three
        if( playerScore == 3){ //If player score is 3
            score.setText("You Won! Congratulations!"); //Set score text to congrats message
            gameOver(); //Call gameOver function
        } else if (computerScore == 3) { //If computer score is 3
            score.setText("You Lost! Better Luck Next Time!"); //Set score text to better luck next time message
            gameOver(); //Call gameOver function
        }
    }

    //Function for handling if a the game is over after a score reaches three
    public void gameOver(){
        //Button array for column buttons
        Button[] buttons = {findViewById(R.id.columnAButton), findViewById(R.id.columnBButton), findViewById(R.id.columnCButton), findViewById(R.id.columnDButton)};
        Button shareButton = findViewById(R.id.share); //Get share button
        Button backButton = findViewById(R.id.back); //Get back button
        for (int i = 0; i <= 3; i++){ //Loop through each column
            buttons[i].setEnabled(false); //disable all buttons
            buttons[i].setAlpha(0.5f); //Set opacity to half
        }
        shareButton.setEnabled(true); //Enable share button
        backButton.setEnabled(true); //Enable black button
        shareButton.setAlpha(1f); //Set opacity to full
        backButton.setAlpha(1f); //Set opacity to half
    }
}