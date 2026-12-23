public class Song {
    private final String title;
    private final Artist artist;
    private final int seconds;
    private int plays , likes;

    public Song (String title, Artist artist ,int seconds){
        this.title = (title == null || title.isBlank()) ? "Untitled" : title;
        this.artist = ( artist == null ) ? new Artist (null, null, 0) : artist;
        this.seconds = ( 1 <= seconds && seconds <= 3600 ) ? seconds : 0;
        this.plays = 0;
        this.likes = 0;
    }

    public String getTitle(){
        return title;
    }
    public Artist getArtist(){
        return artist;
    }
    public int getSeconds(){
        return seconds;
    }
    public int getPlays(){
        return plays;
    }
    public int getLikes(){
        return likes;
    }
    public void play(){
        plays ++;
    }

    public boolean like(){
        if ( likes == plays ){
            return false;
        }
        else{
            likes ++;
            return true;
        }
    }
    public double likerate(){
        if ( plays == 0) {
            return 0.0;
        }
        else {
            return (double) likes / plays;
        }
    }
    String duration(){
        int m, s;
        if (seconds < 0) {
            return "-:--";
        }
        m = seconds / 60;
        s = seconds % 60;
        return String.format("%d:%02d", m, s);
    }
    public String toString(){
        return title + " " + artist.getName() + " " + duration() + " Plays: " + plays + " Likes: " + likes;
    }
}
