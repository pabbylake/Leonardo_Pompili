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

public class Encryption extends JFrame
{

	//contentPane
		private Container contentPane;
	
		
		private JLabel fourDigitIntegerJLabel, encrytedDigitsJLabel;
		private JTextField fourDigitIntegerJTextField, 
		                   encryptDigit1JTextField, encryptDigit2JTextField, 
		                   encryptDigit3JTextField, encryptDigit4JTextField;
		
		private JButton encryptJButton;
		
		
		//Constructor
		public Encryption()
		{
			createUserInterface();
		}

		private void setUpContentPane()
		{
			contentPane = getContentPane();
			contentPane.setLayout(null);
			contentPane.setBackground(Color.PINK);
		}
		
		
		private JLabel setUpLabel(JLabel label, String text, int x, int y, int width, int height)
		{
			label = new JLabel(text);
			label.setBounds(x, y, width, height);
			contentPane.add(label);
			return label;
		}
		
		private JTextField setUpTextField(JTextField field, String text, int x, int y, int width, int height)
		{
			field = new JTextField(text);
			field.setBounds(x, y, width, height);
			field.setHorizontalAlignment(JTextField.CENTER);
			field.setEditable(false);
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
			 this.setTitle( "Encryption" ); 
			 this.setBounds(400,400, 350, 150 );            
			 this.setVisible( true );                
			 this.setResizable(false);
		}
		
		

		private ActionListener createEncryptionActionListener()
		{
			ActionListener listener = new ActionListener()
			{
				public void actionPerformed(ActionEvent event)
				{
					encryptionButtonActionPerformed(event);
				}
			};
			return listener;
		}
		
		private void encryptionButtonActionPerformed(ActionEvent event)
		{
			
			//work here
			try
			{
				//logic
				int fourDigitInteger = Integer.parseInt(fourDigitIntegerJTextField.getText());
				
				
				
				
				
			}
			catch(Exception error)
			{
				
			}
		}
		
		
		private void createUserInterface()
		{
			this.setUpContentPane();
			
			fourDigitIntegerJLabel = this.setUpLabel(fourDigitIntegerJLabel, "Enter 4-digit integer:", 10, 10, 150, 30);
			fourDigitIntegerJTextField = this.setUpTextField(fourDigitIntegerJTextField, "1234", 150, 10, 100, 30);
			fourDigitIntegerJTextField.setEditable(true);
			encryptJButton = this.setUpButton(encryptJButton, "Encrypt", 250, 10, 100, 30);
			encryptJButton.addActionListener(this.createEncryptionActionListener());
			encrytedDigitsJLabel = this.setUpLabel(encrytedDigitsJLabel, "Encrypted Digits:", 10, 60, 150, 30);
			
			encryptDigit1JTextField = this.setUpTextField(encryptDigit1JTextField, "5", 150, 60, 20, 30);
			encryptDigit2JTextField = this.setUpTextField(encryptDigit2JTextField, "6", 180, 60, 20, 30); 
			encryptDigit3JTextField = this.setUpTextField(encryptDigit3JTextField, "0", 210, 60, 20, 30);
			encryptDigit4JTextField = this.setUpTextField(encryptDigit4JTextField, "1", 240, 60, 20, 30);
			
			
			
			this.setUpWindow();
		}


		public static void main(String[] args) 
		{

			Encryption app = new Encryption();
			app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		}

}
