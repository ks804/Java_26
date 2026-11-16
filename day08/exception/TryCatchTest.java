package exception;

public class TryCatchTest {

	public static void main(String[] args) {
		System.out.println("======== 프로그램 시작 ========");
		
		arithmeticException();
		indexException();
		nullPointerException();
		numberFormatException();
		System.out.println("======== 프로그램 종료 ========");
	}
	
	public static void arithmeticException() {
		
		int a =10, b = 0;
		
		try {
			int c = a/b;
		} catch (ArithmeticException e) {
//			e.printStackTrace();
			System.out.println(e.toString());
			System.out.println(e.getMessage());
		}
		
	}
	
	public static void indexException() {
		int[] array = { 0, 1, 2 };
		
		try {
			System.out.println(array[3]);
		} catch(IndexOutOfBoundsException e) {
			System.out.println(e.toString());
			System.out.println(e.getMessage());
			System.out.println("당신은 틀렸습니다.");
		}
	}
	
	public static void nullPointerException() {
		String str = null;
		
		try {
			System.out.println(str.charAt(1));
		} catch(NullPointerException e) {
			System.out.println(e.toString());
			System.out.println(e.getMessage());
			System.out.println("당신은 갱생이 불가합니다.");
		}
		
	}
	
	public static void numberFormatException() {
		String str = "123AA";
		int num;
		
		try {
			num = Integer.parseInt(str);
			System.out.println(num);
		} catch(NumberFormatException e) {
			System.out.println(e.toString());
			System.out.println(e.getMessage());
		}
	}
}
