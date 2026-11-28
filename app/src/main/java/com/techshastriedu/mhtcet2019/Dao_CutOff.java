package com.techshastriedu.mhtcet2019;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface Dao_CutOff {

    String queryAllJoinData = "SELECT Colleges_Table.college_name As ColName, Colleges_Table.college_code As ColCode,\"+\n" +
            "            \" Branch_Table.branch_name As BrName, Branch_Table.branch_code As BrCode,\"+\n" +
            "            \" CategoryLevel_Table.category_level As CatLevel, CategoryList_Table.category_name As CatName,\"+\n" +
            "            \" CollegeStatus_Table.college_status As ColStatus, University_Table.university_name As UnivName,\"+\n" +
            "            \" Table_CutOff.precentile As percentile, Table_CutOff.rank As MeritRank\"+\n" +
            "            \" FROM Table_CutOff  INNER JOIN Colleges_Table ON Colleges_Table.id = Table_CutOff.college_id\"+\n" +
            "            \" INNER JOIN Branch_Table ON Branch_Table.id = Table_CutOff.branch_id\"+\n" +
            "            \" INNER JOIN CategoryLevel_Table ON CategoryLevel_Table.id = Table_CutOff.category_level_id\"+\n" +
            "            \" INNER JOIN CategoryList_Table ON CategoryList_Table.id = Table_CutOff.category_id\"+\"\" +\n" +
            "            \" INNER JOIN CollegeStatus_Table ON CollegeStatus_Table.id = Table_CutOff.status_id\"+\"\" +\n" +
            "            \" INNER JOIN University_Table ON University_Table.id = Table_CutOff.university_id";




    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Table_CutOffMarks cutOffMarks);


    @Query("SELECT \n" +
            "\tcolg.college_name as colName,\n" +
            "\tcolg.college_code as colCode,\n" +
            "\tbr.branch_name as brName,\n" +
            "\tbr.branch_code as brCode,\n" +
            "\tcat.category_name as catName,\n" +
            "\tstat.college_status as colStatus,\n" +
            "\tuniv.university_name as univName,\n" +
            "\tsum(case when r.category_level_id=5 then r.precentile end ) percentile_s1,\n" +
            "\tsum(case when r.category_level_id=3 then r.precentile end ) percentile_ohoh,\n" +
            "\tsum(case when r.category_level_id=4 then r.precentile end ) percentile_ohh,\n" +
            "\tsum(case when r.category_level_id=3 then r.precentile end ) percentile_hoh,\n" +
            "\tsum(case when r.category_level_id=1 then r.precentile end ) percentile_hh,\n" +
            "\tsum(case when r.category_level_id=5 then r.rank end ) rank_s1,\n" +
            "\tsum(case when r.category_level_id=3 then r.rank end ) rank_ohoh,\n" +
            "\tsum(case when r.category_level_id=4 then r.rank end ) rank_ohh,\n" +
            "\tsum(case when r.category_level_id=2 then r.rank end ) rank_hoh,\n" +
            "\tsum(case when r.category_level_id=1 then r.rank end ) rank_hh\n" +
            "FROM \n" +
            "\tColleges_Table colg\t\n" +
            "\tJOIN Table_CutOff r on \n" +
            "\t\tcolg.id = r.college_id \n" +
            "\tJOIN Branch_Table br on\n" +
            "\t\tbr.id = r.branch_id\n" +
            "\tJOIN CategoryList_Table cat on\n" +
            "\t\tcat.id = r.category_id\n" +
            "\tJOIN CollegeStatus_Table stat on\n" +
            "\t\tstat.id = r.status_id\n" +
            "\tJOIN University_Table univ on\n" +
            "\t\tuniv.id = r.university_id\t\n" +
            "\tgroup by colg.college_name, br.branch_name,cat.category_name,stat.college_status,univ.university_name\t\t\n" +
            " Having brName IN(:BranchNames)" +
            " AND catName IN(:CategoryNames)" +
            " AND colStatus IN(:StatusNames) AND colName IN(:CollegeNames) AND univName IN(:UniversityNames)"+
            " AND (rank_s1 >= :meritRank OR rank_hh >= :meritRank OR rank_hoh >= :meritRank"+
            " OR rank_ohh >= :meritRank OR rank_ohoh >= :meritRank)"+
            " Order by COALESCE(rank_s1,rank_ohoh,rank_ohh, rank_hoh,rank_hh)"+
            "\t\n" +
            "\t\n")
    List<ALL_JOINT_DATA_POJO> loadAllJoinDataPojo(String[] BranchNames, String[] CategoryNames,String[] StatusNames,
                                                  String[] CollegeNames, String[] UniversityNames,int meritRank);

    @Query("SELECT \n" +
            "\tcolg.college_name as colName,\n" +
            "\tcolg.college_code as colCode,\n" +
            "\tbr.branch_name as brName,\n" +
            "\tbr.branch_code as brCode,\n" +
            "\tcat.category_name as catName,\n" +
            "\tstat.college_status as colStatus,\n" +
            "\tuniv.university_name as univName,\n" +
            "\tsum(case when r.category_level_id=5 then r.precentile end ) percentile_s1,\n" +
            "\tsum(case when r.category_level_id=3 then r.precentile end ) percentile_ohoh,\n" +
            "\tsum(case when r.category_level_id=4 then r.precentile end ) percentile_ohh,\n" +
            "\tsum(case when r.category_level_id=2 then r.precentile end ) percentile_hoh,\n" +
            "\tsum(case when r.category_level_id=1 then r.precentile end ) percentile_hh,\n" +
            "\tsum(case when r.category_level_id=5 then r.rank end ) rank_s1,\n" +
            "\tsum(case when r.category_level_id=3 then r.rank end ) rank_ohoh,\n" +
            "\tsum(case when r.category_level_id=4 then r.rank end ) rank_ohh,\n" +
            "\tsum(case when r.category_level_id=2 then r.rank end ) rank_hoh,\n" +
            "\tsum(case when r.category_level_id=1 then r.rank end ) rank_hh\n" +
            "FROM \n" +
            "\tColleges_Table colg\t\n" +
            "\tJOIN Table_CutOff r on \n" +
            "\t\tcolg.id = r.college_id \n" +
            "\tJOIN Branch_Table br on\n" +
            "\t\tbr.id = r.branch_id\n" +
            "\tJOIN CategoryList_Table cat on\n" +
            "\t\tcat.id = r.category_id\n" +
            "\tJOIN CollegeStatus_Table stat on\n" +
            "\t\tstat.id = r.status_id\n" +
            "\tJOIN University_Table univ on\n" +
            "\t\tuniv.id = r.university_id\t\n" +
            " Where brName = :branchName AND catName = :categoryName AND colName = :collegeName"+
            "\tgroup by colg.college_name, br.branch_name,cat.category_name,stat.college_status,univ.university_name\t\t\n" +
            " Order by COALESCE(rank_s1,rank_ohoh,rank_ohh, rank_hoh,rank_hh)"+
            "\t\n" +
            "\t\n" +
            "\t\n")
    List<ALL_JOINT_DATA_POJO> loadAllJoinDataPojo2(String branchName, String categoryName, String collegeName);




    @Query("SELECT Colleges_Table.college_name As ColName, Colleges_Table.college_code As ColCode,"+
            " Branch_Table.branch_name As BrName, Branch_Table.branch_code As BrCode,"+
            " CategoryLevel_Table.category_level As CatLevel, CategoryList_Table.category_name As CatName,"+
            " CollegeStatus_Table.college_status As ColStatus, University_Table.university_name As UnivName,"+
            " Table_CutOff.precentile As percentile, Table_CutOff.rank As MeritRank"+
            " FROM Table_CutOff  INNER JOIN Colleges_Table ON Colleges_Table.id = Table_CutOff.college_id"+
            " INNER JOIN Branch_Table ON Branch_Table.id = Table_CutOff.branch_id"+
            " INNER JOIN CategoryLevel_Table ON CategoryLevel_Table.id = Table_CutOff.category_level_id"+
            " INNER JOIN CategoryList_Table ON CategoryList_Table.id = Table_CutOff.category_id"+"" +
            " INNER JOIN CollegeStatus_Table ON CollegeStatus_Table.id = Table_CutOff.status_id"+"" +
            " INNER JOIN University_Table ON University_Table.id = Table_CutOff.university_id")
    List<AllJoinData> loadAllJoinData();


    @Query("SELECT Colleges_Table.college_name As ColName, Colleges_Table.college_code As ColCode,"+
            " Branch_Table.branch_name As BrName, Branch_Table.branch_code As BrCode,"+
            " CategoryLevel_Table.category_level As CatLevel, CategoryList_Table.category_name As CatName,"+
            " CollegeStatus_Table.college_status As ColStatus, University_Table.university_name As UnivName,"+
            " Table_CutOff.precentile As percentile, Table_CutOff.rank As MeritRank"+
            " FROM Table_CutOff  INNER JOIN Colleges_Table ON Colleges_Table.id = Table_CutOff.college_id"+
            " INNER JOIN Branch_Table ON Branch_Table.id = Table_CutOff.branch_id"+
            " INNER JOIN CategoryLevel_Table ON CategoryLevel_Table.id = Table_CutOff.category_level_id"+
            " INNER JOIN CategoryList_Table ON CategoryList_Table.id = Table_CutOff.category_id"+"" +
            " INNER JOIN CollegeStatus_Table ON CollegeStatus_Table.id = Table_CutOff.status_id"+"" +
            " INNER JOIN University_Table ON University_Table.id = Table_CutOff.university_id"+
            " Where BrName IN(:BranchNames) AND CatLevel IN(:CatLevelNames)" +
            " AND CatName IN(:CategoryNames)" +
            " AND ColStatus IN(:StatusNames) AND ColName IN(:CollegeNames) AND UnivName IN(:UniversityNames)")
    List<AllJoinData> loadAllJoinData(String[] BranchNames, String[] CatLevelNames,String[] CategoryNames,String[] StatusNames,
                                      String[] CollegeNames, String[] UniversityNames);


    static class AllJoinData{
        public String ColName;
        public int ColCode;
        public String BrName;
        public int BrCode;
        public String CatLevel;
        public String CatName;
        public String ColStatus;
        public String UnivName;
        public Long percentile;
        public int MeritRank;



        public String getColName() {
            return ColName;
        }

        public void setColName(String colName) {
            ColName = colName;
        }

        public int getColCode() {
            return ColCode;
        }

        public void setColCode(int colCode) {
            ColCode = colCode;
        }

        public String getBrName() {
            return BrName;
        }

        public void setBrName(String brName) {
            BrName = brName;
        }

        public int getBrCode() {
            return BrCode;
        }

        public void setBrCode(int brCode) {
            BrCode = brCode;
        }

        public String getCatLevel() {
            return CatLevel;
        }

        public void setCatLevel(String catLevel) {
            CatLevel = catLevel;
        }

        public String getCatName() {
            return CatName;
        }

        public void setCatName(String catName) {
            CatName = catName;
        }

        public String getColStatus() {
            return ColStatus;
        }

        public void setColStatus(String colStatus) {
            ColStatus = colStatus;
        }

        public String getUnivName() {
            return UnivName;
        }

        public void setUnivName(String univName) {
            UnivName = univName;
        }

        public Long getPercentile() {
            return percentile;
        }

        public void setPercentile(Long percentile) {
            this.percentile = percentile;
        }

        public int getMeritRank() {
            return MeritRank;
        }

        public void setMeritRank(int meritRank) {
            MeritRank = meritRank;
        }
    }

}
