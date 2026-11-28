package com.techshastriedu.mhtcet2019;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "CollegeStatus_Table")
public class Table_CollegeStatus implements Parcelable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String college_status;

    @Ignore
    private boolean isChecked;

    protected Table_CollegeStatus(Parcel in) {
        id = in.readInt();
        college_status = in.readString();
        isChecked = in.readByte() != 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(college_status);
        dest.writeByte((byte) (isChecked ? 1 : 0));
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Table_CollegeStatus> CREATOR = new Creator<Table_CollegeStatus>() {
        @Override
        public Table_CollegeStatus createFromParcel(Parcel in) {
            return new Table_CollegeStatus(in);
        }

        @Override
        public Table_CollegeStatus[] newArray(int size) {
            return new Table_CollegeStatus[size];
        }
    };

    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }

    public Table_CollegeStatus(String college_status) {
        this.college_status = college_status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCollege_status() {
        return college_status;
    }

    public void setCollege_status(String college_status) {
        this.college_status = college_status;
    }
}
