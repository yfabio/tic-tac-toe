package com.geek.validation;

import java.util.ArrayList;
import java.util.List;

import com.geek.ui.Board;
import com.geek.ui.Simbol;

public class Validator {

	public static boolean validateBoard(Board board) {

		char[][] matrix = board.getMatrix();
	
		if(validate(matrix,  Simbol.X)) {
			return true;
		}
		
		if(validate(matrix, Simbol.O)) {
			return true;
		}
		
		return false;
	}

	private static boolean validate(char[][] matrix, Simbol simbol) {
		
		List<Character> simbols = new ArrayList<>();
		
		for (int row = 0; row < matrix.length; row++) {
			for (int col = 0; col < matrix.length; col++) {
				simbols.add(matrix[row][col]);
			}
			if(simbols.stream().allMatch(p -> p.equals(simbol.getSimbol()))) {			
				return true;
			}
			simbols.clear();
		}

		for (int col = 0; col < matrix.length; col++) {
			for (int row = 0; row < matrix.length; row++) {
				simbols.add(matrix[row][col]);
			}
			if(simbols.stream().allMatch(p -> p.equals(simbol.getSimbol()))) {			
				return true;
			}
			simbols.clear();
		}
		
		if(matrix[0][0] == simbol.getSimbol() && 
				matrix[1][1] == simbol.getSimbol()&& 
				matrix[2][2] == simbol.getSimbol()) {
			return true;
		}else if(matrix[0][2] == simbol.getSimbol() && 
				matrix[1][1] == simbol.getSimbol()&& 
				matrix[2][0] == simbol.getSimbol()) {
			return true;
		}
		
		return false;
	}

	public static boolean isBoardFull(Board board) {
		char[][] matrix = board.getMatrix();
		List<Character> list = new ArrayList<>();
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {
				list.add(matrix[i][j]);
			}
		}
		return list.stream().allMatch(p -> p.equals(Simbol.O.getSimbol()) || p.equals(Simbol.X.getSimbol()));
	}

}
