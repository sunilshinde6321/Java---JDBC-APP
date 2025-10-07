import javax.print.attribute.Size2DSyntax;

public class Ex2 {

	
	public void Exception()
	{
		 try
		    {
		        int a = 10;
		        int b = 0;
		        int c = a / b; // ❌ This will throw ArithmeticException
		        System.out.println(c);
		    }
		 
		catch (Exception e) 
		{
			System.out.println("Exception");
		}
	
	}

	public void Secmod() {
		System.out.println("Second class");
	}
}
