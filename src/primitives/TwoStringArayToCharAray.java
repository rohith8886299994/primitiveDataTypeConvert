package primitives;

import java.util.Arrays;

public class TwoStringArayToCharAray 
{
	public static void main(String[] args) {
		String [] ar = {"apple", "Banana", "CAr"};
		char []a = new char[ar.length];
		for(int i  = 0; i< a.length; i++)
		{
			a[i] = ar[i].charAt(i);
		}
	System.out.println("String[] to cahr[]"+ Arrays.toString(a));
		
	}
}
