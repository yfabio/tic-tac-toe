package com.geek.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.geek.model.Player;
import com.geek.ui.Board;
import com.geek.ui.Simbol;

public class Console {

	public static String readInput() {
		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			return br.readLine();
		} catch (IOException e) {
			throw new RuntimeException();
		}
	}

	public static List<Player> showMenuPlayers() {
		System.out.println("=====================================");
		System.out.println("=    Welcome to Java Tic-Tac-Toe    =");
		System.out.println("=====================================");
		System.out.println("Please enter player's name 1");
		Player playerOne = new Player();
		playerOne.setName(readInput().trim());
		System.out.println("Please choose a simbol X or O)");

		String value = readInput().toUpperCase().substring(0, 1);

		if (Simbol.isValidSimbol(value)) {
			throw new RuntimeException("Please chose X or O");
		}

		Simbol playerOneSimbol = Simbol.valueOf(value);
		playerOne.setSimbol(playerOneSimbol);

		System.out.println("Please enter player's name 2");
		Player playerTwo = new Player();
		playerTwo.setName(readInput().trim());

		Simbol playerTwoSimbol = Arrays.stream(Simbol.values()).filter(p -> !p.equals(playerOneSimbol)).toList()
				.getFirst();
		playerTwo.setSimbol(playerTwoSimbol);

		return List.of(playerOne, playerTwo);

	}

	public static Integer[] showMenuPlay(Board board) {

		char[][] matrix = board.getMatrix();

		int op = 1;

		Map<Integer, String> map = new LinkedHashMap<>();

		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix.length; j++) {
				if (matrix[i][j] == ' ') {
					map.put(op++, String.format("row:col >> %d,%d", i, j));
				}
			}
		}

		System.out.println("Please choose a number to move");

		map.entrySet().forEach(entry -> {
			System.out.println(String.format("number:%d, move to %s", entry.getKey(), entry.getValue()));
		});

		int number = 0;
		try {
			number = Integer.parseInt(readInput());
		} catch (NumberFormatException e) {
			throw new RuntimeException("Please choose a number between 1 and %d ".formatted(map.keySet().size()));
		}

		if (!map.keySet().contains(number)) {
			throw new RuntimeException("Please choose a number between 1 and %d ".formatted(map.keySet().size()));
		}

		String value = map.remove(number);

		System.out.printf("moved to %s %n", value);

		return Arrays.stream(value.split(">>")[1].trim().split(",")).map(Integer::parseInt).toList()
				.toArray(new Integer[] {});

	}

	public static void playerTurn(Player player) {
		System.out.printf("%s's turn %s%n", player.getName(), player.getSimbol().getSimbol());
	}

}
