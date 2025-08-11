package sample;

public class Owner extends Shop {
	public void current() {
		System.out.println("current acc");
	}
	public void Salary() {
		System.out.println("Salary acc");
	}
	public static void main(String[] args) {
		Owner obj=new Owner();
		obj.current();
		obj.savings();
		obj.Salary();
		
	}

}
