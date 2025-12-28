
public class Nice13 {

	public static void main(String[] args) {
		int a = 123;
		int a1 = 0123; // oct 8 --->0-7
		// 1*8^2+2*8^1+3*8^0 =64+16+3=83
		int a2 = 0X123; // hex literal 0-9 (A-F),(a-f)
		// 1*16^2+2*16^1+3*16^0=256+32+3=291
		int a3 = 0b1010; // 0B or 0b//binary literal
//1*2^3+0*2^2+1*2^1+0*2^0 =8+2=10;
		boolean boo =true;
//		boolean boo1 =True;
		
		System.out.println(a);
		System.out.println(a1);
		System.out.println(a2);
		System.out.println(a3);
		System.out.println(boo);
//		System.out.println(boo1);
		
	}

}
