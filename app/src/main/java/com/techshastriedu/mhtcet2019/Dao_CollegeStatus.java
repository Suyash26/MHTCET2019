package com.techshastriedu.mhtcet2019;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface Dao_CollegeStatus {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Table_CollegeStatus collegeStatus);


    @Query("Select * From CollegeStatus_Table ORDER BY CollegeStatus_Table.college_status")
    LiveData<List<Table_CollegeStatus>> getAllCollegeStatus();

    @Query("Select * From CollegeStatus_Table ORDER BY CollegeStatus_Table.college_status")
    List<Table_CollegeStatus> getAllCollegeStatusList();

    @Query("Select COUNT(*) FROM CollegeStatus_Table")
    int getEntryCount();

}
