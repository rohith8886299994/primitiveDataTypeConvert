package Double;

import java.util.Arrays;

public class DoubleToChar 
{
	public static void main(String[] args) {
		
		//double to cahr
		double vale = 55.44;
		char c = (char)vale;
		
		//double to string
		String var1 = String.valueOf(vale);
		
		//string to char []
char [] cararr = var1.toCharArray();
System.out.println(Arrays.toString(cararr));

//convert multiple doubles to char[]
double [] doubles = {12.3,3433.6};
StringBuilder sb = new StringBuilder();
for(double d : doubles)
{
	sb.append(String.valueOf(d));
}
char [ ] margedCharArray  = sb.toString().toCharArray();
System.out.println("Multiple Doubles to char[ ]\n" + Arrays.toString(margedCharArray) );
	}
	
	

}
