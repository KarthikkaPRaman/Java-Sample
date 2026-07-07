class One
{
String concept="Process for amount transfer in bank";
 One()
	{
	System.out.println("Go to bank and deposit amount");
	}
}

class Two extends One
{
 Two(String s,boolean b,int a) 
	{
	System.out.println("fill challan");
	}
}

class Three extends Two
{
 Three()
	{
	super("transfer",true,5000);
	System.out.println("handover challan to cashier");
	}
}

class Four extends Three
{
 Four()
	{
	System.out.println("cashier completes amount transfer process");
	}
}

class Bank
{
	public static void main(String[] args) 
	{
		
	Four s1=new Four();
	System.out.println(s1.concept);
		
	}
}
