package com.techshastriedu.mhtcet2019;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface Dao_CategoryList {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Table_Category_List category_list);

    @Query("Select * From CategoryList_Table ORDER BY CategoryList_Table.category_name")
    LiveData<List<Table_Category_List>> getAllCategories();

    @Query("Select * From CategoryList_Table ORDER BY CategoryList_Table.category_name")
    List<Table_Category_List> getAllCategoriesList();

    @Query("Select COUNT(*) FROM CategoryList_Table")
    int getEntryCount();
}
