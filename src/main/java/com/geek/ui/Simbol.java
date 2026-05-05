package com.geek.ui;

public enum Simbol {
	X('X'),O('O');
	
	private char simbol;
	
	private Simbol(char simbol) {
		this.simbol = simbol;
	}
	
	public char getSimbol() {
		return simbol;
	}
	
	public static boolean isValidSimbol(String value) {
		char ch = value.charAt(0);
		if(ch == Simbol.X.getSimbol() || ch == Simbol.O.getSimbol()) {
			return false;
		}		
		return true;
	}
	
}
