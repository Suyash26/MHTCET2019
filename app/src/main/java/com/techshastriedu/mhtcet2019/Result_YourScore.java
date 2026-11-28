package com.techshastriedu.mhtcet2019;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhtcet2019.R;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.InterstitialAd;
import com.google.android.gms.ads.MobileAds;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class Result_YourScore extends AppCompatActivity {

    public static final int ITEMS_PER_ADD = 6;


    private List<Table_Branch> selectedBranchesList = new ArrayList<>();
    private List<Table_CategoryLevel> selectedSeatTypesList = new ArrayList<>();
    private List<Table_Category_List> selectedCategoriesList = new ArrayList<>();
    private List<Table_CollegeStatus> selectedStatusList = new ArrayList<>();
    private List<Table_Colleges> selectedCollegesList = new ArrayList<>();
    private List<Table_University> selectedUniversitiesList = new ArrayList<>();
    private TextInputEditText mRank;
    private AppCompatSpinner spinner;
    private InterstitialAd interstitialAd;
    private AdView adView;

    private int branchCounter, seatTypecounter, categoryCounter, statusCounter, collegeCounter, universityCounter;

    private String[] selectedBranchesNames, selectedSeatTypeNames, selectedCategoryNames, selectedStatusNames, selectedCollegesNames, selectedUniversitiesNames;

    private List<Table_Colleges> table_colleges;
    private List<Table_Branch> table_branches;
    private List<Dao_CutOff.AllJoinData> allJoinData;
    private List<ALL_JOINT_DATA_POJO> allJoinDatapojo;
    private Toolbar mToolbar;
    private List<Object> recyclerItems = new ArrayList<>();
    private RecyclerView recyclerView;
    private RecyclerView.LayoutManager mLayoutManager;
    private VIEWMODELCLASS viewModelClass;
    private Adapter_Result_YourScore adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result__your_score);

        initAdMob();


        initToolbar();

        Intent intent = getIntent();
        int switchCriteria = intent.getIntExtra(Fragment_YourScore.EXTRA_SWITCH_CRITERIA, -1);
        if (switchCriteria == 1) {
            table_colleges = intent.getParcelableArrayListExtra(Fragment_YourScore.EXTRA_COLLEGES_RESULT_YOURSCORE);
        } else if (switchCriteria == 2) {
            table_branches = intent.getParcelableArrayListExtra(Fragment_YourScore.EXTRA_COURSES_RESULT_YOURSCORE);
        }
        if (table_colleges != null) {
            selectedBranchesList.clear();
            selectedCollegesList.addAll(table_colleges);
        }
        if (table_branches != null) {
            selectedCollegesList.clear();
            selectedBranchesList.addAll(table_branches);
        }
        int meritRank = intent.getIntExtra(Fragment_YourScore.EXTRA_MERIT_RANK, -1);
        if (meritRank > 0) {
            mRank.setText(String.valueOf(meritRank));
            mRank.setImeOptions(EditorInfo.IME_ACTION_DONE);
        }
        viewModelClass = new ViewModelProvider(this).get(VIEWMODELCLASS.class);
        populateSpinner();
        if (switchCriteria != -1) {
            selectedCategoriesList.add(viewModelClass.getAllCategoriesList().get(13));
        }

        //recyclerItems.clear();

        settingAllJoinDataFilters();

        initRecyclerView();
        onClickListeners();
    }

    private void initToolbar() {
        mRank = findViewById(R.id.editText_result_yourscore_rank);
        mToolbar = findViewById(R.id.toolbar_result_yourscore);
        spinner = findViewById(R.id.result_your_score_spinner);
        mToolbar.setTitle("List of Colleges...");
        mToolbar.setTitleTextColor(Color.WHITE);
        setSupportActionBar(mToolbar);
        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);
        actionBar.setHomeButtonEnabled(true);
        mToolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                interstitialAd.show();
                finish();
            }
        });
    }

    private void populateSpinner() {

        List<Table_Category_List> categoryLists;
        categoryLists = viewModelClass.getAllCategoriesList();

        ArrayAdapter<Table_Category_List> adapter_spinner = new ArrayAdapter<Table_Category_List>(this,
                R.layout.support_simple_spinner_dropdown_item, categoryLists);
        adapter_spinner.setDropDownViewResource(R.layout.support_simple_spinner_dropdown_item);
        spinner.setAdapter(adapter_spinner);
        spinner.setSelection(13);

    }

    private void initRecyclerView() {
        recyclerView = findViewById(R.id.recyclerView_Result_YourScore);
        recyclerView.setHasFixedSize(true);
        mLayoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(mLayoutManager);
        recyclerView.addItemDecoration(new DividerItemDecoration(recyclerView.getContext(), DividerItemDecoration.VERTICAL));

        //Toast.makeText(Result_YourScore.this,allJoinDatapojo.get(0).getColName(),Toast.LENGTH_SHORT).show();
        recyclerItems.addAll(0, allJoinDatapojo);
        // getBannerAdd();
        //loadBannerAd();
        adapter = new Adapter_Result_YourScore(recyclerItems);

        recyclerView.setAdapter(adapter);


    }

    private void onClickListeners() {

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Table_Category_List tableCategory = (Table_Category_List) parent.getSelectedItem();
                selectedCategoriesList.clear();
                selectedCategoriesList.add(tableCategory);
                settingAllJoinDataFilters();
                initRecyclerView();

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                spinner.setSelection(13);
            }
        });

        mRank.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {


                settingAllJoinDataFilters();
                initRecyclerView();
            }
        });
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_result_your_score, menu);

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.item_filter:
                Intent intent = new Intent(Result_YourScore.this, FilterScreen.class);
                startActivityForResult(intent, CONSTANTS.RESULT_YOURSCORE_FILTER_REQUEST);
                return true;
            case R.id.item_search_result_yourscore:
                SearchView searchView = (SearchView) item.getActionView();
                searchView.setImeOptions(EditorInfo.IME_ACTION_DONE);
                searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                    @Override
                    public boolean onQueryTextSubmit(String query) {
                        return false;
                    }

                    @Override
                    public boolean onQueryTextChange(String newText) {
                        adapter.getFilter().filter(newText);
                        return false;
                    }
                });


            default:
                return super.onOptionsItemSelected(item);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == CONSTANTS.RESULT_YOURSCORE_FILTER_REQUEST && resultCode == RESULT_OK) {

            recyclerItems.clear();

            selectedBranchesList = data.getParcelableArrayListExtra(CONSTANTS.EXTRA_BRANCH);
            selectedCategoriesList = data.getParcelableArrayListExtra(CONSTANTS.EXTRA_CATEGORY);
            selectedSeatTypesList = data.getParcelableArrayListExtra(CONSTANTS.EXTRA_SEATTYPE);
            selectedStatusList = data.getParcelableArrayListExtra(CONSTANTS.EXTRA_STATUS);
            selectedCollegesList = data.getParcelableArrayListExtra(CONSTANTS.EXTRA_COLLEGES);
            selectedUniversitiesList = data.getParcelableArrayListExtra(CONSTANTS.EXTRA_UNIVERSITIES);

            branchCounter = data.getIntExtra(CONSTANTS.EXTRA_BRANCH_COUNT, -1);
            categoryCounter = data.getIntExtra(CONSTANTS.EXTRA_CATEGORY_COUNT, -1);
            seatTypecounter = data.getIntExtra(CONSTANTS.EXTRA_SEATTYPE_COUNT, -1);
            statusCounter = data.getIntExtra(CONSTANTS.EXTRA_STATUS_COUNT, -1);
            collegeCounter = data.getIntExtra(CONSTANTS.EXTRA_COLLEGES_COUNT, -1);
            universityCounter = data.getIntExtra(CONSTANTS.EXTRA_UNIVERSITIES_COUNT, -1);
            spinner.setVisibility(View.INVISIBLE);


            settingAllJoinDataFilters();

            //  Toast.makeText(Result_YourScore.this,"ObtainedData"+allJoinData.get(0).getColName(),Toast.LENGTH_SHORT).show();
            initRecyclerView();
        }
    }

    private void settingAllJoinDataFilters() {

        recyclerItems.clear();

        viewModelClass = new ViewModelProvider(this).get(VIEWMODELCLASS.class);
        if (selectedBranchesList.size() == 0) {
            selectedBranchesList = viewModelClass.getAllBranchList();
        }
        selectedBranchesNames = new String[selectedBranchesList.size()];
        for (int i = 0; i < selectedBranchesList.size(); i++) {
            selectedBranchesNames[i] = selectedBranchesList.get(i).getBranch_name();
        }
        if (selectedCategoriesList.size() == 0) {
            selectedCategoriesList = viewModelClass.getAllCategoriesList();
        }
        selectedCategoryNames = new String[selectedCategoriesList.size()];
        for (int i = 0; i < selectedCategoriesList.size(); i++) {
            selectedCategoryNames[i] = selectedCategoriesList.get(i).getCategory_name();
        }

        if (selectedStatusList.size() == 0) {
            selectedSeatTypesList = viewModelClass.getAllSeatTypeList();
        }
        selectedSeatTypeNames = new String[selectedSeatTypesList.size()];
        for (int i = 0; i < selectedSeatTypesList.size(); i++) {
            selectedSeatTypeNames[i] = selectedSeatTypesList.get(i).getCategory_level();
        }

        if (selectedStatusList.size() == 0) {
            selectedStatusList = viewModelClass.getAllStatusList();
        }
        selectedStatusNames = new String[selectedStatusList.size()];
        for (int i = 0; i < selectedStatusList.size(); i++) {
            selectedStatusNames[i] = selectedStatusList.get(i).getCollege_status();
        }

        if (selectedCollegesList.size() == 0) {
            selectedCollegesList = viewModelClass.getAllCollegesList();
        }
        selectedCollegesNames = new String[selectedCollegesList.size()];
        for (int i = 0; i < selectedCollegesList.size(); i++) {
            selectedCollegesNames[i] = selectedCollegesList.get(i).getCollege_name();
        }

        if (selectedUniversitiesList.size() == 0) {
            selectedUniversitiesList = viewModelClass.getAllUniversityList();
        }
        selectedUniversitiesNames = new String[selectedUniversitiesList.size()];
        for (int i = 0; i < selectedUniversitiesList.size(); i++) {
            selectedUniversitiesNames[i] = selectedUniversitiesList.get(i).getUniversity_name();
        }

        String mRankText = mRank.getText().toString().trim();
        int meritRank;
        if (mRankText == null || mRankText == "") {
            meritRank = 0;
        } else {
            try {
                meritRank = Integer.parseInt(mRankText);
            } catch (Exception e) {
                mRank.setText("0");
                meritRank = 0;
            }
        }
        if (meritRank <= 0) {
            meritRank = 0;
        }
        //    Toast.makeText(Result_YourScore.this,String.valueOf(meritRank),Toast.LENGTH_SHORT).show();


        allJoinDatapojo = viewModelClass.getAllJoinData(selectedBranchesNames, selectedCategoryNames
                , selectedStatusNames, selectedCollegesNames, selectedUniversitiesNames, meritRank);
    }

    @Override
    protected void onPause() {
        super.onPause();
        selectedCollegesList.clear();
        selectedBranchesList.clear();
        selectedUniversitiesList.clear();
        selectedStatusList.clear();
        selectedSeatTypesList.clear();
        selectedCategoriesList.clear();
    }

    private void initAdMob() {

        MobileAds.initialize(this, getResources().getString(R.string.addAppId)); //App ID
        adView = findViewById(R.id.adView_result_your_score);
        AdRequest adRequest_banner = new AdRequest.Builder()
                .addTestDevice(AdRequest.DEVICE_ID_EMULATOR)
                .build();
        adView.loadAd(adRequest_banner);


        interstitialAd = new InterstitialAd(this);
        interstitialAd.setAdUnitId(getResources().getString(R.string.interstitial_result_your_score));
        AdRequest adRequest = new AdRequest.Builder().build();
        interstitialAd.loadAd(adRequest);
        interstitialAd.setAdListener(new AdListener() {

            @Override
            public void onAdClosed() {
                interstitialAd.loadAd(new AdRequest.Builder().build());
            }
        });
    }

    private void getBannerAdd() {
        for (int i = 0; i < recyclerItems.size(); i = i + ITEMS_PER_ADD) {
            final AdView adView = new AdView(Result_YourScore.this);
            adView.setAdSize(AdSize.BANNER);
            adView.setAdUnitId(getResources().getString(R.string.bannerId_result_your_score)); // or BANNER_AAP_ID

            recyclerItems.add(i, adView);
        }
    }

    private void loadBannerAd() {
        for (int i = 0; i < recyclerItems.size(); i++) {
            Object item = recyclerItems.get(i);
            if (item instanceof AdView) {
                final AdView adView = (AdView) item;
                adView.loadAd(new AdRequest.Builder().build());
            }
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        interstitialAd.show();
    }


}
