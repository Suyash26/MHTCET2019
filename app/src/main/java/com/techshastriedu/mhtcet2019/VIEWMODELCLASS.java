package com.techshastriedu.mhtcet2019;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

public class VIEWMODELCLASS extends AndroidViewModel {

    LiveData<List<Table_Colleges>> allColleges;
    LiveData<List<Table_Branch>> allBranches;
    LiveData<List<Table_CategoryLevel>> allSeatTypes;
    LiveData<List<Table_Category_List>> allCategories;
    LiveData<List<Table_CollegeStatus>> allCollgeStatus;
    LiveData<List<Table_University>> allUniversities;

    REPOSITORY repository;

    public VIEWMODELCLASS(@NonNull Application application) {
        super(application);
        repository = new REPOSITORY(application);

        allColleges = repository.getAllColleges();
        allBranches = repository.getAllBranches();
        allSeatTypes = repository.getAllSeatTypes();
        allCategories = repository.getAllCategories();
        allCollgeStatus = repository.getAllCollegeStatus();
        allUniversities = repository.getAllUniversities();
    }

    public LiveData<List<Table_Colleges>> getAllColleges() {
        return allColleges;
    }

    public LiveData<List<Table_Branch>> getAllBranches() {
        return allBranches;
    }

    public LiveData<List<Table_CategoryLevel>> getAllSeatTypes() {
        return allSeatTypes;
    }

    public LiveData<List<Table_Category_List>> getAllCategories() {
        return allCategories;
    }

    public LiveData<List<Table_CollegeStatus>> getAllCollgeStatus() {
        return allCollgeStatus;
    }

    public LiveData<List<Table_University>> getAllUniversities() {
        return allUniversities;
    }

    //List<Table_Branch> selectedBranchesList, List<Table_Category_List> selectedCategoriesList, List<Table_CategoryLevel> selectedSeatTypesList, List<Table_CollegeStatus> selectedStatusList,
    //                                                       List<Table_Colleges> selectedCollegesList, List<Table_University> selectedUniversitiesList

    public List<ALL_JOINT_DATA_POJO> getAllJoinData(String[] selectedBranchesNames,String[] selectedCategoryNames, String[] selectedStatusNames,
                                                       String[] selectedCollegesNames, String[] selectedUniversitiesNames,int meritRank) {
        return repository.getAllJoinData(selectedBranchesNames,selectedCategoryNames ,selectedStatusNames,
                selectedCollegesNames,selectedUniversitiesNames, meritRank);
    }

    public List<ALL_JOINT_DATA_POJO> getAllJoinDataPojo(String tableBranch, String tableCategory,
                                                    String tableCollege) {
        return repository.getAllJoinDataPojo(tableBranch,tableCategory,tableCollege);
    }
    public int getEntryCount(int categoryPosition) {
        return repository.getEntryCount(categoryPosition);
    }

    // Non Live Data
    public List<Table_Branch> getAllBranchList(){
        return repository.getAllBranchesList();
    }
    public List<Table_CategoryLevel> getAllSeatTypeList(){
        return repository.getAllSeatTypeList();
    }
    public List<Table_Category_List> getAllCategoriesList(){
        return repository.getAllCategoryList();
    }
    public List<Table_CollegeStatus> getAllStatusList(){
        return repository.getAllStatusList();
    }
    public List<Table_Colleges> getAllCollegesList(){
        return repository.getAllCollegeList();
    }
    public List<Table_University> getAllUniversityList(){
        return repository.getAllUniversityList();
    }

}
