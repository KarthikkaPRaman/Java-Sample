class School extends Object
{
void holidays()
	{
	System.out.println("1 week holidays");
	}
}

class Phydept extends School
{
void problem()
	{
	System.out.println("solve 1stunit problems in holidays");
	}
}

class Chedept extends School
{
void experiments()
	{
	System.out.println("complete 1stunit exp in holidays");
	}
}

class Mathsdept extends School
{
void algebra()
	{
	System.out.println("complete algebra sums in holidays");
	}
}

class Circular
{
	public static void main(String[] args) 
	{
		Phydept p1=new Phydept();
		p1.problem();
		p1.holidays();

		Chedept c1= new Chedept();
		c1.experiments();
		c1.holidays();

		Mathsdept m1=new Mathsdept();
		m1.algebra();
		m1.holidays();

	}
}
