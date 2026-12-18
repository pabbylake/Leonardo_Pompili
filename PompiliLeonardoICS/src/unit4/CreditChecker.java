package unit4;

import java.awt.Color;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class CreditChecker extends JFrame
{
	//contentPane
	private Container contentPane;
	DecimalFormat dollars = new DecimalFormat("$0.00");
	
	private JLabel accountNumberJLabel, startingBalanceJLabel, totalChargesJLabel,
	               totalCreditsJLabel, creditLimitJLabel, newBalanceJLabel;
	
	private JTextField accountNumberJTextField, startingBalanceJTextField, totalChargesJTextField,
	                   totalCreditsJTextField, creditLimitJTextField, newBalanceJTextField, 
	                   creditStandingJTextField;
	
	private JButton calculateJButton;
	
	//constructor
	public CreditChecker()
	{
		createUserInterface();
	}
	
	

	private void setUpContentPane()
	{
		contentPane = getContentPane();
		contentPane.setLayout(null);
		contentPane.setBackground(Color.GRAY);
	}
	
	
	private JLabel setUpLabel(JLabel label, String text, int x, int y, int width, int height)
	{
		label = new JLabel(text);
		label.setBounds(x, y, width, height);
		label.setHorizontalAlignment(JTextField.CENTER);
		contentPane.add(label);
		return label;
	}
	
	private JTextField setUpTextField(JTextField field, String text, int x, int y, int width, int height)
	{
		field = new JTextField(text);
		field.setBounds(x, y, width, height);
		field.setHorizontalAlignment(JTextField.CENTER);
		contentPane.add(field);
		return field;
	}
	
	private JButton setUpButton(JButton button, String text, int x, int y, int width, int height)
	{
		button = new JButton(text);
		button.setBounds(x, y, width, height);
		contentPane.add(button);
		return button;
	}
	
	private void setUpWindow()
	{
		 this.setTitle( "Credit Checker" ); 
		 this.setBounds(400,400, 400, 500 );            
		 this.setVisible( true );                
		 this.setResizable(false);
	}
	
	

	private ActionListener createCalculateActionListener()
	{
		ActionListener listener = new ActionListener()
		{
			public void actionPerformed(ActionEvent event)
			{
				calculateJButtonActionPerformed(event);
			}
		};
		return listener;
	}
	
	private void calculateJButtonActionPerformed(ActionEvent event)
	{
		//work here
		try
		{
			//logic
			int accountNumber = Integer.parseInt(accountNumberJTextField.getText());
			double startingBalance = Double.parseDouble(startingBalanceJTextField.getText());
			double totalCharges = Double.parseDouble(totalChargesJTextField.getText());
			double totalCredits = Double.parseDouble(totalCreditsJTextField.getText());
			double creditLimit = Double.parseDouble(creditLimitJTextField.getText());
			
			//startingBalance + totalCharges - totalCredits <= creditLimit
			//You must stay within the credit limit
			
			
			
		}
		catch(Exception error)
		{
			
		}
	}
	
	
	private void createUserInterface()
	{
		this.setUpContentPane();
		
		accountNumberJLabel = this.setUpLabel(accountNumberJLabel, "Account number:", 70, 20, 120, 30);
		startingBalanceJLabel = this.setUpLabel(startingBalanceJLabel, "Starting balance: ", 70, 60, 120, 30);
		totalChargesJLabel = this.setUpLabel(totalChargesJLabel, "Total charges:", 70, 100, 120, 30);
        totalCreditsJLabel =  this.setUpLabel(totalCreditsJLabel, "Total credits:", 70, 140, 120, 30);
        creditLimitJLabel =  this.setUpLabel(creditLimitJLabel, "Credit limit:", 70, 180, 120, 30);
        newBalanceJLabel = this.setUpLabel(newBalanceJLabel, "New balance:", 70, 220, 120, 30);

        accountNumberJTextField = this.setUpTextField(accountNumberJTextField, "12345", 190, 20, 120, 30);
        startingBalanceJTextField = this.setUpTextField(startingBalanceJTextField, "500", 190, 60, 120, 30);
        totalChargesJTextField = this.setUpTextField(totalChargesJTextField, "100", 190, 100, 120, 30);
        totalCreditsJTextField =  this.setUpTextField(totalCreditsJTextField, "200", 190, 140, 120, 30);
        creditLimitJTextField = this.setUpTextField(creditLimitJTextField, "1000", 190, 180, 120, 30);
        newBalanceJTextField =  this.setUpTextField(newBalanceJTextField, "$400", 190, 220, 120, 30);
        newBalanceJTextField.setEditable(false);
        creditStandingJTextField = this.setUpTextField(creditStandingJTextField, "GOOD CREDIT STANDING", 10, 300, 380, 30);

		calculateJButton = this.setUpButton(calculateJButton, "Calculate", 150, 350, 80, 40);
		calculateJButton.addActionListener(this.createCalculateActionListener());
		
		this.setUpWindow();
	}

	
	
	public static void main(String[] args) 
	{
		CreditChecker app = new CreditChecker();
		app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

}
