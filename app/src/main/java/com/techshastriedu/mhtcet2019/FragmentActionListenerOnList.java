package com.techshastriedu.mhtcet2019;

public interface FragmentActionListenerOnList {

    void onBranchCheckedListner(Boolean isChecked, Table_Branch tableBranch);
    void onSeatTypeCheckedListner(Boolean isChecked, Table_CategoryLevel tableSeatTypes);
    void onCategoryCheckedListner(Boolean isChecked, Table_Category_List tableCategoryList);
    void onStatusCheckedListner(Boolean isChecked, Table_CollegeStatus tableCollegeStatus);
    void onCollegeCheckedListner(Boolean isChecked, Table_Colleges tableColleges);
    void onUniversityCheckedListner(Boolean isChecked, Table_University tableUniversity);

}
