package primitives;

import java.util.Arrays;

public class ONeStringToCharArray
{
	public static void main(String[] args) {
		String str = "Hello 1243";
		//char [ ]ar = Character.toChars(str); for one value
		char [ ]arr = str.toCharArray();
		System.out.println("String to Char[]\n"+ Arrays.toString(arr));
		System.out.println("+++++++++++\t+++++++++++\r+++++++++++\t++++++++");
		
		}

}
