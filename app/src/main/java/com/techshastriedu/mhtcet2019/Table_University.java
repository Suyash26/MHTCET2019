package com.techshastriedu.mhtcet2019;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "University_Table")
public class Table_University implements Parcelable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String university_name;

    @Ignore
    private boolean isChecked;

    protected Table_University(Parcel in) {
        id = in.readInt();
        university_name = in.readString();
        isChecked = in.readByte() != 0;
    }

    public static final Creator<Table_University> CREATOR = new Creator<Table_University>() {
        @Override
        public Table_University createFromParcel(Parcel in) {
            return new Table_University(in);
        }

        @Override
        public Table_University[] newArray(int size) {
            return new Table_University[size];
        }
    };

    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }

    public Table_University(String university_name) {
        this.university_name = university_name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUniversity_name() {
        return university_name;
    }

    public void setUniversity_name(String university_name) {
        this.university_name = university_name;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(university_name);
        dest.writeByte((byte) (isChecked ? 1 : 0));
    }
}
