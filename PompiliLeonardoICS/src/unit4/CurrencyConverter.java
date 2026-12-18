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

public class CurrencyConverter extends JFrame
{
	
	
	//contentPane
	private Container contentPane;
	DecimalFormat dollars = new DecimalFormat("$0.00");
	
	private JLabel dollarsJLabel, typeJLabel, convertedAmountJLabel;
	private JTextField dollarsJTextField, typeJTextField, convertedAmountJTextField;
	
	private JButton convertJButton;
	
	
	//Constructor
	public CurrencyConverter()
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
		 this.setTitle( "Currency Converter" ); 
		 this.setBounds(400,400, 340, 300 );            
		 this.setVisible( true );                
		 this.setResizable(false);
	}
	
	

	private ActionListener createConvertActionListener()
	{
		ActionListener listener = new ActionListener()
		{
			public void actionPerformed(ActionEvent event)
			{
				convertJButtonActionPerformed(event);
			}
		};
		return listener;
	}
	
	private void convertJButtonActionPerformed(ActionEvent event)
	{
		
			
		//work here
		try
		{
			//logic - DO NOT HARD CODE
			double dollars = Double.parseDouble(dollarsJTextField.getText());
			String type = typeJTextField.getText().toLowerCase();
			
			if(dollars >= 1 && dollars <= 100000)
			{
				if(type.equals("eur"))
				{
					double amount = dollars * .93;
					convertedAmountJTextField.setText(this.dollars.format(amount));
				}
				else if(type.equals("cad"))
				{
					double amount = dollars * 1.44;
					convertedAmountJTextField.setText(this.dollars.format(amount));
				}
				else if(type.equals("mxn"))
				{
					double amount = dollars * 19.90;
					convertedAmountJTextField.setText(this.dollars.format(amount));
				}
				
			}
			else
			{
				//error
			}
			
			
		}
		catch(Exception error)
		{
			
		}
			
		
		
	}
	
	
	private void createUserInterface()
	{
		this.setUpContentPane();
		
		dollarsJLabel = this.setUpLabel(dollarsJLabel, "Dollars($) to Convert:", 10, 20, 200, 40); 
		typeJLabel = this.setUpLabel(typeJLabel, "Type, EUR,CAD,AUD,or GPB:", 10, 60, 200, 40); 
		convertedAmountJLabel = this.setUpLabel(convertedAmountJLabel, "Converted Amount:", 10, 100, 200, 40);
		dollarsJTextField =  this.setUpTextField(dollarsJTextField, "100", 200, 20, 100, 40);
		typeJTextField =  this.setUpTextField(typeJTextField, "EUR", 200, 60, 100, 40);
		convertedAmountJTextField = this.setUpTextField(convertedAmountJTextField, "$121", 200, 100, 100, 40);
		
		convertJButton = this.setUpButton(convertJButton, "Convert", 120, 170, 100, 40);
		convertJButton.addActionListener(this.createConvertActionListener());
	
		this.setUpWindow();
	}



	public static void main(String[] args)
	{
		CurrencyConverter app = new CurrencyConverter();
		app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}

}
