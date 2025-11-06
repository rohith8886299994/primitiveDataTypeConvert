package primitives;

public class Basicc 
{
	/*from int a = 10  to Sting k =Integer.toString(a); // forms integer to string
	 * form String s =" 123" to int k = Integer.parseInt(s) // form Sting to integer
	 * but from String to cahr==> char var23 = s.charAt(0);
	 * 
	 */
	
	public static void main(String[] args) {
	int a =10; //String var3 = Integer.toString(a);
	char b = 'a';
	double c = 22.8;
	String s = "123";   //int var22 = Integer.parseInt(s); //
	float d  = 44.4f;
	byte e = 9;
	long f = 665L;
	short g = 33;
	
	//Int conversiton
	char var1 = (char)a;
	System.out.println(var1);
	double var2 = (double)a;
	System.out.println(var2);
	String var3 = Integer.toString(a); //Sting s = "343" ,  Sting variable = Integer.tosting(s);
	System.out.println(var3);
	String varrrr = String.valueOf(a);
	System.out.println(varrrr);
	float var4 = (float)a;
	System.out.println(var4);
	byte var5 = (byte)a;
	System.out.println(var5);
	long var6 = (long)a;
	System.out.println(var6);
	short var7 = (short)a;
	System.out.println(var7); 
	
	//CAhr
		int var8 = (int)b;
		System.out.println(var8);
		double var9 = (double)b;
		System.out.println(var9);
		String var10 = Character.toString(b); // Character.toString(b)
		System.out.println(var10);
		float var11 = (float)b;
		System.out.println(var11);
		byte var12 = (byte)b;
		System.out.println(var12);
		long var13 = (long)b;
		System.out.println(var13);
		short var14 = (short)b;
		System.out.println(var14);
		
		//Double
		int var15 = (int)c;
		System.out.println(var15);
		char var16 = (char)c;
		System.out.println(var16);
		String var17 = Double.toString(c);
		System.out.println(var17);
		float var18 = (float)c;
		System.out.println(var18);
		byte var19 = (byte)c;
		System.out.println(var19);
		long var20 = (long)c;
		System.out.println(var20);
		short var21 = (short)c;
		System.out.println(var21);
		
		//String 
		
		int var22 = Integer.parseInt(s);
		System.out.println(var22);
		char var23 = s.charAt(0);
		System.out.println(var23);
		double var24 = Double.parseDouble(s);
		System.out.println(var24);
		float var25 = Float.parseFloat(s);
		System.out.println(var25);
		byte var26 = Byte.parseByte(s);
		System.out.println(var26);
		long var27 = Long.parseLong(s);
		System.out.println(var27);
		short var28 = Short.parseShort(s);
		System.out.println(var28);

		//Float
		int var29 = (int)d;
		System.out.println(var29);
		char var30 = (char)d;
		System.out.println(var30);
		double var35 = (double)d;
		System.out.println(var35);
		String var31 = Float.toString(d);
		System.out.println(var31);
		byte var32 = (byte)d;
		System.out.println(var32);
		long var33 = (long)d;
		System.out.println(var33);
		short var34 = (short)d;
		System.out.println(var34);
		
		//Byte
		int var36 = (int)e;
		System.out.println(var36);
		char var37 = (char)e;
		System.out.println(var37);
		double var38 = (double)e;
		System.out.println(var38);
		float var42 = (float)e;
		System.out.println(var42);
		String var39 = Byte.toString(e);
		System.out.println(var39);
		long var40 = (long)e;
		System.out.println(var40);
		short var41 = (short)e;
		System.out.println(var41);
		
		// long 
		
		int var51 =(int)f;
		System.out.println(var51);
		char var52 = (char)f;
		System.out.println(var52);
		double var53 = (double)f;
		System.out.println(var53);
		float var54 = (float)f;
		System.out.println(var54);
		String var55 = Long.toString(f);
		System.out.println(var55);
		long var56 = (long)f;
		System.out.println(var56);
		byte var57 = (byte)f;
		System.out.println(var57);
		short var58 = (short)f;
		System.out.println(var58);
		
		//short
		
		int var60 =(int)g;
		System.out.println(var60);
		char var61 = (char)g;
		System.out.println(var61);
		double var62 = (double)g;
		System.out.println(var62);
		float var63 = (float)f;
		System.out.println(var63);
		String var64 = Short.toString(g);
		System.out.println(var64);
		long var65 = (long)g;
		System.out.println(var65);
		byte var66 = (byte)g;
		System.out.println(var66);
		short var67 = (short)g;
		System.out.println(var67);
		long var68 = (long)g;
		System.out.println(var68);
		
	}

}
