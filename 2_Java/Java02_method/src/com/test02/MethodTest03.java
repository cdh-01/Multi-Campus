package com.test02;

import com.test01.MethodTest01;

public class MethodTest03 extends MethodTest01 {
	public static void main(String[] args) {
		MethodTest01 mt01 = new MethodTest01();
		mt01.publicMethod();
		//mt01.protectedMethod();	//상속X 같은 패키지
		//mt01.defaultMethod();	//같은 패키지
		
		MethodTest01.staticMethod();
	}
}
