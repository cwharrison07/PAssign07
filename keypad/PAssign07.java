package keypad;
/**
 * File: csci1302/keypad/PAssign07.java
 * Package: keypad
 * Author Chase Harrison
 * Created on: Oct 28, 2025
 * Last Modified; Oct 28, 2025
 * Description: Replicates a phone lock screen
 */

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class PAssign07 extends Application {
	
	String code = "1234";
	
	BorderPane mainPane = new BorderPane();
	
	
	// create a KeyPadPane
	 KeyPadPane keyPane = new KeyPadPane(); 
	 
	 
	 Label lblPasscode = new Label("Enter your passcode:");
	 
	 TextField txtInput = new TextField();
	 
	
	
	@Override // Override the start method in the Application class
	public void start(Stage primaryStage) {
		
		keyPane.setAlignment(Pos.CENTER);
		
		mainPane.setPadding(new Insets(10));
		
		// add KeyPane to BorderPane
		mainPane.setCenter(keyPane);
		mainPane.setTop(lblPasscode);
		mainPane.setBottom(txtInput);
		
		mainPane.setAlignment(keyPane, Pos.CENTER);
		mainPane.setAlignment(lblPasscode, Pos.CENTER);
		mainPane.setAlignment(txtInput, Pos.CENTER);
		
		// create your scene (400 x 400 to clearly show KeyPadPane)
		Scene scene = new Scene(mainPane, 200, 200);
		
		primaryStage.setTitle("Test KeyPadPane"); // Set the stage title
		primaryStage.setScene(scene); // Place the scene in the stage
		primaryStage.show(); // Display the stage
		
		((Button)(keyPane.getChildren().get(0))).setOnAction(new KeyHandler());
		((Button)(keyPane.getChildren().get(1))).setOnAction(new KeyHandler());
		((Button)(keyPane.getChildren().get(2))).setOnAction(new KeyHandler());
		((Button)(keyPane.getChildren().get(3))).setOnAction(new KeyHandler());
		((Button)(keyPane.getChildren().get(4))).setOnAction(new KeyHandler());
		((Button)(keyPane.getChildren().get(5))).setOnAction(new KeyHandler());
		((Button)(keyPane.getChildren().get(6))).setOnAction(new KeyHandler());
		((Button)(keyPane.getChildren().get(7))).setOnAction(new KeyHandler());
		((Button)(keyPane.getChildren().get(8))).setOnAction(new KeyHandler());
		((Button)(keyPane.getChildren().get(10))).setOnAction(new KeyHandler());
		
	}

	public static void main(String[] args) { 
		launch(args);
	}
	
	class KeyHandler implements EventHandler<ActionEvent> {
		@Override
		public void handle(ActionEvent e) {
			txtInput.setText(txtInput.getText() + ((Button)(e.getSource())).getText());
			if (txtInput.getText().length() == code.length()) {
				if (txtInput.getText().equals(code)) {
					txtInput.setText("Correct! Phone Unlocked!");
				} else {
					txtInput.setText("");
				}
			}
		}
	}
}
