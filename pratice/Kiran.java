package pratice;

public class Kiran 
{
	
	//Q1   .recharge
	public void rec(double amo)
	{
		System.out.println("Reacharge sucesfull "+ amo);
		
	}
	//Q2.login system
	public boolean login(String name ,String pass)
	{
		if(name == "Sahil"&& pass == "1234")
		{
			return true;
		}
		return false;
	}
	//Q2 .  E-commerce Discount
//	Method calculateDiscount(double price) returns final price after discount.
	
	
	public double dis(double price)
	{
		double rr=price-(price * 0.10);
		return rr;
	}
	//Q4.Employee Salary
//   	Method calculateSalary(double basic) returns salary after HRA & DA.
	
	public double sal(double basic)
	{
		double hra=basic *0.20;
		double da = basic * 0.10;
		return basic + hra +da ;
	}
	
	// Q5. Bank Interest
//   	Method calculateInterest(double principal, double rate, int time).
	public void inte(double pri,double rate,int time)
	{
		System.out.println( (pri * rate * time ) / 100);
	}
	
	
	//Q6 .Food Ordering App
	//Method placeOrder(String item, int quantity) that prints bill.
	
	public void food (String item,int qua)
	{
	 double  price=100;
	 System.out.println("tem : "+ item );
	 System.out.println("Quantity : " +qua );
	 System.out.println("Bill : " + price *  qua);
	}
	
//	Q7.Electricity Bill
//	Method calculateBill(int units) returns total bill amount.
	
	public double Bill(int units)
	{
		int price= 10;
	int ty=	price * units;
		return ty ;
	}
	
//	Q8.Online Voting System
//	Method vote(int age) → allow only if age ≥ 18.
	
	public void vote (int age )
	{
		if(age >= 18 )
		{
		System.out.println("you can  vote ");
		}
		else
		{
			System.out.println("not eligible  for vote ");
		}
	}
//	Q 9. Ride Booking App
//	Method calculateFare(double distance).

	public void calF(double dis)
	{
		int kl=10;
		System.out.println( kl* dis);
	}
	
	
//	Q10.Password Strength Checker
//	Method checkPassword(String password) → return strong/weak.
	
	public String check(String pass)
	{
		if(pass.length()>=10)
		{
			return "Strong";
		}
		return "weak";
	}
//	Q11.Library System
//	Method issueBook(String bookName, boolean isAvailable).
	
	
	public void issue(String bookname,boolean isAvi)
	{
		if(isAvi)
		{ 
			System.out.println( bookname  + "  :---> IS Avalable");
		}
		else
		{
			System.out.println(bookname +"not avialble");
			
		}
	}
//	Q12.Shopping Cart Total
//	Method calculateTotal(double price1, double price2, double price3).
	
	public void caltotal(double price1,double price2,double price3)
	{
	
 		double  to= price1 +  price2 + price3 ;
	   System.out.println("total price : "+ to);
	}
	
//	Q13.Find Maximum Number
//	Method findMax(int a, int b, int c).
	
	public void max(int a,int b,int c)
	{
		if(a>=b&&a>=c)
		{
			System.out.println("A is greatter");
			
		}
		else if(b>=a&&b>=c)
		{
			System.out.println("B is greatter");
			
		}
		else
		{
			System.out.println("C is gratter ");
		}
		
	}
//	Q14.Prime Number Checker
//	Method isPrime(int num) → return true/false.
      
	
	public boolean prime(int num)
	{
		if(num <= 1 )
		{
			return false ;
		}
		for(int i=2;i<= num /2; i++)
		{
			if(num % i == 0)
			{
				return false ;
			}
		}
		return true ;
	}
	
	
//	Q15.Palindrome Checker
//	Method isPalindrome(int num).
	
	public void  pali(int num)
	{
		int rr= num;
	  	int rev =0;
	  	  while(num > 0)
	  	  {
		     int temp = num % 10;
		     rev = rev * 10 + temp;
		     num = num / 10;
	  	    }
		if(rr ==rev)
		{
			System.out.println("Palidrome");
		}
		else
		{
			System.out.println("not palidrome");
		}
	}
//	Q16.Even/Odd Counter
//	Method countEvenOdd(int[] arr).
	public  void countEvenOdd(int [] arr) {
        int even = 0, odd = 0;

        for (int n : arr) {
            if (n % 2 == 0)
                even++;
            else
                odd++;
        }

        System.out.println("Even = " + even);
        System.out.println("Odd = " + odd);
    }
	 // 20. Grade Calculator
    public  char getGrade(int marks) {
        if (marks >= 90)
            return 'A';
        else if (marks >= 75)
            return 'B';
        else if (marks >= 60)
            return 'C';
        else
            return 'D';
    }

	public static void main (String [] arg )
	{
		Kiran gg=new Kiran ();
		System.out.println("-----------------------------------");
		System.out.println("recharge method");
		gg.rec(299.00);
		System.out.println("-----------------------------------");
		System.out.println("login method");
		System.out.println(gg.login("Sahil","1234"));
		System.out.println("-----------------------------------");
		System.out.println("discount method");
		System.out.println(gg.dis(1000));
		System.out.println("-----------------------------------");
		System.out.println("sal empo");
		System.out.println(gg.sal(25000));
		System.out.println("-----------------------------------");
		System.out.println("interest method");
		gg.inte(120, 20000, 30);
		System.out.println("-----------------------------------");
		System.out.println("food ordering ");
		gg.food("sari", 10);
		System.out.println("-----------------------------------");
		System.out.println("Electicity Bill :");
		System.out.println(gg.Bill(45));
		System.out.println("-----------------------------------");
		System.out.println("Voting System :");
		gg.vote(45);
		System.out.println("-----------------------------------");
		System.out.println("Rading System");
		gg.calF(20.5);
		System.out.println("-----------------------------------");
		System.out.println("Strength checker password:");
		System.out.println(gg.check("sahil67"));
		System.out.println("-----------------------------------");
		System.out.println("Library System");
		gg.issue("frinds", true);
		System.out.println("-----------------------------------");
		System.out.println("Shopping Cart Total");
		gg.caltotal(200, 200, 230);
		System.out.println("-----------------------------------");
		System.out.println("Find Maximum Number");
		gg.max(100, 30, 40);
		System.out.println("-----------------------------------");
		System.out.println("Check Prime Number ");
		System.out.println(gg.prime(7));
		System.out.println("-----------------------------------");
		System.out.println("Check Palidrome Number ");
		gg.pali(12321);
		System.out.println("-----------------------------------");
		
		System.out.println("Check Even odd number  ");
		//gg.countEvenOdd(1,2,3,4);
		System.out.println("-----------------------------------");
		
		System.out.println("Grade calcualtor  ");
		System.out.println(gg.getGrade(90));
		System.out.println("-----------------------------------");
	}

}
