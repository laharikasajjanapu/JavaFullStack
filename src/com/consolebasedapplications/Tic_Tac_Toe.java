package com.consolebasedapplications;

import java.util.Scanner;

public class Tic_Tac_Toe {

	static Scanner sc = new Scanner(System.in);

	static char[][] board = { { ' ', ' ', ' ' }, { ' ', ' ', ' ' }, { ' ', ' ', ' ' } };
	static char currentPlayer = 'X';

	static void board() {

		System.out.println("-------");

		for (char c[] : board) {
			System.out.print("|");
			for (char c1 : c) {
				System.out.print(c1 + "|");
			}
			System.out.println();
			System.out.println("------------------------");
		}
	}

	static boolean isDraw() {
		for (char c[] : board) {
			for (char c1 : c) {
				if (c1 == ' ') {
					return false;
				}
			}
		}
		return true;

	}

	static boolean isMatched() {

		// Check Rows
		for (int i = 0; i < 3; i++) {

			if (board[i][0] == currentPlayer && board[i][1] == currentPlayer && board[i][2] == currentPlayer) {

				return true;
			}
		}

		// Check Columns
		for (int i = 0; i < 3; i++) {

			if (board[0][i] == currentPlayer && board[1][i] == currentPlayer && board[2][i] == currentPlayer) {

				return true;
			}
		}

		// Check Diagonal
		if (board[0][0] == currentPlayer && board[0][0] == currentPlayer && board[1][1] == currentPlayer) {

			return true;
		}

		if (board[0][2] == currentPlayer && board[1][1] == currentPlayer && board[2][0] == currentPlayer) {

			return true;
		}

		return false;
	}

	public static void main(String[] args) {

		System.out.println("---------Welcome to Tic Tac Toe Game---------");
		System.out.println("---------------------------------------------");
		Scanner sc = new Scanner(System.in);

		while (true) {
			board();
			System.out.println("Player " + currentPlayer + "'s Turn");
			
			
//			validate position
			System.out.println("Enter row position(0-2)");
			int row = sc.nextInt();

			System.out.println("Enter column position(0-2)");
			int col = sc.nextInt();

			if (row > 2 || row < 0 || col > 2 || col < 0 || board[row][col] != ' ') {
				System.out.println("Invalid Move");
				continue;
			}
			
			board[row][col] = currentPlayer;
			
			
			if (isMatched()) {
				board();
				System.out.println(currentPlayer + "winner");
				break;
			}

			if (isDraw()) {
				board();
				System.out.println("Match is Draw");
				break;
			}
			
			
			currentPlayer = currentPlayer == 'X' ? 'O' : 'X';

		}

		sc.close();
	}
}