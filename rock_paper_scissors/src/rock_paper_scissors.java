import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;

public class rock_paper_scissors {
	
	static int rock = 1, paper = 2, scissors = 3, humanChoice = 0;
	
	public static void main(String[] args) {
		
		
		String Text = "Please choose rock, paper, or scissors from the button below";
		
		
        // Create a window for the human to interact with
        JFrame frame = new JFrame("Rock or Paper or Scissors");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        //Makes it so the user cannot resize the frame
        frame.setResizable(false);

        // Create a panel to hold buttons
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());
        
        JLabel staticText = new JLabel(Text + "\n");

        // Create three buttons and assign values
        JButton button1 = new JButton("Rock");
        button1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                humanChoice = rock;
                showResult(frame);
                
            }
        });

        JButton button2 = new JButton("Paper");
        button2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	humanChoice = paper;
            	showResult(frame);
            	
            }
        });

        JButton button3 = new JButton("Scissors");
        button3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	humanChoice = scissors;
            	showResult(frame);
            	
            }
        });

        // Add buttons to the panel
        panel.add(staticText);
        panel.add(button1);
        panel.add(button2);
        panel.add(button3);

        // Add the panel to the frame
        frame.add(panel);

        // Set the frame size and make it visible
        frame.setSize(400, 100);
        frame.setVisible(true);
	}
        public static void showResult(JFrame frame) {
        	
        	Random randomRockPaperScissors = new Random ();
        	int computersChoice = randomRockPaperScissors.nextInt(3) + 1;
        	
        	String human = String.valueOf(humanChoice);
    		String computer = String.valueOf(computersChoice);
    		
    		if (((humanChoice == 1) || (computersChoice == 1)) && ((humanChoice == 2) || (computersChoice == 2))) {
    			System.out.println("Paper wraps rock!");
    		}else if (((humanChoice == 2) || (computersChoice == 2)) && ((humanChoice == 3) || (computersChoice == 3))){
    			System.out.println("Scissors cuts paper!");
    		}else if (((humanChoice == 3) || (computersChoice == 3)) && ((humanChoice == 1) || (computersChoice == 1))){
    			System.out.println("The rock smashes the scissors!");
    		}
    		
        	if (humanChoice == computersChoice) {
        		
        		//Converting the int to a string to then output the correct choice that was randomly generated
        		if (human.equals("1")) {
        			human = "rock";
        		}else if (human.equals("2")) {
        			human = "paper";
        		}else {
        			human = "scissors";
        		}
        		
        		//Converting the int to a string to then output the correct choice that was randomly generated
        		if (computer.equals("1")) {
        			computer = "rock";
        		}else if (computer.equals("2")) {
        			computer = "paper";
        		}else {
        			computer = "scissors";
        		}
        		
        		
        		
        		System.out.println("Its a tie of " + human + " and " + computer);
        		
        	}else if ((humanChoice == rock && computersChoice == scissors) || (humanChoice == paper && computersChoice == rock) || (humanChoice == scissors && computersChoice == paper)){
        		
        		//Converting the int to a string to then output the correct choice that was randomly generated
        		if (human.equals("1")) {
        			human = "rock";
        		}else if (human.equals("2")) {
        			human = "paper";
        		}else {
        			human = "scissors";
        		}
        		
        		//Converting the int to a string to then output the correct choice that was randomly generated
        		if (computer.equals("1")) {
        			computer = "rock";
        		}else if (computer.equals("2")) {
        			computer = "paper";
        		}else {
        			computer = "scissors";
        		}
        		
        		System.out.println("You win with " + human + " vs " + computer);
        	}else {
        		
        		//Converting the int to a string to then output the correct choice that they clicked
        		if (human.equals("1")) {
        			human = "rock";
        		}else if (human.equals("2")) {
        			human = "paper";
        		}else {
        			human = "scissors";
        		}
        		
        		//Converting the int to a string to then output the correct choice that was randomly generated
        		if (computer.equals("1")) {
        			computer = "rock";
        		}else if (computer.equals("2")) {
        			computer = "paper";
        		}else {
        			computer = "scissors";
        		}        		
        		
        		System.out.println("You lose with " + human + " vs " + computer);
        		frame.dispose();
        	}
        		
    }  
}