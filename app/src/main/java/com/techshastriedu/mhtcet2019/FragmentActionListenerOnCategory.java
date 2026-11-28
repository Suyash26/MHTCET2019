package com.techshastriedu.mhtcet2019;

public interface FragmentActionListenerOnCategory {
    String KEY_SELECTED_CATEGORY_TYPE = "com.example.mhtcet2019.CATEGORY_TYPE";
    String KEY_SELECTED_CATEGORY_TYPE_Position = "com.example.mhtcet2019.CATEGORY_TYPE_POSITION";

    void onCategoryTypeSelected(int position, String category);
}
