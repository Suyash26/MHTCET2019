package com.techshastriedu.mhtcet2019;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "CategoryLevel_Table")
public class Table_CategoryLevel implements Parcelable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String category_level;

    @Ignore
    private boolean isChecked;

    protected Table_CategoryLevel(Parcel in) {
        id = in.readInt();
        category_level = in.readString();
        isChecked = in.readByte() != 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(category_level);
        dest.writeByte((byte) (isChecked ? 1 : 0));
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Table_CategoryLevel> CREATOR = new Creator<Table_CategoryLevel>() {
        @Override
        public Table_CategoryLevel createFromParcel(Parcel in) {
            return new Table_CategoryLevel(in);
        }

        @Override
        public Table_CategoryLevel[] newArray(int size) {
            return new Table_CategoryLevel[size];
        }
    };

    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }

    public Table_CategoryLevel(String category_level) {
        this.category_level = category_level;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCategory_level() {
        return category_level;
    }

    public void setCategory_level(String category_level) {
        this.category_level = category_level;
    }
}
