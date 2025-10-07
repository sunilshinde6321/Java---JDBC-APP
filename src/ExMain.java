
public class ExMain extends Ex4 implements Ex5{


	@Override
	public void abstrt() {
		System.out.println("Abstrt class ");

	}


	@Override
	public void Interfaces() {
		System.out.println("Interaces");
	}



	@Override
	public void interfacsenormal() {
		System.out.println("In interfaces class normal methiod is not allwoed ");

	}



	public static void main(String[] args) {

		Ex1 ex = new Ex1();
		ex.First();


		Ex2 ex2 = new Ex2();
		ex2.Secmod();
		ex2.Exception();


		Ex3.Third();

		Ex4 ex4 = new ExMain();
		ex4.AbstrtNormal();


		ExMain exm = new ExMain();
		exm.abstrt();


		exm.Interfaces();
		exm.interfacsenormal();

		Student s = new Student(); // calls default constructor
		s.Display();


	}



}
