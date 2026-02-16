package assingmet;

public class Exception_throw {
	public void name() throws Exception {
		int a=10;
		if (a<20) {
			throw new Exception("true");
		}
		else 
		{
			System.out.println("false");
		}
	}
	

	public static void main(String[] args) throws Exception {
		Exception_throw e=new Exception_throw();
		e.name();
	}

}
