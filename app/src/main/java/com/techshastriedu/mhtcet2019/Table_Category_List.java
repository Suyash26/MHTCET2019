package com.techshastriedu.mhtcet2019;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "CategoryList_Table")
public class Table_Category_List implements Parcelable {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String category_name;

    @Ignore
    private boolean isChecked;

    protected Table_Category_List(Parcel in) {
        id = in.readInt();
        category_name = in.readString();
        isChecked = in.readByte() != 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(category_name);
        dest.writeByte((byte) (isChecked ? 1 : 0));
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Table_Category_List> CREATOR = new Creator<Table_Category_List>() {
        @Override
        public Table_Category_List createFromParcel(Parcel in) {
            return new Table_Category_List(in);
        }

        @Override
        public Table_Category_List[] newArray(int size) {
            return new Table_Category_List[size];
        }
    };

    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }

    public Table_Category_List(String category_name) {
        this.category_name = category_name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCategory_name() {
        return category_name;
    }

    public void setCategory_name(String category_name) {
        this.category_name = category_name;
    }

    @NonNull
    @Override
    public String toString() {
        return category_name;
    }
}
