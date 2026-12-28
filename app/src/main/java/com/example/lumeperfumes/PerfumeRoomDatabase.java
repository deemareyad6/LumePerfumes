package com.example.lumeperfumes;
import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import android.os.AsyncTask;
import androidx.annotation.NonNull;
import androidx.sqlite.db.SupportSQLiteDatabase;

// Defines the Room database for the perfume application.
@Database(entities = {Perfume.class}, version = 1, exportSchema = false)
public  abstract class PerfumeRoomDatabase  extends RoomDatabase{
    public abstract PerfumeDao perfumeDao();
    // Holds a single instance of the database.
    private static volatile PerfumeRoomDatabase INSTANCE;
    // Creates the database instance if it does not already exist.
    public static PerfumeRoomDatabase getDatabase(
            final Context context){
        if (INSTANCE ==null){
            synchronized (PerfumeRoomDatabase.class){
                if (INSTANCE==null){
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            PerfumeRoomDatabase.class,
                            "perfume_database")
                            .addCallback(sRoomDatabaseCallback).build();
                }
            }
        }return INSTANCE;
    }

    // Populates the database when it is first created.
    private static RoomDatabase.Callback sRoomDatabaseCallback=
            new RoomDatabase.Callback(){
        @Override
                public  void onCreate(@NonNull SupportSQLiteDatabase db){
            super.onCreate(db);
            new PopulateDbAsync(INSTANCE).execute();
        }
            };
    // Inserts the default perfumes on a background thread.
    private static class PopulateDbAsync
            extends AsyncTask<Void, Void, Void> {
        private final PerfumeDao mDao;
        PopulateDbAsync(PerfumeRoomDatabase db){
            mDao =db.perfumeDao();
        }
        @Override
        protected Void doInBackground(Void... voids){
            // Adds the initial perfume collection.
          mDao.insert(new Perfume(
                  "Vanilla Bloom", 45, "Floral",
                  "A soft and sweet vanilla fragrance",
                  R.drawable.vanilla_bloom));
            mDao.insert(new Perfume(
                    "Amber Night", 60, "Oriental",
                    "A warm and elegant amber fragrance",
                    R.drawable.amber_night));
            mDao.insert(new Perfume(
                    "Rose Essence", 50, "Floral",
                    "A delicate and romantic rose fragrance",
                    R.drawable.rose_essence));
            mDao.insert(new Perfume(
                    "White Musk", 40, "Musk",
                    "A soft and clean musk fragrance",
                    R.drawable.whit_musk));
            mDao.insert(new Perfume(
                    "Royal Oud", 85, "Woody",
                    "A rich and luxurious oud fragrance",
                    R.drawable.royal_oud));
            mDao.insert(new Perfume(
                    "Citrus Glow", 35, "Citrus",
                    "A fresh and energetic citrus fragrance",
                    R.drawable.citrus_glow));
            return null;
        }

    }
}
