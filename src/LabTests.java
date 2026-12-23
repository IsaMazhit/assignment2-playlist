public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("[PASS] " + name);
            passed++;
        } else {
            System.out.println("[FAIL] " + name);
            failed++;
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Clairo", "Indie", 2107);

        Song s1 = new Song("Bags", artist, 300);
        Song s2 = new Song("Flaming Hot Cheetos", artist, 230);

        Playlist playlist = new Playlist("Favorites", 5);


        check("Normal artist name", artist.getName().equals("Clairo"));

        check("Normal song title", s1.getTitle().equals("Bags"));

        check("Add song", playlist.add(s1));

        check("Get song", playlist.get(0) == s1);


        check("Minimum capacity is 1", new Playlist("Small", 0).getCapacity() == 1);

        check("Maximum capacity is 100", new Playlist("Big", 150).getCapacity() == 100);

        check("Song duration at 1 second", new Song("Short", artist, 1).getSeconds() == 1);

        check("Song duration at 3600 seconds", new Song("Long", artist, 3600).getSeconds() == 3600);

        check("Null song cannot be added", !playlist.add(null));

        check("Duplicate object cannot be added", !playlist.add(s1));

        check("Invalid index returns null", playlist.get(-1) == null);

        check("Invalid remove returns null", playlist.remove(10) == null);

        check("Invalid moveUp returns false", !playlist.moveUp(0));

        s1.play();

        check("Play increases plays", s1.getPlays() == 1);

        check("Like works after playing", s1.like() && s1.getLikes() == 1);

        check("Cannot like more times than played", !s1.like());

        playlist.add(s2);

        Song[] copy = playlist.getSongs();
        copy[0] = null;

        check("getSongs returns a separate array", playlist.get(0) == s1 && copy[0] == null);

        System.out.println("\nPassed: " + passed);
        System.out.println("Failed: " + failed);
    }
}