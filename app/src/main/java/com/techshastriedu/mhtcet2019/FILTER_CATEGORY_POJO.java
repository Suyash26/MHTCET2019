package com.techshastriedu.mhtcet2019;

public class FILTER_CATEGORY_POJO {

    String filterCategory;
    int filterCount;

    public FILTER_CATEGORY_POJO(String filterCategory, int filterCount) {
        this.filterCategory = filterCategory;
        this.filterCount = filterCount;
    }

    public String getFilterCategory() {
        return filterCategory;
    }

    public void setFilterCategory(String filterCategory) {
        this.filterCategory = filterCategory;
    }

    public int getFilterCount() {
        return filterCount;
    }

    public void setFilterCount(int filterCount) {
        this.filterCount = filterCount;
    }
}
