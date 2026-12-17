package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Concert {
    private final String artist;
    private final String venue;
    private final LocalDate date;
    private final LocalTime time;

    public Concert(String artist, String venue, LocalDate date, LocalTime time) {
        this.artist = artist;
        this.venue = venue;
        this.date = date;
        this.time = time;
    }

    public String getArtist() {
        return artist;
    }
    public String getVenue() {
        return venue;
    }
    public LocalDate getDate() {
        return date;
    }
    public LocalTime getTime() {
        return time;
    }

    @Override
    public String toString() {
        return "Concert{" +
                "artist='" + artist + '\'' +
                ", venue='" + venue + '\'' +
                ", date=" + date +
                ", time=" + time +
                '}';
    }
}
