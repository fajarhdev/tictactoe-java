package com.fwd.tictactoe;

import lombok.Data;

@Data
public class Game {
    private Player[][] board;
    private Player currentPlayer;
    private GameState state;
    private int boardSize;

    public Game(int boardSize) {
        this.boardSize = boardSize;
        this.board = new Player[boardSize][boardSize];
        this.currentPlayer = Player.X;
        this.state = GameState.IN_PROGRESS;
    }
}
