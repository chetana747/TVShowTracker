import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static TVShowManager manager = new TVShowManager();

    public static void main(String[] args) {
        System.out.println("🎬 Welcome to TV Show Tracker!");

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. View All Shows");
            System.out.println("2. Add New Show");
            System.out.println("3. Mark Episode Watched");
            System.out.println("4. View Reminders");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    viewShows();
                    break;
                case "2":
                    addShow();
                    break;
                case "3":
                    markEpisode();
                    break;
                case "4":
                    viewReminders();
                    break;
                case "5":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void viewShows() {
        List<TVShow> shows = manager.getShows();
        if (shows.isEmpty()) {
            System.out.println("No shows added yet.");
        } else {
            for (int i = 0; i < shows.size(); i++) {
                System.out.println((i + 1) + ". " + shows.get(i));
            }
        }
    }

    private static void addShow() {
        System.out.print("Enter show name: ");
        String name = scanner.nextLine();

        System.out.print("Enter total episodes: ");
        int total = Integer.parseInt(scanner.nextLine());

        TVShow show = new TVShow(name, total, 0);
        manager.addShow(show);
        System.out.println("Show added!");
    }

    private static void markEpisode() {
        viewShows();
        System.out.print("Enter show number to mark episode watched: ");
        int index = Integer.parseInt(scanner.nextLine()) - 1;

        if (index >= 0 && index < manager.getShows().size()) {
            TVShow show = manager.getShows().get(index);
            if (!show.isComplete()) {
                show.watchEpisode();
                manager.saveShows();
                System.out.println("Episode marked as watched!");
            } else {
                System.out.println("All episodes already watched.");
            }
        } else {
            System.out.println("Invalid show number.");
        }
    }

    private static void viewReminders() {
        System.out.println("📺 Shows with unwatched episodes:");
        boolean found = false;
        for (TVShow show : manager.getShows()) {
            if (!show.isComplete()) {
                System.out.println("- " + show);
                found = true;
            }
        }
        if (!found) {
            System.out.println("You're all caught up!");
        }
    }
}
