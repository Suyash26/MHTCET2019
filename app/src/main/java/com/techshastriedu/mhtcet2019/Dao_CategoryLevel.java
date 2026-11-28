package com.techshastriedu.mhtcet2019;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface Dao_CategoryLevel {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Table_CategoryLevel categoryLevel);

    @Query("Select * From CategoryLevel_Table ORDER BY CategoryLevel_Table.category_level")
    LiveData<List<Table_CategoryLevel>> getAllSeatTypes();

    @Query("Select * From CategoryLevel_Table ORDER BY CategoryLevel_Table.category_level")
    List<Table_CategoryLevel> getAllSeatTypesList();

    @Query("Select COUNT(*) FROM CategoryLevel_Table")
    int getEntryCount();
}
