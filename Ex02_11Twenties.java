package test_prj02;

import java.util.Scanner;

public class Ex02_11Twenties {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("나이를 입력하세요:");
		int age = scanner.nextInt();;
		if((age>=20) && (age<30)) {
			System.out.print("20대입니다.");
			System.out.println("20대 라서 행복합니다.");
		}
		else 
			System.out.println("20대가 아닙니다.");

		scanner.close();
	}

}
