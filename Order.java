class CMcell extends Object
{
void lockdown()
	{
	System.out.println("lock down restrictions");
	}
}

class Healthdept extends CMcell
{
void mask()
	{
	System.out.println("mask is mandatory");
	}
}

class Tourismdept extends CMcell
{
void close()
	{
	System.out.println("close all touirsm sites");
	}
}

class Edudept extends CMcell
{
void shutdown()
	{
	System.out.println("shutdown all colleges/schools");
	}
}

class Order
{
	public static void main(String[] args) 
	{
		Healthdept p1=new Healthdept();
		p1.lockdown();
		p1.mask();

		Tourismdept c1= new Tourismdept();
		c1.lockdown();
		c1.close();
	
		Edudept m1=new Edudept();
		m1.lockdown();
		m1.shutdown();

	}
}
