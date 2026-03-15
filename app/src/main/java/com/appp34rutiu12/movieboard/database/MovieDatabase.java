package com.appp34rutiu12.movieboard.database;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.appp34rutiu12.movieboard.model.MovieModel;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {MovieModel.class}, version = 1, exportSchema = false)
public abstract class MovieDatabase extends RoomDatabase {
    public abstract MovieDao movieDao();

    private static volatile MovieDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public static MovieDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (MovieDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    MovieDatabase.class, "movie_database")
                            .addCallback(sRoomDatabaseCallback)
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    private static final RoomDatabase.Callback sRoomDatabaseCallback = new RoomDatabase.Callback() {
        @Override
        public void onCreate(@NonNull SupportSQLiteDatabase db) {
            super.onCreate(db);
            databaseWriteExecutor.execute(() -> {
                MovieDao dao = INSTANCE.movieDao();

                // Trending Movies
                dao.insert(new MovieModel("Dune: Part Two", "Sci-Fi", 8.8f, 2024, "https://m.media-amazon.com/images/M/MV5BN2PjYmM4YTUtZTRiYy00YzQ1LWI2YzctMDcwZDU2YjAxNzYyXkEyXkFqcGdeQXVyMTUzMTg2ODkz._V1_.jpg", true, true, false, false));
                dao.insert(new MovieModel("Oppenheimer", "Biography", 8.4f, 2023, "https://m.media-amazon.com/images/M/MV5BMDBmYTZjNjUtN2M1MS00MTQ2LTk2ODgtNTA2MzQyZDFkNDEzXkEyXkFqcGdeQXVyMTMxODk2OTU@._V1_.jpg", false, true, false, false));
                dao.insert(new MovieModel("The Dark Knight", "Action", 9.0f, 2008, "https://m.media-amazon.com/images/M/MV5BMTMxNTMwODM0NF5BMl5BanBnXkFtZTcwODAyMTk2Mw@@._V1_.jpg", true, true, false, false));
                dao.insert(new MovieModel("Inception", "Sci-Fi", 8.8f, 2010, "https://m.media-amazon.com/images/M/MV5BMjAxMzY3NjcxNF5BMl5BanBnXkFtZTcwNTI5OTM0Mw@@._V1_.jpg", false, true, false, false));
                dao.insert(new MovieModel("Spider-Man: Across the Spider-Verse", "Animation", 8.6f, 2023, "https://m.media-amazon.com/images/M/MV5BMzI0NmVkMjEtYmY4MS00ZDMxLTlkZmEtMzU4MDQxYTMzMjU2XkEyXkFqcGdeQXVyMzQ0MzA0NTM@._V1_.jpg", true, true, false, false));

                // Top Rated
                dao.insert(new MovieModel("The Shawshank Redemption", "Drama", 9.3f, 1994, "https://m.media-amazon.com/images/M/MV5BNDE3ODcxYzMtY2YzZC00NmNlLWJiNDMtZDViZWM2MzIxZDYwXkEyXkFqcGdeQXVyNjAwNDUxODI@._V1_.jpg", false, false, true, false));
                dao.insert(new MovieModel("The Godfather", "Crime", 9.2f, 1972, "https://m.media-amazon.com/images/M/MV5BM2MyNjYxNmUtYTAwNi00MTYxLWJmNWYtYzZlODY3ZTk3OTFlXkEyXkFqcGdeQXVyNzkwMjQ5NzM@._V1_.jpg", false, false, true, false));
                dao.insert(new MovieModel("Pulp Fiction", "Crime", 8.9f, 1994, "https://m.media-amazon.com/images/M/MV5BNGNhMDIzZTUtNTBlZi00MTRlLWFjM2ItYzViMjE3YzI5MjA3XkEyXkFqcGdeQXVyNzkwMjQ5NzM@._V1_.jpg", true, false, true, false));
                dao.insert(new MovieModel("Schindler's List", "Biography", 9.0f, 1993, "https://m.media-amazon.com/images/M/MV5BNDE4OTMxMTctMjRhYy00NWE2LWFmMDgtYmI4MGI3NWIxM2UxXkEyXkFqcGdeQXVyNjU0OTQ0OTY@._V1_.jpg", false, false, true, false));
                dao.insert(new MovieModel("The Lord of the Rings: The Return of the King", "Action", 9.0f, 2003, "https://m.media-amazon.com/images/M/MV5BNzA5ZDNlZWMtM2NhNS00NDJjLTk4NDItYTRmY2EwMWZlMTY3XkEyXkFqcGdeQXVyNzkwMjQ5NzM@._V1_.jpg", false, false, true, false));

                // New Releases
                dao.insert(new MovieModel("Kingdom of the Planet of the Apes", "Action", 7.2f, 2024, "https://m.media-amazon.com/images/M/MV5BY2YyNjM2ZGUtNDU1OC00MDFjLTllNDYtNmI4MzFhODdjN2ViXkEyXkFqcGdeQXVyMTUzMTg2ODkz._V1_.jpg", false, false, false, true));
                dao.insert(new MovieModel("The Fall Guy", "Action", 7.1f, 2024, "https://m.media-amazon.com/images/M/MV5BMzYyMWJlMTMtM2EyMS00MTdkLWEwYmQtYWY4NmJiN2Y0MGM0XkEyXkFqcGdeQXVyMTUzMTg2ODkz._V1_.jpg", false, false, false, true));
                dao.insert(new MovieModel("Furiosa: A Mad Max Saga", "Action", 8.0f, 2024, "https://m.media-amazon.com/images/M/MV5BNDM1YmQ0N2ItYTE1Ny00YWQ0LWFmMDMtZGY5ZGRlZDRiYmY5XkEyXkFqcGdeQXVyMTUzMTg2ODkz._V1_.jpg", true, false, false, true));
                dao.insert(new MovieModel("Challengers", "Drama", 7.7f, 2024, "https://m.media-amazon.com/images/M/MV5BNjE4YjE0NWUtOWZlZi00MGI5LWFlNDUtN2NkNzRjNWE0N2M2XkEyXkFqcGdeQXVyMTUzMTg2ODkz._V1_.jpg", false, false, false, true));
                dao.insert(new MovieModel("Civil War", "Action", 7.6f, 2024, "https://m.media-amazon.com/images/M/MV5BYTYyZWE2OTMtM2Y1Zi00NjU4LWE2YjgtY2Y4ZGU2N2VlY2I1XkEyXkFqcGdeQXVyMTUzMTg2ODkz._V1_.jpg", false, false, false, true));
            });
        }
    };
}
