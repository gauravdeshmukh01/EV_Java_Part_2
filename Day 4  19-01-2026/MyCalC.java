import com.infosys.mypackage.Calc;
import java.util.Scanner;

public class MyCalC {

	public static void main(String[] args){

		Calc cal = new Calc();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no 1:");
		int a = sc.nextInt();
		System.out.println("Enter no 2:");
		int b = sc.nextInt();
		int sum = cal.add(a,b);
		System.out.println("Sum of given no is: " + sum);
	}
}