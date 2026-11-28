package com.techshastriedu.mhtcet2019;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface Dao_University {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Table_University tableUniversity);

    @Query("Select * From University_Table ORDER BY University_Table.university_name")
    LiveData<List<Table_University>> getAllUniversity();

    @Query("Select * From University_Table ORDER BY University_Table.university_name")
    List<Table_University> getAllUniversityList();

    @Query("Select COUNT(*) FROM University_Table")
    int getEntryCount();
}
