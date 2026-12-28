package com.example.lumeperfumes;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Delete;
import androidx.room.Update;
import androidx.room.Query;
import androidx.lifecycle.LiveData;
import java.util.List;

// Defines the database operations for perfumes.
@Dao
public interface PerfumeDao {
    // Inserts a new perfume into the database.
    @Insert
    void insert(Perfume perfume);
    // Deletes a perfume from the database.
    @Delete
    void delete(Perfume perfume);
    // Updates an existing perfume in the database.
    @Update
    void update(Perfume perfume);
    // Retrieves all perfumes as LiveData.
    @Query("SELECT * FROM perfume_table ORDER BY name ASC")
    LiveData<List<Perfume>> getAllPerfumes();
}
