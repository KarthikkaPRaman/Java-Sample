class Birth
{
String concept="Human Life Stages";
void one()
	{
	System.out.println("Starts schooling by age3 ");
	}
}

class College extends Birth
{
void two() 
	{
	System.out.println("Starts college after school");
	}
}

class Job extends College
{
void three()
	{
	System.out.println("Starts to work after college");
	}
}

class Marriage extends Job
{
void four()
	{
	System.out.println("Marriage,children and work till death ");
	}
}

class Life
{
	public static void main(String[] args) 
	{
		Marriage s1=new Marriage();
		System.out.println(s1.concept);
		s1.one();
		s1.two();
		s1.three();
		s1.four();
	}
}
