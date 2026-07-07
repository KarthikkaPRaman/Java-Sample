class  Stage1
{
String concept="Baby's Milestones";
void one()
	{
	System.out.println("Starts to Roll over by 5 months");
	}
}

class Stage2 extends Stage1
{
void two() 
	{
	System.out.println("Starts to crawl by 7 months");
	}
}

class Stage3 extends Stage2
{
void three()
	{
	System.out.println("Starts to sit by 9 months");
	}
}

class Stage4 extends Stage3
{
void four()
	{
	System.out.println("Starts to walk and talk by 12 months");
	}
}

class Baby
{
	public static void main(String[] args) 
	{
		Stage4 s1=new Stage4();
		System.out.println(s1.concept);
		s1.one();
		s1.two();
		s1.three();
		s1.four();
	}
}
