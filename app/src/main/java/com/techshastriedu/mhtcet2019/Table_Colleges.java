package com.techshastriedu.mhtcet2019;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "Colleges_Table")
public class Table_Colleges implements Parcelable {
    public static final Creator<Table_Colleges> CREATOR = new Creator<Table_Colleges>() {
        @Override
        public Table_Colleges createFromParcel(Parcel in) {
            return new Table_Colleges(in);
        }

        @Override
        public Table_Colleges[] newArray(int size) {
            return new Table_Colleges[size];
        }
    };
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String college_name;
    private int college_code;
    @Ignore
    private boolean isChecked;

    public Table_Colleges(String college_name, int college_code) {
        this.college_name = college_name;
        this.college_code = college_code;
    }

    protected Table_Colleges(Parcel in) {
        id = in.readInt();
        college_name = in.readString();
        college_code = in.readInt();
        isChecked = in.readByte() != 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(college_name);
        dest.writeInt(college_code);
        dest.writeByte((byte) (isChecked ? 1 : 0));
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public String getCollege_name() {
        return college_name;
    }

    public void setCollege_name(String college_name) {
        this.college_name = college_name;
    }

    public int getCollege_code() {
        return college_code;
    }

    public void setCollege_code(int college_code) {
        this.college_code = college_code;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }
}
