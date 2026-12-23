# assignment2-playlist

# 1. What the program does

This is a small music app with three classes: Artist, Song and Playlist. Every song has one artist and counts its plays and likes. A playlist stores songs in order, and one song can be in many playlists. If the input is wrong, the program does not crash. It saves a default value instead.

## Class diagram

![Class diagram](docs/classes.png)

# 2. How to compile and run

I need Java 17 or newer. Run in the project folder:

javac -d out src/*.java
java -cp out Main
java -cp out LabTests
Main output

## Main output

All tests pass

![Main output](docs/screenshots/Mainresult.png)

Tests passed

![Tests passed](docs/screenshots/Labtestsresult.png)

# 3. Questions

Why may getArtist() return the object itself, while getSongs() must return a new array? Nobody can change an Artist, because its fields are final and there are no setters. But anybody who has an array can change its cells. If getSongs() gave the real array, other code could break the playlist. So it gives a copy. The songs inside are the same objects.

Why is the link between Playlist and Song an aggregation? The playlist only keeps links to songs. It does not create them. If we remove a song from a playlist, the song still exists and can be in other playlists.

One bug I met and how I fixed it TODO: the if... else statment didn't work so I used " (Statment) ? If it's true : If it's false"

# 4. AI use

AI  was used to debug or to understand my little mistakes made in syntax or logical operetions.
