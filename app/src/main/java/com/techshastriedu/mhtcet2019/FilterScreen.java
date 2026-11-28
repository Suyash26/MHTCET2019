package com.techshastriedu.mhtcet2019;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;

import com.example.mhtcet2019.R;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.InterstitialAd;
import com.google.android.gms.ads.MobileAds;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class FilterScreen extends AppCompatActivity implements FragmentActionListenerOnList {


    private List<Table_Branch> selectedBranches = new ArrayList<>();
    private List<Table_CategoryLevel> selectedSeatTypes = new ArrayList<>();
    private List<Table_Category_List> selectedCategories = new ArrayList<>();
    private List<Table_University> selectedUniversities = new ArrayList<>();
    private List<Table_Colleges> selectedColleges = new ArrayList<>();
    private List<Table_CollegeStatus> selectedStatus = new ArrayList<>();
    private VIEWMODELCLASS viewmodelclass;
    private Toolbar mToolbar;
    private InterstitialAd interstitialAd;

    private int branchCounter = 0, seatTypecounter = 0, categoryCounter = 0, statusCounter = 0,
            universityCounter = 0, collegeCounter = 0;
    private ArrayList<Fragment> filterFragmentList = new ArrayList<>(5);
    private HashMap<Integer, Fragment> hashMapFragment = new HashMap<Integer, Fragment>();
    private int oldFragmentId;
    private FragmentManager fragmentManager;
    private FragmentTransaction fragmentTransaction;
    private Fragment_Filter_Category fragment_filter_category;
    private Fragment_Filter_List fragment_filter_list;
    private TextView tv_no_of_filters_selected;

    private Button applyFilters, clearFilters;
    private FilterCountActionListener filterCountActionListener;

    public interface FilterCountActionListener {
        void onClickFilterCount(int filterCount);
    }

    public void setFilterCountActionListener(FilterCountActionListener filterCountActionListener) {
        this.filterCountActionListener = filterCountActionListener;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_filter_screen);

        initAdMob();
        initToolbar();
        initMemberVariables();
        buttonOnClickListeners();
        initFragment();
    }

    private void initToolbar() {
        mToolbar = findViewById(R.id.filter_screen_toolbar);
        mToolbar.setTitle("Filter Criteria...");
        mToolbar.setTitleTextColor(Color.WHITE);
        setSupportActionBar(mToolbar);
        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);
        actionBar.setHomeButtonEnabled(true);

        mToolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                interstitialAd.show();
                setResult(RESULT_CANCELED);
                finish();
            }
        });
    }

    private void initMemberVariables() {
        applyFilters = findViewById(R.id.bt_apply_filters);
        tv_no_of_filters_selected = findViewById(R.id.tv_filter_number);
        viewmodelclass = new ViewModelProvider(this).get(VIEWMODELCLASS.class);
        int count = viewmodelclass.getEntryCount(0);
        String settingFilterName = "Total Branches found:\n" + String.valueOf(count);
        tv_no_of_filters_selected.setText(settingFilterName);
        // clearFilters = findViewById(R.id.bt_clear_filters);
    }

    private void initFragment() {


        // initialize the fragments
        fragment_filter_category = new Fragment_Filter_Category();
        fragment_filter_list = new Fragment_Filter_List();

        //Invoke the interface method on Fragment_Filter_Category
        fragment_filter_category.setFragmentActionListenerOnCategory(new FragmentActionListenerOnCategory() {
            @Override
            public void onCategoryTypeSelected(int position, String filterType) {
                addFilterLists(position, filterType);
                updateFilterTotoalCount(position);
            }
        });


        fragmentManager = getSupportFragmentManager();
        fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.add(R.id.container_filter_category, fragment_filter_category);
        fragmentTransaction.add(R.id.container_filter_list, fragment_filter_list, String.valueOf(0));

        hashMapFragment.put(0, fragment_filter_list);

        fragmentTransaction.commit();
        oldFragmentId = 0;

        fragment_filter_list.setFragmentActionListenerOnList(this);
    }

    private void addFilterLists(int position, String filterType) {

      //  Toast.makeText(FilterScreen.this, String.valueOf(oldFragmentId), Toast.LENGTH_SHORT).show();

        FragmentManager fragmentManager = getSupportFragmentManager();
        Fragment oldFragment = fragmentManager.findFragmentByTag(String.valueOf(oldFragmentId));
        fragment_filter_list = new Fragment_Filter_List();


        Bundle bundle = new Bundle();
        bundle.putString(FragmentActionListenerOnCategory.KEY_SELECTED_CATEGORY_TYPE, filterType);
        bundle.putInt(FragmentActionListenerOnCategory.KEY_SELECTED_CATEGORY_TYPE_Position, position);
        fragment_filter_list.setArguments(bundle);

        fragmentTransaction = fragmentManager.beginTransaction();
        if (oldFragment != null) {
            fragmentTransaction.hide(oldFragment);
        }
        if (hashMapFragment.get(position) != null) {
            fragmentTransaction.show(hashMapFragment.get(position));
        } else {
            fragmentTransaction.add(R.id.container_filter_list, fragment_filter_list, String.valueOf(position));
            hashMapFragment.put(position, fragment_filter_list);
        }
       // fragmentTransaction.addToBackStack(null);
        fragment_filter_list.setFragmentActionListenerOnList(this); //Override methods are below
        fragmentTransaction.commit();

        oldFragmentId = position;

    }

    @Override
    public void onBranchCheckedListner(Boolean isChecked, Table_Branch tableBranch) {

        if (isChecked) {
            branchCounter += 1;
            selectedBranches.add(tableBranch);
            fragment_filter_category.updateFilterCount(0, branchCounter);
          //  Toast.makeText(FilterScreen.this, "Table Added " + tableBranch.getBranch_name() + " " + String.valueOf(branchCounter),
           //         Toast.LENGTH_SHORT).show();
        } else {
            branchCounter = branchCounter - 1;
            selectedBranches.remove(tableBranch);
            fragment_filter_category.updateFilterCount(0, branchCounter);
            //Toast.makeText(FilterScreen.this, "Table Removed " + tableBranch.getBranch_name() + " " + String.valueOf(branchCounter),
              //      Toast.LENGTH_SHORT).show();
        }

    }

    @Override
    public void onSeatTypeCheckedListner(Boolean isChecked, Table_CategoryLevel tableSeatTypes) {

        if (isChecked) {
            seatTypecounter += 1;
            selectedSeatTypes.add(tableSeatTypes);
            fragment_filter_category.updateFilterCount(1, seatTypecounter);
           // Toast.makeText(FilterScreen.this, "Table Added " + tableSeatTypes.getCategory_level() + " " + String.valueOf(seatTypecounter),
             //       Toast.LENGTH_SHORT).show();
        } else {
            seatTypecounter = seatTypecounter - 1;
            selectedSeatTypes.remove(tableSeatTypes);
            fragment_filter_category.updateFilterCount(1, seatTypecounter);
            //Toast.makeText(FilterScreen.this, "Table Removed " + tableSeatTypes.getCategory_level() + " " + String.valueOf(seatTypecounter),
               //     Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onStatusCheckedListner(Boolean isChecked, Table_CollegeStatus tableCollegeStatus) {
        if (isChecked) {
            statusCounter += 1;
            selectedStatus.add(tableCollegeStatus);
            fragment_filter_category.updateFilterCount(3, statusCounter);
            //Toast.makeText(FilterScreen.this, "Table Added " + tableCollegeStatus.getCollege_status() + " " + String.valueOf(statusCounter),
              //      Toast.LENGTH_SHORT).show();
        } else {
            statusCounter -= 1;
            selectedStatus.remove(tableCollegeStatus);
            fragment_filter_category.updateFilterCount(3, statusCounter);
            //Toast.makeText(FilterScreen.this, "Table Added " + tableCollegeStatus.getCollege_status() + " " + String.valueOf(statusCounter),
              //      Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onUniversityCheckedListner(Boolean isChecked, Table_University tableUniversity) {

        if (isChecked) {
            universityCounter += 1;
            selectedUniversities.add(tableUniversity);
            fragment_filter_category.updateFilterCount(5, universityCounter);
//            Toast.makeText(FilterScreen.this, "Table Added " + tableUniversity.getUniversity_name() + " " + String.valueOf(universityCounter),
  //                  Toast.LENGTH_SHORT).show();
        } else {
            universityCounter -= 1;
            selectedUniversities.remove(tableUniversity);
            fragment_filter_category.updateFilterCount(5, universityCounter);
    //        Toast.makeText(FilterScreen.this, "Table Added " + tableUniversity.getUniversity_name() + " " + String.valueOf(universityCounter),
      //              Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onCategoryCheckedListner(Boolean isChecked, Table_Category_List tableCategory) {
        if (isChecked) {
            categoryCounter += 1;
            selectedCategories.add(tableCategory);
            fragment_filter_category.updateFilterCount(2, categoryCounter);
            //Toast.makeText(FilterScreen.this, "Table Added " + tableCategory.getCategory_name() + " " + String.valueOf(categoryCounter),
              //      Toast.LENGTH_SHORT).show();
        } else {
            categoryCounter -= 1;
            selectedCategories.remove(tableCategory);
            fragment_filter_category.updateFilterCount(2, categoryCounter);
            //Toast.makeText(FilterScreen.this, "Table Removed " + tableCategory.getCategory_name() + " " + String.valueOf(categoryCounter),
              //      Toast.LENGTH_SHORT).show();
        }


    }

    @Override
    public void onCollegeCheckedListner(Boolean isChecked, Table_Colleges tableColleges) {

        if (isChecked) {
            collegeCounter += 1;
            selectedColleges.add(tableColleges);
            fragment_filter_category.updateFilterCount(4, collegeCounter);
            //Toast.makeText(FilterScreen.this, "Table Added " + tableColleges.getCollege_name() + " " + String.valueOf(collegeCounter),
                //    Toast.LENGTH_SHORT).show();
        } else {

            collegeCounter -= 1;
            selectedColleges.add(tableColleges);
            fragment_filter_category.updateFilterCount(4, collegeCounter);
          //  Toast.makeText(FilterScreen.this, "Table Added " + tableColleges.getCollege_name() + " " + String.valueOf(collegeCounter),
            //        Toast.LENGTH_SHORT).show();

        }

    }

    private void buttonOnClickListeners() {
        applyFilters.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent data = new Intent();
                data.putExtra(CONSTANTS.EXTRA_BRANCH_COUNT, branchCounter);
                data.putExtra(CONSTANTS.EXTRA_SEATTYPE_COUNT, seatTypecounter);
                data.putExtra(CONSTANTS.EXTRA_CATEGORY_COUNT, categoryCounter);
                data.putExtra(CONSTANTS.EXTRA_STATUS_COUNT, statusCounter);
                data.putExtra(CONSTANTS.EXTRA_COLLEGES_COUNT, collegeCounter);
                data.putExtra(CONSTANTS.EXTRA_UNIVERSITIES_COUNT, universityCounter);


                data.putParcelableArrayListExtra(CONSTANTS.EXTRA_CATEGORY, (ArrayList<? extends Parcelable>) selectedCategories);
                data.putParcelableArrayListExtra(CONSTANTS.EXTRA_SEATTYPE, (ArrayList<? extends Parcelable>) selectedSeatTypes);
                data.putParcelableArrayListExtra(CONSTANTS.EXTRA_BRANCH, (ArrayList<? extends Parcelable>) selectedBranches);
                data.putParcelableArrayListExtra(CONSTANTS.EXTRA_STATUS, (ArrayList<? extends Parcelable>) selectedStatus);
                data.putParcelableArrayListExtra(CONSTANTS.EXTRA_COLLEGES, (ArrayList<? extends Parcelable>) selectedColleges);
                data.putParcelableArrayListExtra(CONSTANTS.EXTRA_UNIVERSITIES, (ArrayList<? extends Parcelable>) selectedUniversities);

                setResult(RESULT_OK, data);
                finish();

            }
        });

    }

    private void updateFilterTotoalCount(int position) {
        viewmodelclass = new ViewModelProvider(this).get(VIEWMODELCLASS.class);

        String filterName, tableName;
        switch (position) {
            case 0:
                tableName = getResources().getString(R.string.BranchTable);
                filterName = "Branches";
                break;
            case 1:
                filterName = "Seat Types";
                tableName = getResources().getString(R.string.SeatType);
                break;
            case 2:
                tableName = getResources().getString(R.string.CategoryType);
                filterName = "Categories";
                break;
            case 3:
                tableName = getResources().getString(R.string.CollegeStatus);
                filterName = "College Status";
                break;
            case 4:
                tableName = getResources().getString(R.string.Colleges);
                filterName = "Colleges";
                break;
            case 5:
                tableName = getResources().getString(R.string.Universities);
                filterName = "Universities";
                break;
            default:
                tableName = getResources().getString(R.string.BranchTable);
                filterName = "Branches";
                break;
        }
        int countFilter = viewmodelclass.getEntryCount(position);
        String settingFilterName = "Total " + filterName + " found:\n" + String.valueOf(countFilter);
        tv_no_of_filters_selected.setText(settingFilterName);
       // Toast.makeText(FilterScreen.this,filterName,Toast.LENGTH_SHORT).show();


    }

    private void initAdMob(){
        MobileAds.initialize(this, getResources().getString(R.string.addAppId)); //App ID
        interstitialAd = new InterstitialAd(this);
        interstitialAd.setAdUnitId(getResources().getString(R.string.interstitial_filter_screen));
        AdRequest adRequest = new AdRequest.Builder().build();
        interstitialAd.loadAd(adRequest);
        interstitialAd.setAdListener(new AdListener() {

            @Override
            public void onAdClosed() {
                interstitialAd.loadAd(new AdRequest.Builder().build());
            }
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        interstitialAd.show();
    }
}
