class Photos
{

void search(String name)
	{
	System.out.println("Type your name");
	}
void search(String place1,String place2)
	{
	System.out.println("Type places to search");
	}
void search(long documentno)
	{
	System.out.println("type needed documents");
	}
}
class Program
{
	public static void main(String[] args) 
	{
		Photos s1=new Photos ();
		s1.search("karthi");
		s1.search("canada","india");
		s1.search(546378239l);
	}
}


