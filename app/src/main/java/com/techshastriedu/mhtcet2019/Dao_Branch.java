package com.techshastriedu.mhtcet2019;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface Dao_Branch {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Table_Branch tableBranch);

    @Query("Select * From Branch_Table ORDER BY Branch_Table.branch_name")
    LiveData<List<Table_Branch>> getAllBranches();

    @Query("Select * From Branch_Table ORDER BY Branch_Table.branch_name")
    List<Table_Branch> getAllBranchesList();

    @Query("Select COUNT(*) FROM Branch_Table")
    int getEntryCount();
}
