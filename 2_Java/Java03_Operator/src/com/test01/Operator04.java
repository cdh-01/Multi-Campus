package com.test01;
import java.util.Scanner;

public class Operator04 {
	public static void main(String[] args) {
		//Operator04 op04 = new Operator04();
		//op04.test01();
		
		//준비+실행 
		//new Operator04().test01();
		new Operator04().test02();
		
	}
	
	public void test01() {
		//삼항연산자
		//항목이 3개 -> (조건식) ? 참 : 거짓;
		Scanner sc = new Scanner(System.in);
		System.out.print("값을 입력하세요 : ");
		int num = sc.nextInt();
		
		
		//String res = (num>0)? "양수다." : "양수가 아니다.";
		
		//삼항연산자 중첩
		String res = (num>0)? "양수다." : (num==0)? "0이다.":"음수다.";
		System.out.println(res);
	}
	
	public void test02() {
		//복합대입연산자
		int res, num=12;
		
		//num의 값을 3증가
		num = num + 3;
		System.out.println("num: " + num);
		
		num += 3;
		System.out.println("num: " + num);
		
		num -= 5;
		System.out.println("num: " + num);
		
		num *= 2;
		System.out.println("num: " + num);
		
		num /= 2;
		System.out.println("num: " + num);
		
	}
}
