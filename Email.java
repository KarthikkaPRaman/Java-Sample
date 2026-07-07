class Email 
{
	public static void main(String[] args) 
	{
		System.out.println("checking messages ");
		inbox();
		starredmessages();
		Sentmail.compose();
		Delete.trash();


	}
	
	static void inbox()
	{
		System.out.println("checking Inbox messages ");
	}
	
	static void starredmessages()
	{
		System.out.println("checking starred messages ");
	}
	
}

class Sentmail
{
	static void compose()
	{
		System.out.println("compose and edit messages ");
	}
}

class Delete
{
	static void trash()
	{
		System.out.println("clear trash messages ");
	}
}


