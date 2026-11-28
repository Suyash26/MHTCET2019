package com.techshastriedu.mhtcet2019;

import android.app.Application;
import android.os.AsyncTask;

import androidx.lifecycle.LiveData;

import java.util.ArrayList;
import java.util.List;

public class REPOSITORY {

    Dao_Colleges daoColleges;
    Dao_Branch daoBranch;
    Dao_CutOff daoCutOff;
    Dao_CategoryLevel daoSeatType;
    Dao_University daoUniversity;
    Dao_CategoryList daoCategoryList;
    Dao_CollegeStatus daoCollegeStatus;

    List<Object> daoList = new ArrayList<>();

    private String[] selectedBranchesNames, selectedSeatTypeNames, selectedCategoryNames,
            selectedStatusNames, selectedCollegesNames, selectedUniversitiesNames;


    LiveData<List<Table_Colleges>> allColleges;
    LiveData<List<Table_Branch>> allBranches;
    LiveData<List<Table_CategoryLevel>> allSeatTypes;
    LiveData<List<Table_University>> allUniversities;
    LiveData<List<Table_Category_List>> allCategories;
    LiveData<List<Table_CollegeStatus>> allCollegeStatus;

    public REPOSITORY(Application application) {

        DATABASE_MHTCET db = DATABASE_MHTCET.getInstance(application);
        daoColleges = db.daoColleges();
        daoCutOff = db.dao_cutOff();
        daoBranch = db.daoBranch();
        daoSeatType = db.daoCategoryLevel();
        daoUniversity = db.daoUniversity();
        daoCategoryList = db.daoCategoryList();
        daoCollegeStatus = db.daoCollegeStatus();


        daoList.add(daoBranch);
        daoList.add(daoSeatType);
        daoList.add(daoCategoryList);
        daoList.add(daoCollegeStatus);
        daoList.add(daoColleges);
        daoList.add(daoUniversity);


        allColleges = daoColleges.getAllColleges();
        allBranches = daoBranch.getAllBranches();
        allSeatTypes = daoSeatType.getAllSeatTypes();
        allCategories = daoCategoryList.getAllCategories();
        allCollegeStatus = daoCollegeStatus.getAllCollegeStatus();
        allUniversities = daoUniversity.getAllUniversity();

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

    public LiveData<List<Table_CollegeStatus>> getAllCollegeStatus() {
        return allCollegeStatus;
    }

    public LiveData<List<Table_University>> getAllUniversities() {
        return allUniversities;
    }


    // !---- All Join Data --!!
    public List<ALL_JOINT_DATA_POJO> getAllJoinDataPojo(String tableBranch, String tableCategory,
                                                    String tableCollege) {
        List<ALL_JOINT_DATA_POJO> allJoinData = new ArrayList<>();
        ASYNC_TASK_POJO asyncTaskPojo  = new ASYNC_TASK_POJO(tableBranch, tableCategory,
                tableCollege);
        try {
            allJoinData = new getAllJoinDataAsyncTask(daoCutOff).execute(asyncTaskPojo).get();
        } catch (Exception e) {

        }
        return allJoinData;
    }

    public static class getAllJoinDataAsyncTask extends AsyncTask<ASYNC_TASK_POJO, Void, List<ALL_JOINT_DATA_POJO>> {
        private Dao_CutOff daoCutOff;

        public getAllJoinDataAsyncTask(Dao_CutOff daoCutOff) {
            this.daoCutOff = daoCutOff;
        }


        @Override
        protected List<ALL_JOINT_DATA_POJO> doInBackground(ASYNC_TASK_POJO... async_task_pojos) {
            return daoCutOff.loadAllJoinDataPojo2(async_task_pojos[0].getBranchName(),async_task_pojos[0].getCategoryName(),
                    async_task_pojos[0].getCollegeName());
        }
    }


    // !-- All Join DATA Filters --!!
    public List<ALL_JOINT_DATA_POJO> getAllJoinData(String[] selectedBranchesNames,String[] selectedCategoryNames, String[] selectedStatusNames,
                                                    String[] selectedCollegesNames, String[] selectedUniversitiesNames, int meritRank) {


        ASYNC_TASK_POJO asyncTaskPojo = new ASYNC_TASK_POJO(selectedBranchesNames, selectedCategoryNames,
                selectedStatusNames, selectedCollegesNames, selectedUniversitiesNames, meritRank);

        List<ALL_JOINT_DATA_POJO> allJoinData = new ArrayList<>();
        try {
            allJoinData = new getAllJoinDataAsyncTaskPOJO(daoCutOff).execute(asyncTaskPojo).get();
        } catch (Exception e) {
        }
        return allJoinData;
    }

    public static class getAllJoinDataAsyncTaskPOJO extends AsyncTask<ASYNC_TASK_POJO, Void, List<ALL_JOINT_DATA_POJO>> {
        private Dao_CutOff daoCutOff;

        public getAllJoinDataAsyncTaskPOJO(Dao_CutOff daoCutOff) {
            this.daoCutOff = daoCutOff;
        }

        @Override
        protected List<ALL_JOINT_DATA_POJO> doInBackground(ASYNC_TASK_POJO... async_task_pojos) {

            return daoCutOff.loadAllJoinDataPojo(async_task_pojos[0].getSelectedBranchesNames(),
                    async_task_pojos[0].getSelectedCategoryNames(), async_task_pojos[0].getSelectedStatusNames(), async_task_pojos[0].getSelectedCollegesNames(),
                    async_task_pojos[0].getSelectedUniversitiesNames(),async_task_pojos[0].getMeritRank());
        }
    }

    // !-- Non-Live Data Lists Values
    public List<Table_Branch> getAllBranchesList() {
        List<Table_Branch> tableBranches = new ArrayList<>();
        try {
            tableBranches = new getAllBranchAsyncTask(daoBranch).execute().get();
        } catch (Exception e) {

        }
        return tableBranches;
    }

    public static class getAllBranchAsyncTask extends AsyncTask<Void, Void, List<Table_Branch>> {
        private Dao_Branch daoBranch;

        public getAllBranchAsyncTask(Dao_Branch daoBranch) {
            this.daoBranch = daoBranch;
        }

        @Override
        protected List<Table_Branch> doInBackground(Void... voids) {
            return daoBranch.getAllBranchesList();
        }
    }

    // 2.0000 getAllSEatTypes
    public List<Table_CategoryLevel> getAllSeatTypeList() {
        List<Table_CategoryLevel> tableCategoryLevels = new ArrayList<>();
        try {
            tableCategoryLevels = new getAllSeatTypeAsyncTask(daoSeatType).execute().get();
        } catch (Exception e) {

        }
        return tableCategoryLevels;
    }

    public static class getAllSeatTypeAsyncTask extends AsyncTask<Void, Void, List<Table_CategoryLevel>> {
        private Dao_CategoryLevel daoSeatType;

        public getAllSeatTypeAsyncTask(Dao_CategoryLevel daoSeatType) {
            this.daoSeatType = daoSeatType;
        }

        @Override
        protected List<Table_CategoryLevel> doInBackground(Void... voids) {
            return daoSeatType.getAllSeatTypesList();
        }
    }

    //3.0 GetAllCategories
    public List<Table_Category_List> getAllCategoryList() {
        List<Table_Category_List> tableCategoryLists = new ArrayList<>();
        try {
            tableCategoryLists = new getAllCategoryAsyncTask(daoCategoryList).execute().get();
        } catch (Exception e) {

        }
        return tableCategoryLists;
    }

    public static class getAllCategoryAsyncTask extends AsyncTask<Void, Void, List<Table_Category_List>> {
        private Dao_CategoryList daoCategoryList;

        public getAllCategoryAsyncTask(Dao_CategoryList daoCategoryList) {
            this.daoCategoryList = daoCategoryList;
        }

        @Override
        protected List<Table_Category_List> doInBackground(Void... voids) {
            return daoCategoryList.getAllCategoriesList();
        }
    }

    //4. GetAllStatusList
    public List<Table_CollegeStatus> getAllStatusList() {
        List<Table_CollegeStatus> tableCollegeStatuses = new ArrayList<>();
        try {
            tableCollegeStatuses = new getAllStatusAsyncTask(daoCollegeStatus).execute().get();
        } catch (Exception e) {

        }
        return tableCollegeStatuses;
    }

    public static class getAllStatusAsyncTask extends AsyncTask<Void, Void, List<Table_CollegeStatus>> {
        private Dao_CollegeStatus daoCollegeStatus;

        public getAllStatusAsyncTask(Dao_CollegeStatus daoCollegeStatus) {
            this.daoCollegeStatus = daoCollegeStatus;
        }

        @Override
        protected List<Table_CollegeStatus> doInBackground(Void... voids) {
            return daoCollegeStatus.getAllCollegeStatusList();
        }
    }


    // 5.00 GetAllColleges
    public List<Table_Colleges> getAllCollegeList() {
        List<Table_Colleges> tableColleges = new ArrayList<>();
        try {
            tableColleges = new getAllCollegesAsyncTask(daoColleges).execute().get();
        } catch (Exception e) {

        }
        return tableColleges;
    }

    public static class getAllCollegesAsyncTask extends AsyncTask<Void, Void, List<Table_Colleges>> {
        private Dao_Colleges daoColleges;

        public getAllCollegesAsyncTask(Dao_Colleges daoColleges) {
            this.daoColleges = daoColleges;
        }

        @Override
        protected List<Table_Colleges> doInBackground(Void... voids) {
            return daoColleges.getAllCollegesList();
        }
    }


    // 6.00 GetAllUniversities
    public List<Table_University> getAllUniversityList() {
        List<Table_University> table_universities = new ArrayList<>();
        try {
            table_universities = new getAllUniversityAsyncTask(daoUniversity).execute().get();
        } catch (Exception e) {

        }
        return table_universities;
    }

    public static class getAllUniversityAsyncTask extends AsyncTask<Void, Void, List<Table_University>> {
        private Dao_University daoUniversity;

        public getAllUniversityAsyncTask(Dao_University daoUniversity) {
            this.daoUniversity = daoUniversity;
        }

        @Override
        protected List<Table_University> doInBackground(Void... voids) {
            return daoUniversity.getAllUniversityList();
        }
    }


    // !--- For Getting Filter Counts --!!
    public int getEntryCount(int categoryPosition) {
        int count = 0;
        try {
            count = new getEntryCountAsyncTask(daoList, categoryPosition).execute().get();
        } catch (Exception e) {

        }
        return count;
    }

    public static class getEntryCountAsyncTask extends AsyncTask<Void, Void, Integer> {

        private Dao_Colleges daoColleges;
        private Dao_Branch daoBranch;
        private Dao_CategoryLevel daoSeatType;
        private Dao_University daoUniversity;
        private Dao_CategoryList daoCategoryList;
        private Dao_CollegeStatus daoCollegeStatus;
        private int categoryPosition;

        public getEntryCountAsyncTask(List<Object> daoList, int categoryPosition) {
            this.categoryPosition = categoryPosition;
            this.daoBranch = (Dao_Branch) daoList.get(0);
            this.daoSeatType = (Dao_CategoryLevel) daoList.get(1);
            this.daoCategoryList = (Dao_CategoryList) daoList.get(2);
            this.daoCollegeStatus = (Dao_CollegeStatus) daoList.get(3);
            this.daoColleges = (Dao_Colleges) daoList.get(4);
            this.daoUniversity = (Dao_University) daoList.get(5);
        }

        @Override
        protected Integer doInBackground(Void... voids) {
            switch (categoryPosition) {
                case 0:
                    return daoBranch.getEntryCount();
                case 1:
                    return daoSeatType.getEntryCount();
                case 2:
                    return daoCategoryList.getEntryCount();
                case 3:
                    return daoCollegeStatus.getEntryCount();
                case 4:
                    return daoColleges.getEntryCount();
                case 5:
                    return daoUniversity.getEntryCount();
                default:
                    return null;
            }

        }
    }

}
