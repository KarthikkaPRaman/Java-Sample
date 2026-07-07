class Photos
{

void search1(String name)
	{
	System.out.println("Type your name");
	}
void search1(String placename)
	{
	System.out.println("Type places to search");
	}
void search1(long documentno)
	{
	System.out.println("type needed documents");
	}
}
class Search
{
	public static void main(String[] args) 
	{
		Photos s1=new Photos ();
		s1.search1("karthi");
		s1.search1("canada");
		s1.search1(546378239l);
	}
}


