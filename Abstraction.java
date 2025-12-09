abstract class Calculator{
	abstract public int add(int a,int b);
}
public class Abstraction extends Calculator{
	public static void main(String[] args){
		Abstraction a=new Abstraction();
		int res=a.add(10,20);
		System.out.println("Result:"+res);
	}
	@Override
	public int add(int a,int b){
		return a+b;
	}
}
