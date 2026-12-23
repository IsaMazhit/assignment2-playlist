public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("Clairo", "Indie", 2017);
        Artist artist2 = new Artist("Frank Ocean", "R&B", 2011);

        Song s1 = new Song("Bags", artist1, 200);
        Song s2 = new Song("Flaming Hot Cheetos", artist1, 230);
        Song s3 = new Song("Bad Religion", artist2, 200);
        Song s4 = new Song("Self Control", artist2, 260);

        Artist invalidArtist = new Artist("", null, 1800);
        Song invalidSong = new Song("", null, -5);

        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);

        Playlist playlist1 = new Playlist("My Favorites", 10);
        Playlist playlist2 = new Playlist("R&B and Indie", 10);

        playlist1.add(s1);
        playlist1.add(s2);
        playlist1.add(s3);

        playlist2.add(s1);
        playlist2.add(s3);
        playlist2.add(s4);

        playlist1.playAll();
        playlist1.playAll();
        playlist1.playAll();

        playlist2.playAll();

        s1.like();
        s1.like();
        s2.like();
        s3.like();

        System.out.println("\n   PLAYLIST 1    ");
        playlist1.printReport();

        System.out.println("\n   PLAYLIST 2    ");
        playlist2.printReport();

        System.out.println("\n  SHARED SONG    ");
        System.out.println("Plays in playlist 1: " + playlist1.get(0).getPlays());

        System.out.println("Plays in playlist 2: " + playlist2.get(0).getPlays());

        playlist1.moveUp(2);

        Song removed = playlist1.remove(1);
        System.out.println("\nRemoved song: " + removed);

        System.out.println("Most played: " + playlist1.mostPlayed());

        Song[] copy = playlist1.getSongs();
        copy[0] = null;

        System.out.println("\nFirst song in original playlist: " + playlist1.get(0));
        System.out.println("First element in copied array: " + copy[0]);
    }
}