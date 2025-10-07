
public class Student  extends Person{


	int id ;
	String name ;



	Student() {


		this(101, "Default");
		System.out.println("Default constructor called");
	}


	Student(int id , String name)
	{
		super();
		this.id = id;
		this.name = name;

		System.out.println("Parameterizd constructior");
	}



	void Display()
	{
		System.out.println(id + " "+ name);
	}


}
