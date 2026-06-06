package org.example.rockpaperscissors;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class HelloController {
    @FXML private ImageView computer;
    @FXML private Label computerScore;
    @FXML private Label playerScore;
    @FXML private Label result;
    @FXML private ImageView player;

    private Player humanPlayer = new HumanPlayer();
    private Player aiPlayer = new ComputerPlayer();

    @FXML
    private void playerturn(ActionEvent event) {
        // Get the ID of whichever button was clicked (e.g., "rockButton")
        String buttonId = ((Button) event.getSource()).getId();

        // POLYMORPHISM & ABSTRACTION: Let the individual player objects decide their moves
        String playerChoice = humanPlayer.makeChoice(buttonId);
        String computerChoice = aiPlayer.makeChoice(null);

        // Update the UI Images cleanly
        updateImage(player, playerChoice);
        updateImage(computer, computerChoice);

        // Run the game rules to see who won
        winner(playerChoice, computerChoice);
    }

    private void updateImage(ImageView view, String choice) {
        try {
            String path = "/org/example/rockpaperscissors/images/" + choice + ".png";
            java.net.URL imageUrl = getClass().getResource(path);
            if (imageUrl != null) {
                view.setImage(new Image(imageUrl.toExternalForm()));
            } else {
                System.out.println("CRITICAL: File not found at: " + path);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void playerWin() {
        result.setText("You Win");
        humanPlayer.incrementScore();
        playerScore.setText(String.valueOf(humanPlayer.getScore()));
    }

    public void computerWin() {
        result.setText("You Lose");
        aiPlayer.incrementScore();
        computerScore.setText(String.valueOf(aiPlayer.getScore()));
    }

    public void draw(){
        result.setText("Draw");
    }

    private void winner(String playerChoice, String computerChoice) {
        if (playerChoice.equals(computerChoice)) {
            draw();
            return;
        }
        if (playerChoice.equals("rock")) {
            if (computerChoice.equals("paper")){
                computerWin();
            }
            else if (computerChoice.equals("scissors")) {
                playerWin();
            }
        }
        else if (playerChoice.equals("paper")) {
            if (computerChoice.equals("rock")) {
                playerWin();
            }
            else if (computerChoice.equals("scissors")) {
                computerWin();
            }
        }
        else { // scissors
            if (computerChoice.equals("rock")) {
                computerWin();
            }
            else if (computerChoice.equals("paper")) {
                playerWin();
            }
        }
    }
}
