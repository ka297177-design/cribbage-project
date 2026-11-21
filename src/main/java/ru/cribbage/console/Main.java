package ru.cribbage.console;

import ru.cribbage.engine.CribbageGame;
import ru.cribbage.event.GameEvent;
import ru.cribbage.strategy.GreedyBot;

/**
 * Точка входа: запускает воспроизводимую партию двух автоматических игроков.
 */
public final class Main {
    private Main() {}
    /**
 * Запускает полную партию двух ботов; необязательный аргумент командной строки задаёт seed.
 * @param args аргументы командной строки
 */
    public static void main(String[] args) {
        long seed = args.length > 0 ? Long.parseLong(args[0]) : 20261121L;
        CribbageGame game = new CribbageGame("Игрок 1", "Игрок 2", new GreedyBot(), new GreedyBot(), seed);
        System.out.println("КРИББЕДЖ — seed: " + seed);
        while (game.phase() != ru.cribbage.model.GamePhase.FINISHED) {
            for (GameEvent event : game.playRound()) {
                String prefix = event.player().isBlank() ? "" : "[" + event.player() + "] ";
                System.out.println(prefix + event.message());
            }
            System.out.printf("Счёт: %s — %d : %s — %d%n", game.player(0).name(), game.player(0).score(), game.player(1).name(), game.player(1).score());
        }
        System.out.println("Игра завершена за " + game.roundsPlayed() + " раздач.");
    }
}
