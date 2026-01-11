package ex1;

public class TestLambda {

	public static void main(String[] args) {
		
		Operation addition=(x,y)->x+y;
		System.out.println("5+3="+addition.calculer(5, 3));
		
		Operation soustraction=(x,y)->x-y;
		System.out.println("8-3="+soustraction.calculer(8, 3));
		
		Operation multiplication=(x,y)->x*y;
		System.out.println("5*5="+multiplication.calculer(5, 5));
		
		Operation division=(x,y)->x/y;
		try {
		    System.out.println("10/2="+division.calculer(10, 2));
		    System.out.println("5/0="+division.calculer(5, 0));
		}catch(Exception e){
			System.out.println(e);
		}
	}
}
