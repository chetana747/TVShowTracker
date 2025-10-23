import java.io.*;
import java.util.*;

public class TVShowManager {
    private List<TVShow> shows = new ArrayList<>();
    private final String FILE_NAME = "tvshows.txt";

    public TVShowManager() {
        loadShows();
    }

    public List<TVShow> getShows() {
        return shows;
    }

    public void addShow(TVShow show) {
        shows.add(show);
        saveShows();
    }

    public void saveShows() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (TVShow show : shows) {
                writer.println(show.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving shows: " + e.getMessage());
        }
    }

    public void loadShows() {
        shows.clear();
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                shows.add(TVShow.fromFileString(line));
            }
        } catch (IOException e) {
            System.out.println("Error loading shows: " + e.getMessage());
        }
    }
}
