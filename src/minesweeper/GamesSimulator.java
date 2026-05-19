package minesweeper;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class GamesSimulator {

    public static Player createBot(Board board) {
        return new Player(board);
    }

    public static void main(String[] args) {
        final int total_matches = 1000;
        final int board_size = 8;
        final int num_mines = 3;
        final String csv_file = "matches.csv";
        final String bot_type = "RandomBot";

        try (PrintWriter writer = new PrintWriter(new FileWriter(csv_file))) {

            writer.println("MatchId,BotType,Result,TimeMs,TotalClicks");

            for (int matchId = 1; matchId <= total_matches; matchId++) {

                Board board = new Board(board_size, num_mines);
                Player bot = createBot(board);

                long startTime = System.nanoTime();

                GameOutcome outcome = GameOutcome.IN_PROGRESS;
                while (outcome == GameOutcome.IN_PROGRESS) {
                    outcome = bot.playTurn();
                }

                long endTime = System.nanoTime();
                long timeMs = (endTime - startTime) / 1_000;

                int totalClicks = bot.getMoveHistory().getSize();

                String result = (outcome == GameOutcome.VICTORY) ? "VICTORY" : "DEFEAT";

                writer.println(matchId + "," + bot_type + "," + result + "," + timeMs + "," + totalClicks);

                if (matchId % 100 == 0) {
                    System.out.println("Simulated " + matchId + " matches...");
                }
            }

            System.out.println("\nSimulation complete! Results saved to: " + csv_file);

        } catch (IOException e) {
            System.err.println("Error writing CSV file: " + e.getMessage());
        }
    }
}
