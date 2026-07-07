class Galaxy
{

	static int s10=50000;
	static int s20=60000;

static void price()
	{
		System.out.println("Price of galaxy mobiles ");
	}


public static void main(String[] args) 
	{
		price();
System.out.println(s10);
System.out.println(s20);
G1.buy1();
System.out.println(G1.s20);
G2.buy2();
System.out.println(G2.s10);
}
}

	
class G1
{
	static int s20=60000;
	static void buy1()
	{
		System.out.println(" To buy S20 ");
	}
}

class G2
{
	static int s10=50000;
	static void buy2()
{
		
		System.out.println("To buy S10 ");
	}
}


