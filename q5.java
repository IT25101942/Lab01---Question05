public class q5{
    public static void main(String[]args){
	
	int result1=squre(add(multiply(3,4),multiply(5,7)));
	System.out.println("result one is :"+result1);
	
	int result2=add(squre(add(4,7)),squre(add(8,3)));
	System.out.println("results two is "+result2);
	
	}
	public static int add(int num1,int num2){
	int results=num1+num2;
	return results;
	
	}
	
	public static int multiply(int num1,int num2){
	int results=num1*num2;
	return results;
}
public static int squre(int num1){
	int results=num1*num1;
	return results;
	}
	}
	