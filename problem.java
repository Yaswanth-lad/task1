package java;

import java.util.*;

public class calculator {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("enter A value");
		int a = sc.nextInt();
		System.out.println("enter B value");
		int b = sc.nextInt();
		add(a, b);

	}

	static void add(int a, int b) {
		int sum = a + b;
		System.out.println("Addition value:" + sum);
		System.out.println("enter c value");
		int c = sc.nextInt();
		sub(sum,c);
	}

	static void sub(int c, int d) {
		int res = c - d;
		System.out.println("Subtraction value:" + diff);
		System.out.println("enter d value");
		int ans = sc.nextInt();
		mul(res,ans);
	}

	static void mul(int diff, int d) {
		int mul = diff * d;
		System.out.println("Multiplication value:" + mul);
		System.out.println("enter e value");
		int e = sc.nextInt();
div(mul,e);
	}

	static void div(int mul, int e) {
		int div = mul / e;
		System.out.println("Division value:" + div);

	}
	
  }

}
