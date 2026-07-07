class Prepare
{

	static boolean milk=false;
	static boolean hotwater=true;
	boolean espresso=true;
	boolean sugar=false;

static void start()
{
		System.out.println("Sweetless coffee");
	}
  void end()
{
		System.out.println("sweet coffee");
	}

}

class Perfect
{

	public static void main(String[] args) 
	
	{	
		System.out.println(Prepare.milk);
		System.out.println(Prepare.hotwater);
		Prepare.start();
		Prepare v1=new Prepare();
		v1.end();
		System.out.println(v1.espresso);
		System.out.println(v1.sugar);
		System.out.println("Simply Hotwater");

}
	}
