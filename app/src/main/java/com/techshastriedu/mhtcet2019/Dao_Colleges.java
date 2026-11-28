package com.techshastriedu.mhtcet2019;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface Dao_Colleges {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Table_Colleges table_colleges);

    @Query("Select * From Colleges_Table ORDER BY Colleges_Table.college_code")
    LiveData<List<Table_Colleges>> getAllColleges();

    @Query("Select * From Colleges_Table ORDER BY Colleges_Table.college_code")
    List<Table_Colleges> getAllCollegesList();

    @Query("Select COUNT(*) FROM Colleges_Table")
    int getEntryCount();
}
