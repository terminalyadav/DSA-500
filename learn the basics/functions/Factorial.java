import java.util.*;

public class Factorial {
	public static void main(String[] args) {
		int n=110; int fac=1;
		for(int i=n;i>1;i--){
			fac=fac*i;
		}
		System.out.println(fac);
	}
}