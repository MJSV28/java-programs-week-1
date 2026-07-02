package test1;

public class Employee {

	@Override
	protected void finalize() {
		System.out.println("objected destroyed");
	}
	
	
	public static void main(String[] args) {
		
		Employee e = new Employee();
         System.out.println(e);
		Employee e1 = new Employee();
	   
	    System.gc();
		
		
		
		
		
	}

}
