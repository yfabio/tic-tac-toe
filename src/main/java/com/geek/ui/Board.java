package com.geek.ui;

public class Board {
	
	private char[][] matrix = new char[3][3];
	
	public Board() {
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix.length; j++) {
				matrix[i][j] = ' ';
			}
		}
	}
		
	private void draw() {		
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix.length; j++) {				
				System.out.printf("%s%s",matrix[i][j], j < 2 ? "|" : "");
			}
			if(i <= 1) {
				System.out.println("\n-----");				
			}else {
				System.out.println();
			}
		}	
		System.out.println();
	}
	
	public void move(int row, int col, Simbol simbol) {		
		if(row >= 0 && row <= 2 && col >= 0 && col <= 2) {
			matrix[row][col] = simbol.getSimbol();
			draw();
		}else {
			throw new IllegalArgumentException("Invalid arg row or col ranges are from 0 to 2");			
		}		
	}
	
	public char[][] getMatrix() {
		return matrix;
	}
	
}
