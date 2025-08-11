package com.fwd.tictactoe;

import org.springframework.stereotype.Service;

@Service
public class GameService {

    public Game createGame(int boardSize) {
        return new Game(boardSize);
    }

    public Game makeMove(Game game, int row, int col) {
        if (game.getState() == GameState.IN_PROGRESS && game.getBoard()[row][col] == null) {
            game.getBoard()[row][col] = game.getCurrentPlayer();
            if (checkWin(game, row, col)) {
                game.setState(game.getCurrentPlayer() == Player.X ? GameState.X_WINS : GameState.O_WINS);
            } else if (isBoardFull(game)) {
                game.setState(GameState.DRAW);
            } else {
                game.setCurrentPlayer(game.getCurrentPlayer() == Player.X ? Player.O : Player.X);
            }
        }
        return game;
    }

    private boolean checkWin(Game game, int row, int col) {
        Player player = game.getCurrentPlayer();
        int boardSize = game.getBoardSize();
        Player[][] board = game.getBoard();

        // Check row
        boolean rowWin = true;
        for (int c = 0; c < boardSize; c++) {
            if (board[row][c] != player) {
                rowWin = false;
                break;
            }
        }
        if (rowWin) return true;

        // Check column
        boolean colWin = true;
        for (int r = 0; r < boardSize; r++) {
            if (board[r][col] != player) {
                colWin = false;
                break;
            }
        }
        if (colWin) return true;

        // Check main diagonal
        if (row == col) {
            boolean diagWin = true;
            for (int i = 0; i < boardSize; i++) {
                if (board[i][i] != player) {
                    diagWin = false;
                    break;
                }
            }
            if (diagWin) return true;
        }

        // Check anti-diagonal
        if (row + col == boardSize - 1) {
            boolean antiDiagWin = true;
            for (int i = 0; i < boardSize; i++) {
                if (board[i][boardSize - 1 - i] != player) {
                    antiDiagWin = false;
                    break;
                }
            }
            if (antiDiagWin) return true;
        }

        return false;
    }

    private boolean isBoardFull(Game game) {
        for (int r = 0; r < game.getBoardSize(); r++) {
            for (int c = 0; c < game.getBoardSize(); c++) {
                if (game.getBoard()[r][c] == null) {
                    return false;
                }
            }
        }
        return true;
    }
}
