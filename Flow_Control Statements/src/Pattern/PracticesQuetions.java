package Pattern;

public class PracticesQuetions {
	public static void main(String[] args) {
//		
		//// EASY • Nested for loop / 1. Square Star Pattern
//		for(int i = 1; i<=5; i++) {
//			for(int j = 1; j<= 5; j++) {
//				
//			
//			System.out.print("* ");
//			}
//			System.out.println();
//		}

//
//
		//// 2. Rectangle Star Pattern
//	    * * * * * * *
//		* * * * * * *
//		* * * * * * *
//		* * * * * * *
//		int row = 4;
//	    int cloumn = 5;
//		for(int i = 1; i <=row; i++) {
//			for(int j= 1;j<= cloumn; j++) {
//		     System.out.print("* ");
//				
//			}
//			System.out.println();
//		}

//
//
		//// 3. Right-Angled Triangle.
//
//* 
//* * 
//* * * 
//* * * * 
//* * * * * 
//		for (int i = 1; i <= 5; i++) {
//			for (int j = 1; j <= i; j++) {
//				System.out.print("* ");
//			}
//			System.out.println();
//		}

//

//
		//// 4. Inverted Right-Angled Triangle
//		
//		* * * * * 
//		* * * * 
//		* * * 
//		* * 
//		* 
//
//		for(int i= 5; i>= 1; i--) {
//			for(int j = 1; j <=i; j++) {
//				System.out.print("* ");
//			}
//			System.out.println();
//		}

		//
//
		//// 5 . Left-Aligned Triangle
//        *
//      * *
//    * * *
//  * * * *
//* * * * *

//		for (int i = 1; i <= 5; i++) {
//			for (int j = 1; j <= 5 - i; j++) {
//				System.out.print("  ");
//			}
//
//			for (int j = 1; j <= i; j++) {
//				System.out.print("* ");
//			}
//
//			System.out.println();
//		}
		///
//
////		6 . Inverted Left-Aligned Triangle
//		* * * * * 
//		  * * * * 
//		    * * * 
//		      * * 
//		        * 
//		
//		for (int i = 5; i >= 1; i--) {
//			for (int j = 1; j <= 5 - i; j++) {
//				System.out.print("  ");
//			}
//
//			for (int j = 1; j <= i; j++) {
//				System.out.print("* ");
//			}
//
//			System.out.println();
//		}
//
//
		
////		7 . Pyramid Star Pattern
//        *
//      * * *
//    * * * * *
//  * * * * * * *
//* * * * * * * * *
		
//		for(int i = 1; i<= 5; i++) {
//			for(int j = 1; j<=5-i; j++) {
//				System.out.print(" ");
//			}
//			for(int j = 1; j<= 2*i-1; j++) {
//				System.out.print("* ");
//				
//			}
//			System.out.println();
//			
//		}
//
//
////		8. Inverted Pyramid Star Pattern
//		* * * * * * * * * 
//		 * * * * * * * 
//		  * * * * * 
//		   * * * 
//		    * 
//
//		for(int i = 5; i>= 1; i--) {
//			for(int j = 1; j<=5-i; j++) {
//				System.out.print(" ");
//			}
//			for(int j =1; j<=2*i-1; j++) {
//				System.out.print("* ");
//			}
//			System.out.println();
//		}
//
//
////		9. Diamond Star Pattern
//        *
//      * * *
//    * * * * *
//  * * * * * * *
//* * * * * * * * *
//  * * * * * * *
//    * * * * *
//      * * *
//        *
		
	
//		for(int i = 1; i <= 5; i++)
//		{
//		    for(int j = 1; j <= 5-i; j++)
//		    {
//		        System.out.print("  ");
//		    }
//
//		    for(int j = 1; j <= 2*i-1; j++)
//		    {
//		        System.out.print("* ");
//		    }
//
//		    System.out.println();
//		}
//
//		for(int i = 4; i >= 1; i--)
//		{
//		    for(int j = 1; j <= 5-i; j++)
//		    {
//		        System.out.print("  ");
//		    }
//
//		    for(int j = 1; j <= 2*i-1; j++)
//		    {
//		        System.out.print("* ");
//		    }
//
//		    System.out.println();
//		}}
////
//
////	10. Hollow Square Star Pattern
//* * * * *
//*       *
//*       *
//*       *
//* * * * *
//		for(int i = 1; i <= 5; i++)
//		{
//		    for(int j = 1; j <= 5; j++)
//		    {
//		        if(i == 1 || i == 5 || j == 1 || j == 5)
//		        {
//		            System.out.print("* ");
//		        }
//		        else
//		        {
//		            System.out.print("  ");
//		        }
//		    }
//
//		    System.out.println();
//		}

//
//
//
//		Level 2: Number Patterns (11–20)
//		EASY TO MEDIUM
//		11
//		Print numbers in a square
//
//		12
//		Print numbers in a right triangle
//
//		13
//		Print numbers in an inverted triangle
//
//		14
//		Repeat the same number in each row
//
//		15
//		Print increasing numbers continuously
//
//		16
//		Print decreasing numbers in each row
//
//		17
//		Print row numbers in a triangle
//
//		18
//		Print reverse numbers in a triangle
//
//		19
//		Print 1 and 0 pattern
//
//		20
//		Print Floyd's Triangle
//
//
//		Level 3: Alphabet Patterns (21–30)
//		MEDIUM
//		21
//		Print A in a square pattern
//
//		22
//		Print alphabets in a triangle
//
//		23
//		Print repeated alphabets in each row
//
//		24
//		Print increasing alphabets in each row
//
//		25
//		Print reverse alphabets
//
//		26
//		Print alphabet pyramid
//
//		27
//		Print inverted alphabet pyramid
//
//		28
//		Print continuous alphabets in triangle
//
//		29
//		Print A B C D pattern
//
//		30
//		Print alphabet diamond pattern
//
//
//		Level 4: Advanced Star & Number Patterns (31–40)
//		MEDIUM TO HARD
//		31
//		Hollow right triangle
//
//		32
//		Hollow pyramid
//
//		33
//		Hollow inverted pyramid
//
//		34
//		Hollow diamond
//
//		35
//		Butterfly star pattern
//
//		36
//		Hourglass star pattern
//
//		37
//		Sandglass star pattern
//
//		38
//		Pascal's Triangle
//
//		39
//		Number pyramid palindrome
//
//		40
//		Concentric square number pattern
//
//
//		Level 5: Tricky Logic Patterns (41–50)
//		HARD • Interview-level logic building
//		41
//		Print X star pattern
//
//		42
//		Print plus (+) star pattern
//
//		43
//		Print cross diagonal pattern
//
//		44
//		Print right Pascal's triangle
//
//		45
//		Print left Pascal's triangle
//
//		46
//		Print binary triangle pattern
//
//		47
//		Print zigzag star pattern
//
//		48
//		Print spiral number pattern
//
//		49. Print diamond number pattern
//
//		50 .Print butterfly number pattern
	}
}




