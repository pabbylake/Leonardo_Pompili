package unit4;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class WageCalculator extends JFrame
{
	
	
	//contentPane
	private Container contentPane;
	
	private JLabel hourlyWageJLabel, hoursWorkedJLabel, grossWagesJLabel;
	private JTextField hourlyWageJTextField, hoursWorkedJTextField, grossWagesJTextField;
	private JButton calculateJButton;

	DecimalFormat dollars = new DecimalFormat("$0.00");

	private final double MIN_WAGE = 15.92; //final means that this variable is a constant
	private final double MAX_WAGE = 1000.0;
	private final double MIN_HOURS = 0.5;
	private final double MAX_HOURS = 80.0;
	private final double MAX_WEEKLY_HOURS = 40.0;
	private final double TIME_AND_A_HALF = 1.5;
	
	//constructor
	public  WageCalculator()
	{
		createUserInterface();
	}

	
	private void setUpContentPane()
	{
		contentPane = getContentPane();
		contentPane.setLayout(null);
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
		 this.setTitle( "Wage Calculator" ); 
		 this.setBounds(400,400, 332, 360 );            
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
			double hourlyWage = Double.parseDouble(hourlyWageJTextField.getText());
			double hoursWorked = Double.parseDouble(hoursWorkedJTextField.getText());
			
			//do not hard code
			if(hourlyWage >= MIN_WAGE && hourlyWage <= MAX_WAGE && hoursWorked >= MIN_HOURS && hoursWorked <= MAX_HOURS)
			{
				//calculate weekly salary
				if(hoursWorked > MAX_WEEKLY_HOURS)
				{
					//overtime
					double salary = hourlyWage * MAX_WEEKLY_HOURS + 
							(hoursWorked - MAX_WEEKLY_HOURS) * TIME_AND_A_HALF * hourlyWage;
					
					grossWagesJTextField.setText(dollars.format(salary));
				}
				else
				{
					//regular pay
					double salary = hourlyWage * hoursWorked;
					
					grossWagesJTextField.setText(dollars.format(salary));
				}
			}
			else
			{
				//error
				JOptionPane.showMessageDialog(null,"Your hourly wage must" + "be 15.92 and the max must be ", "ERROR", //one way 
						JOptionPane.ERROR_MESSAGE);
				
				//other way
				if(hourlyWage < MIN_WAGE)
				{
					JOptionPane.showMessageDialog(null,"Your wage is too low." , "ERROR",
							JOptionPane.ERROR_MESSAGE);
				}
				else if (hourlyWage > MAX_WAGE)
				{
					JOptionPane.showMessageDialog(null,"Your wage is too high." , "ERROR",
							JOptionPane.ERROR_MESSAGE);
				}
				else if(hoursWorked < MIN_HOURS)
				{
					JOptionPane.showMessageDialog(null,"Your hours worked too low" , "ERROR",
							JOptionPane.ERROR_MESSAGE);
				}
				else if(hoursWorked > MAX_HOURS)
				{
					JOptionPane.showMessageDialog(null,"Your hours worked is too high" , "ERROR",
							JOptionPane.ERROR_MESSAGE);
				}
				
			}
		}
		catch(Exception error)
		{
			//error
		}
	}
	
	
	
	private void createUserInterface()
	{
		this.setUpContentPane();
		hourlyWageJLabel = this.setUpLabel(hourlyWageJLabel, "Hourly wage:", 20, 20, 100, 30);
		hoursWorkedJLabel = this.setUpLabel(hoursWorkedJLabel, "Hours worked:", 20, 60, 100, 30);
		grossWagesJLabel = this.setUpLabel(grossWagesJLabel, "Gross wages:", 20, 100, 100, 30);
		hourlyWageJTextField = this.setUpTextField(hourlyWageJTextField, "10", 130, 20, 100, 30);
		hoursWorkedJTextField = this.setUpTextField(hoursWorkedJTextField, "40", 130, 60, 100, 30);
		grossWagesJTextField = this.setUpTextField(grossWagesJTextField, "$400", 130, 100, 100, 30);
		grossWagesJTextField.setEditable(false);
		calculateJButton = this.setUpButton(calculateJButton, "Calculate", 120, 150, 100, 30);
		calculateJButton.addActionListener(this.createCalculateActionListener());
		this.setUpWindow();
	}
	
	
	public static void main(String[] args) 
	{
		WageCalculator app = new WageCalculator();
		app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

}
