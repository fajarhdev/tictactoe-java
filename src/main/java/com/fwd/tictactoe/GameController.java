package com.fwd.tictactoe;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/new-game")
    public String newGame(@RequestParam(defaultValue = "3") int boardSize, HttpSession session) {
        session.setAttribute("game", gameService.createGame(boardSize));
        return "redirect:/game";
    }

    @GetMapping("/game")
    public String game(Model model, HttpSession session) {
        Game game = (Game) session.getAttribute("game");
        if (game == null) {
            return "redirect:/";
        }
        model.addAttribute("game", game);
        return "game";
    }

    @PostMapping("/move")
    public String move(@RequestParam int row, @RequestParam int col, HttpSession session) {
        Game game = (Game) session.getAttribute("game");
        if (game != null) {
            gameService.makeMove(game, row, col);
        }
        return "redirect:/game";
    }
}
