package Session17.Kha1;

public class Movie {
    private int id;
    private String title;
    private String director;
    private int year;

    public Movie(int id, String title, String director, int year) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.year = year;
    }

    public String toString() {
        return id + " | " + title + " | " + director + " | " + year;
    }
}
