package com.test01;

public class Variable04 {
	//main
	public static void main(String[] args) {
		//Variable01 클래스에 작성해둔 var02메소드 시행 
		
		//1. 준비
		Variable01 test1 = new Variable01();
		//2. 실행
		//test1.var02();
		
		Variable04 test2 = new Variable04();
		test2.test();
	}
	
	public void test() {
		//오버플로우 
		//byte bnum = 128;
		//에러, 범위를 벗어난 값을 저장하려면 에러 발생 
		
		byte bnum = 127;
		bnum++;
		//값이 순환 : 최대값127->최소값-128
		
		System.out.println("bnum: " + bnum);	//-128
		
		bnum = (byte)(bnum-1); //형 변환	
		System.out.println("bnum: " + bnum); 	//127
	}
}
