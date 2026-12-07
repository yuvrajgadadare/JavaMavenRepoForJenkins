package mypackage;

public class Program {
	public void Addition() {

		int a,b,c;
		a=90;
		b=78;
		c=a+b;
		System.out.println("Addition="+c);
	}
	public void Substraction(){
		int x=67,y=14,z;
		z=x-y;
		system.out.println("Substraction="+z);
	}
	public static void main(String[] args) {

		Program p =new Program();
		p.Addition();

	}

}
