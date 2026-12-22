package model;

public class WatchlistItem {
    private int id;
    private String title;
    private String genre;
    private String status;

    public WatchlistItem() {}

    public WatchlistItem(int id, String title, String genre, String status) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
