package primitives;

import java.util.Arrays;

public class ThreeintArrayToCharAray 
{
	public static void main(String[] args) {
		int [ ]arr = {1,2,3,4,5,6,7,8,9};
		char [ ]ca= new char[arr.length];
		for(int i = 0; i<arr.length;i++)
		{
			ca[i]=(char)arr[i];
		}
		System.out.println("IntArry to CharArray"+ Arrays.toString(ca));
	}

}
