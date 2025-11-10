package test_prj02;

public class Ex02_07AssignmentIncDecOperator {

	public static void main(String[] args) {

		int a=3, b=3, c=3;
		//대입 연산자 예시
		a += 3;
		b *= 3;
		c %= 2;
		System.out.println("a=" + a + ", b=" + b + ", c=" + c);

		int d = 3;
		//증감연산자 예시
		a = d++; 
		System.out.println("a=" + a + ", d=" + d);
		a = ++d; 
		System.out.println("a=" + a + ", d=" + d);
		a = d--;
		System.out.println("a=" + a + ", d=" + d);
		a = --d;
		System.out.println("a=" + a + ", d=" + d);
	}

}
