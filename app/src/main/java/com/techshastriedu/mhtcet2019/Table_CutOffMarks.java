package com.techshastriedu.mhtcet2019;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Table_CutOff", primaryKeys = {"college_id","branch_id","university_id",
        "status_id","category_level_id","category_id"})
public class Table_CutOffMarks {

    @ColumnInfo(name = "college_id")
    private int id_college;
    @ColumnInfo(name="branch_id")
    private int id_course;
    @ColumnInfo(name="university_id")
    private int id_university;
    @ColumnInfo(name="status_id")
    private int id_status;
    @ColumnInfo(name="category_level_id")
    private int id_categoryLevel;
    @ColumnInfo(name="category_id")
    private int id_category_name;

    @ColumnInfo(name="precentile")
    private float percentile;

    @ColumnInfo(name="rank")
    private int rank_merit;

    public Table_CutOffMarks(int id_college, int id_course, int id_university, int id_status, int id_categoryLevel,
                             int id_category_name, float percentile, int rank_merit) {
        this.id_college = id_college;
        this.id_course = id_course;
        this.id_university = id_university;
        this.id_status = id_status;
        this.id_categoryLevel = id_categoryLevel;
        this.id_category_name = id_category_name;
        this.percentile = percentile;
        this.rank_merit = rank_merit;
    }

    public int getId_college() {
        return id_college;
    }

    public void setId_college(int id_college) {
        this.id_college = id_college;
    }

    public int getId_course() {
        return id_course;
    }

    public void setId_course(int id_course) {
        this.id_course = id_course;
    }

    public int getId_university() {
        return id_university;
    }

    public void setId_university(int id_university) {
        this.id_university = id_university;
    }

    public int getId_status() {
        return id_status;
    }

    public void setId_status(int id_status) {
        this.id_status = id_status;
    }

    public int getId_categoryLevel() {
        return id_categoryLevel;
    }

    public void setId_categoryLevel(int id_categoryLevel) {
        this.id_categoryLevel = id_categoryLevel;
    }

    public int getId_category_name() {
        return id_category_name;
    }

    public void setId_category_name(int id_category_name) {
        this.id_category_name = id_category_name;
    }

    public float getPercentile() {
        return percentile;
    }

    public void setPercentile(float percentile) {
        this.percentile = percentile;
    }

    public int getRank_merit() {
        return rank_merit;
    }

    public void setRank_merit(int rank_merit) {
        this.rank_merit = rank_merit;
    }
}
