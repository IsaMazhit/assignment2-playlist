public class Artist {
    String name;
    String genre;
    int DebutYear;

    Artist (String name, String genre, int DebutYear) {
        this.name = (name == null || name.isBlank()) ? "Unknown Artist" : name;
        this.genre = (genre == null || genre.isBlank()) ? "Other" : genre;
        this.DebutYear = ( DebutYear >= 1900 && DebutYear <= 2026) ? DebutYear : 0 ;
    }

    public String getName(){
        return name;
    }
    public String getGenre(){
        return genre;
    }
    public int getDebutYear(){
        return DebutYear;
    }

    public boolean isActiveIn(int year) {
        if ( DebutYear > 0 && DebutYear <= year){
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public String toString() {
        if (DebutYear > 0) {
            return name + " ( " + genre + " , since " + DebutYear + " ) ";
        }
        else {
            return name + " ( " + genre + " )";
        }
    };

}
