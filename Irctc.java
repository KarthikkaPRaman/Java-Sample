class Irctc 
{
	public static void search(String from,String to,String date,String general,char allclasses,
		boolean divyaangconcession,boolean flexiblewithdate,boolean trainwithavailableberth,
		boolean railwaypassconcession)
	{
		System.out.println("Search using the following details");
		System.out.println(from);
		System.out.println(to);
		System.out.println(date);
		System.out.println(general);
		System.out.println(allclasses);
		System.out.println(divyaangconcession);
		System.out.println(flexiblewithdate);
		System.out.println(trainwithavailableberth);
		System.out.println(railwaypassconcession);
	}
	public static void main(String[] args) 
	{
		search("coimbatore","kerala","27dec2021","ladies",'C',true,true,false,false);
	}
}
