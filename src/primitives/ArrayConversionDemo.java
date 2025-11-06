
package primitives;
import java.util.Arrays;
public class ArrayConversionDemo 

/*intToSting [i] = String.valueOf(intArr);
	//	intToSting [ i] = Integer.parseInt(inArr); its not working 
	 * 
 * stringinToDouble[i]= Double.parseDouble(strAr[i]);
 * 
 * //doubleToString[i]= Double.parseDouble(doubleArr);//not working
			doubleToString[i] = String.valueOf(doubleToString);
 * 
 * stringToInt[i]= Integer.parseInt(strAr[i]);
 */

{
	public static void main(String[] args) {
		int [] intArr = {10,20,30};
		String []strAr = {"100", "200","300"};
		double []doubleArr = {1.1,2.2,3.3};
		
		int[]doubleToInt = new int[doubleArr.length];
		for(int i = 0; i<doubleArr.length;i++)
		{
			doubleToInt[i]=(int) doubleArr[i];
		}
		System.out.println("Double into int"+ Arrays.toString(doubleToInt));
		
		
		//double to String 
		String []doubleToString = new String[doubleArr.length];
		for(int i = 0;i<doubleArr.length;i++)
		{
			//doubleToString[i]= Double.parseDouble(doubleArr);
			doubleToString[i] = String.valueOf(doubleToString);
		}
		
		System.out.println("Double to String" + Arrays.toString(doubleToString));
		
		//String to int
		int []stringToInt = new int[strAr.length];
		{for(int i = 0; i < strAr.length;i++)
		{
		stringToInt[i]= Integer.parseInt(strAr[i]);
		}
		System.out.println(Arrays.toString(stringToInt));
		}
		
		//String into double
		double []stringinToDouble = new double[strAr.length];
		for(int i  = 0 ; i<strAr.length; i++)
		{
			stringinToDouble[i]= Double.parseDouble(strAr[i]);
		}
		System.out.println(Arrays.toString(stringinToDouble));
		
		
		//int to double
		double []intToDouble = new double[intArr.length];
				for(int i = 0; i< intArr.length;i++)
				{
					intToDouble[i] = intArr[i];
				}
				System.out.println("int [] to double" + Arrays.toString(intToDouble));
			
				//int [] to String
	String []intToSting = new String[intArr.length];
	for(int i = 0; i<intArr.length; i++)
	{
		intToSting [i] = String.valueOf(intArr);
	//	intToSting [ i] = Integer.parseInt(inArr); its not working 
	}
	System.out.println("intoSting String.valueOf(intArr)\n" + Arrays.toString(intToSting));
	
	}
}
