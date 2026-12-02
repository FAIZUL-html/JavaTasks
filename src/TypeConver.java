
public class TypeConver {

	public static void main(String[] args) {
		Integer x = 22;
		Boolean b1 =true;
		Double d1 = 34.56;
		Character c = 'a';
		Float f =9.99f;
		Long L =12345678l;
		Byte B = 123;
		Short S = 12;
		int num1 = x.intValue();
		int num2 = d1.intValue();
		int num3 = (int)c.charValue();
		int num4= (int)f.intValue();
		int num5 = (int)L.intValue();
		int num6 = B.intValue();
		int num7 = S.intValue();
		System.out.println("Interger : " + num1);
		System.out.println("Boolean : " + num3);
		System.out.println("Double : " + num3);
		System.out.println("char : " + num4);
		System.out.println("float : " + num5);
		System.out.println("Byte: " + num6);
		System.out.println("Short : " + num7);
		// TODO Auto-generated method stub

	}

}
