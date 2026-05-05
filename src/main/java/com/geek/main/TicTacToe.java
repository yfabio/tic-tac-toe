package com.geek.main;

import java.util.List;
import java.util.Random;

import com.geek.io.Console;
import com.geek.model.Player;
import com.geek.ui.Board;
import com.geek.validation.Validator;

public class TicTacToe {

	public static void main(String[] args) {

		List<Player> players = null;

		int turn = new Random().nextInt(0, 2);

		Board b = new Board();

		while (true) {
						
			try {
				
				if (players == null) {
					players = Console.showMenuPlayers();
				}

				Player player = players.get(turn);

				Console.playerTurn(player);

				Integer[] move = Console.showMenuPlay(b);

				b.move(move[0], move[1], player.getSimbol());

				if (Validator.validateBoard(b)) {
					System.out.printf("%s won! the game", player.getName());
					break;
				} else if (Validator.isBoardFull(b)) {
					System.out.printf("Game Draw!");
					break;
				}

				turn = (turn + 1) % players.size();
				
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}

		}

	}

}
