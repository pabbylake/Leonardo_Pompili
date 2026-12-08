package unit4;

public class UnitFour 
{

	//Boolean Logic
	//AND is &&
	//OR is ||
	//NOT is !
	
	//Control structures
	/*
	 *  Three main types: Sequential, Selection, Repetition
	 *  
	 *  Sequential - line by line (STEP by STEP)
	 *  
	 *  Selection - if, if..else, switch
	 *  
	 *  Repetition - while, do..while, for
	 *  
	 *  
	 */
	
	
	
	public static void main(String[] args) 
	{
	
		boolean b = false;
		System.out.println(b);
		System.out.println(!b);
		
		b = true;
		System.out.println(b);
		System.out.println(!b);

		boolean c = true;
		System.out.println(b && c);
		System.out.println(b || c);

		b = 10 > 10;
		c = 6 < 5;
		System.out.println(b && c);
		System.out.println(b || c);
		
		int x = 10, y = 10;
		b = x >= y;
		c = y <= x;
		System.out.println(b == c);
		System.out.println(b != c);
		
		
		
	}

}
