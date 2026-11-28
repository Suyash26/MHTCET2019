package com.techshastriedu.mhtcet2019;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "Branch_Table")
public class Table_Branch implements Parcelable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String branch_name;
    private int branch_code;

    @Ignore
    private boolean isChecked;

    protected Table_Branch(Parcel in) {
        id = in.readInt();
        branch_name = in.readString();
        branch_code = in.readInt();
        isChecked = in.readByte() != 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(branch_name);
        dest.writeInt(branch_code);
        dest.writeByte((byte) (isChecked ? 1 : 0));
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Table_Branch> CREATOR = new Creator<Table_Branch>() {
        @Override
        public Table_Branch createFromParcel(Parcel in) {
            return new Table_Branch(in);
        }

        @Override
        public Table_Branch[] newArray(int size) {
            return new Table_Branch[size];
        }
    };

    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }

    public Table_Branch(String branch_name, int branch_code) {
        this.branch_code = branch_code;
        this.branch_name = branch_name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getBranch_code() {
        return branch_code;
    }

    public void setBranch_code(int branch_code) {
        this.branch_code = branch_code;
    }

    public String getBranch_name() {
        return branch_name;
    }

    public void setBranch_name(String branch_name) {
        this.branch_name = branch_name;
    }
}
