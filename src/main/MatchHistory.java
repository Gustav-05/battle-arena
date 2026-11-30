package main;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class MatchHistory {

    public void showMatchHistory() throws IOException {

        Path path = Path.of("results.txt");

        if (Files.exists(path)) {

            List<String> matchHistory = Files.readAllLines(path);

            for (String match : matchHistory) {
                System.out.println(match);
            }
        }else {
            System.out.println("Ingen matchhistorik hittades");
        }
    }
}
