package com.techshastriedu.mhtcet2019;

public class ASYNC_TASK_POJO {

    private String[] selectedBranchesNames,
            selectedCategoryNames, selectedStatusNames, selectedCollegesNames, selectedUniversitiesNames;
    private int meritRank;

    private String collegeName, branchName, categoryName;

    public ASYNC_TASK_POJO(String branchName, String categoryName, String collegeName) {
        this.collegeName = collegeName;
        this.branchName = branchName;
        this.categoryName = categoryName;
    }

    public ASYNC_TASK_POJO(String[] selectedBranchesNames, String[] selectedCategoryNames,
                           String[] selectedStatusNames, String[] selectedCollegesNames, String[] selectedUniversitiesNames, int meritRank) {
        this.selectedBranchesNames = selectedBranchesNames;

        this.selectedCategoryNames = selectedCategoryNames;
        this.selectedStatusNames = selectedStatusNames;
        this.selectedCollegesNames = selectedCollegesNames;
        this.selectedUniversitiesNames = selectedUniversitiesNames;
        this.meritRank = meritRank;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String[] getSelectedBranchesNames() {
        return selectedBranchesNames;
    }

    public void setSelectedBranchesNames(String[] selectedBranchesNames) {
        this.selectedBranchesNames = selectedBranchesNames;
    }


    public String[] getSelectedCategoryNames() {
        return selectedCategoryNames;
    }

    public void setSelectedCategoryNames(String[] selectedCategoryNames) {
        this.selectedCategoryNames = selectedCategoryNames;
    }

    public String[] getSelectedStatusNames() {
        return selectedStatusNames;
    }

    public void setSelectedStatusNames(String[] selectedStatusNames) {
        this.selectedStatusNames = selectedStatusNames;
    }

    public String[] getSelectedCollegesNames() {
        return selectedCollegesNames;
    }

    public void setSelectedCollegesNames(String[] selectedCollegesNames) {
        this.selectedCollegesNames = selectedCollegesNames;
    }

    public String[] getSelectedUniversitiesNames() {
        return selectedUniversitiesNames;
    }

    public void setSelectedUniversitiesNames(String[] selectedUniversitiesNames) {
        this.selectedUniversitiesNames = selectedUniversitiesNames;
    }

    public int getMeritRank() {
        return meritRank;
    }

    public void setMeritRank(int meritRank) {
        this.meritRank = meritRank;
    }
}
