package unit4;

public class UnitFour 
{
    //4.2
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
		
		
		//4.3
		/* DeMorgan's Laws
		 * 
		 * !(p && q) == !p || !q
		 * !(p || q) == !p && !q
		 * 
		 * Factor Out a NOT
		 * 1. !A && !B = !(A || B)
		 * 2. A && !B = !(!A || B)
		 * 3. !A || B = !(A && !B)
		 * 4. A  || !B = !(A && B)
		 * 
		 * Distribute a NOT
		 * 1. !(A || B) = !A && !B
		 * 2. !(!A && !B) = A || B
		 * 3. !(A  ||  B) = !A && !B
		 * 4. !(A  || !B) = !A && B
		 * 
		 */
		
		
		b = true;
		c = true;
		System.out.println("Factored ! with AND: " + !(b && c));
		System.out.println("Distributed ! with OR: " + (!b || !c));

		System.out.println();
		
		System.out.println("Factored ! with OR: " + !(b || c));
		System.out.println("Distributed ! with OR: " + (!b && !c));
		
		
		/*Exercises - Write the equivalent expression
		 * 
		 * !b && !c = !(b || c)
		 * b && !c = !(!b || c)
		 * b || !c = !(!b && c)
		 * !b || !c = !(b && c)
		 * !(!b && c) = b || !c
		 * !(b || !c) = !b && c
		 * !(!b || !c) b && c
		 * 
		 * 
		 * !(x > y && w > x) = (x <= y || w <= x)
		 * x <= z || y > m = !(x > z && y <= m)
		 */
	
		/*
		 * x >y
		 * !(x > y) = x<= y
		 * 
		 * x < y
		 * !(x < y) = x >= y
		 * 
		 * !((x > y) && (w < x)) = (x <= y || w >= x)
		 * 
		 */
	
		//4.4
		/*
		 * If Statement - Single Selection
		 * 
		 * condition is a Boolean expression
		 * 		if(<condition>)
		 * 		{
		 * 		//code to execute
		 * 		}
		 * 
		 * 
		 */
	
		//Example 1
		//Remember that x==10 and y==10
		if(x == y)
			System.out.println("x and y are equal");
		
		//Example 2
		if(x != y)
			System.out.println("x and y are not equal");
	
		//Example 3
		if(x < y)
			System.out.println("x is less than y");
	

		//Example 4
		if (x == y && x < 20)
		{
			x += y; //x == 20
			y *= x; //y = 200
		}
		
		if (y > x)
			System.out.println("y is greater than x"); //if there is only 1 statement, than you don't need { and }
		
		//Example 5
		if (y > x || x > y)
			System.out.println("x and y are not equal");
		
	
		//Example 6
		if (!(y <= x && x <= y)) //y > x || x > y
			System.out.println("x and y are not equal");
	
	
		//4.5
		/*
		 * If..Else Statement - Double Selection
		 * 
		 * if(<condition>)
		 * {
		 * 		//execute code here if condition is true
		 * }
		 * else
		 * {
		 * 		//execute code here if condition is false
		 * }
		 * 
		 */
	
		//Example 1
		x = 10;
		y = 10;
		if (x ==y)
		{
			System.out.println("x is equal to y");
		}
		else
		{
			System.out.println("x is not equal to y");
		}
		
		//Example 2
		if (x !=y)
		{
			System.out.println("x is not equal to y");
		}
		else
		{
			System.out.println("x is equal to y");

		}
		
		//Example 3
		if (x == y)
		{
			x += y; //x == 200
			y *= x; //y == 200
		}
		else
		{
			System.out.println("x is not equal to y");
		}
		
		//Example 4
		if(x < y)
		{
			System.out.println("x is less than y");
		}
		else
		{
			System.out.println("x is greater or equal to y");
		}
		
		//Example 5
		if(!(x >= y))
		{
			System.out.println("x is less than y");
		}
		else
		{
			System.out.println("x is not equal to y");
		}
		
		//Example 6 - what is printed after the double selection?
		if(x < y && y <= 200)
		{
			y %= 10;
			x--;
		}
		else
		{
			y -= x;
			x *= y;
		}
		System.out.println("x = " + x + " y = "+ y); //x == 19 y ==0

		//Example 7
		if(x < y && y <= 200) //short circuit
		{
			y %= 10;
			x--;
		}
		else
		{
			y -= x;
			x *= y;
		}
		System.out.println("x = " + x + " y = "+ y);
		
		//4.6 Stacking versus Nesting
		/*
		 * 
		 * Stacking
		 * if(<condition>)
		 * {
		 * }
		 *if(<condition>)
		 *{
		 *}
		 *
		 * Nesting - At Most Two Deep
		 *if(<condition>)
		 * {
		 * 	 	if(<condition>)
		 * 		{
		 * 			if(<condition>)
		 * 			{
		 * 
		 * 			}
		 * 		}
		 * 
		 * 
		 * }
		 * 
		 * Multiple Selection - Nested
		 *if(<condition>)
		 *{
		 *}
		 *else if(<condition>
		 *{
		 *}
		 *else if(<condition>
		 *{
		 *}
		 *else
		 *{
		 *}
		 */
		
		int grade = 99;
		
		//Example 1 - Stacking
		if (grade >= 97)
			System.out.println("A+");
		if (grade >= 93)
			System.out.println("A");
		if (grade >= 90)
			System.out.println("A-");
		if (grade >= 87)
			System.out.println("B+");
		if (grade >= 83)
			System.out.println("B");
		if (grade >= 80)
			System.out.println("B-");
		if (grade >= 77)
			System.out.println("C+");
		if (grade >= 73)
			System.out.println("C");
		if (grade >= 70)
			System.out.println("C-");
		if (grade >= 67)
			System.out.println("D+");
		if (grade >= 63)
			System.out.println("D");
		if (grade >= 60)
			System.out.println("D-");
		if (grade < 60)
			System.out.println("F");

		//Example 2 - Nesting - Only passing grades
		if(grade >= 60)
		{
			if(grade >= 70)
			{
				if(grade >= 80)
				{
					if(grade >= 90)
					{
						System.out.println("Passed an A- or higher");
					}
					
				System.out.println("Passed with B- or higher");

				}
			System.out.println("Passed an c- or higher");
		
				
			}

		System.out.println("Passed");

		}
		
		
		
		//Example 3 - Nesting - Multiple Selection
		if (grade >= 97)
			System.out.println("A+");
		else if (grade >= 93)
			System.out.println("A");
		else if (grade >= 90)
			System.out.println("A-");
		else if (grade >= 87)
			System.out.println("B+");
		else if (grade >= 83)
			System.out.println("B");
		else if (grade >= 80)
			System.out.println("B-");
		else if (grade >= 77)
			System.out.println("C+");
		else if (grade >= 73)
			System.out.println("C");
		else if (grade >= 70)
			System.out.println("C-");
		else if (grade >= 67)
			System.out.println("D+");
		else if (grade >= 63)
			System.out.println("D");
		else if (grade >= 60)
			System.out.println("D-");
		else
			System.out.println("F");
		
		
		
	}

}
