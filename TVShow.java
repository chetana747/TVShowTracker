public class TVShow {
    private String name;
    private int totalEpisodes;
    private int episodesWatched;

    public TVShow(String name, int totalEpisodes, int episodesWatched) {
        this.name = name;
        this.totalEpisodes = totalEpisodes;
        this.episodesWatched = episodesWatched;
    }

    public String getName() { return name; }
    public int getTotalEpisodes() { return totalEpisodes; }
    public int getEpisodesWatched() { return episodesWatched; }

    public void watchEpisode() {
        if (episodesWatched < totalEpisodes) {
            episodesWatched++;
        }
    }

    public boolean isComplete() {
        return episodesWatched >= totalEpisodes;
    }

    public String toFileString() {
        return name + "," + totalEpisodes + "," + episodesWatched;
    }

    public static TVShow fromFileString(String line) {
        String[] parts = line.split(",");
        return new TVShow(parts[0], Integer.parseInt(parts[1]), Integer.parseInt(parts[2]));
    }

    @Override
    public String toString() {
        return name + " (" + episodesWatched + "/" + totalEpisodes + ")";
    }
}
