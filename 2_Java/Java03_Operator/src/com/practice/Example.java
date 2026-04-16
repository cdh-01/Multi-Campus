package com.practice;
import java.util.Scanner;

public class Example {
	public void sample1() {
		int ko;
		int en;
		int math;
		int sum;
		float avg;
		String pf;
		
		Scanner sc = new Scanner(System.in);
		System.out.print("국어 점수: ");
		ko = sc.nextInt();
		System.out.print("영어 점수: ");
		en = sc.nextInt();
		System.out.print("수학 점수: ");
		math = sc.nextInt();
		
		sum = ko + en + math;
		avg = sum/3;
		
		pf = (ko>=40 && en>=40 && math>=40 && avg>=60)? "합격" : "불합격";
		
		System.out.println("동혁님은 " + pf + "입니다.");
		
		
	}
	public void sample2() {
		String name;
		int grade;
		int classNum;
		int number;
		char sex;
	}
}
