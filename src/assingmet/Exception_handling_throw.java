package assingmet;

public class Exception_handling_throw {
	public void my() throws Exception{
		int a =10;
		if(a<5) {
			
		throw new Exception("true");
			
		}
		else {
			System.out.println("false");
		}
	
	}
	public static void main(String[] args) throws Exception {
		Exception_handling_throw e=new Exception_handling_throw();
		e.my();

	}

}
