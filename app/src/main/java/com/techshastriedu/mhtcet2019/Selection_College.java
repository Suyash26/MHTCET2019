package com.techshastriedu.mhtcet2019;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.EditorInfo;

import com.example.mhtcet2019.R;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class Selection_College extends AppCompatActivity {


    public static final int ITEMS_PER_ADD = 10;
    //For Intent
    public static final String EXTRA_COUNT = "com.example.mhtcet2019.EXTRA_COUNT";
    public static final String EXTRA_COLLEGES = "com.example.mhtcet2019.EXTRA_COLLEGES";

    private RecyclerView recyclerView;
    List<Table_Colleges> selected_colleges = new ArrayList<>();
    private List<Object> recyclerItems = new ArrayList<>();
    private RecyclerView.LayoutManager mLayoutManager;
    private VIEWMODELCLASS viewModelClass;
    private Adapter_All_Colleges adapter;
    private int counter;
    private boolean isAllChecked;
    private FloatingActionButton fab;

    public static boolean isCheckedAll;
    private AdView adView;


    Toolbar mToolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_selection__college);
        MobileAds.initialize(this, getResources().getString(R.string.addAppId)); //App ID
        initAdMob();
        recyclerItems.clear();
        initToolbar();
        initRecyclerView();
        onClickListeners();
    }

    private void initToolbar() {
        mToolbar = findViewById(R.id.toolbar_selection_college);
        mToolbar.setTitle("Choose Colleges...");
        mToolbar.setTitleTextColor(Color.WHITE);
        setSupportActionBar(mToolbar);
        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(true);
        actionBar.setHomeButtonEnabled(true);
        fab = findViewById(R.id.FAB_Selection_Colleges);
    }

    public void initRecyclerView() {

        recyclerView = findViewById(R.id.recyclerView_Colleges);
        recyclerView.setHasFixedSize(true);
        mLayoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(mLayoutManager);
        adapter = new Adapter_All_Colleges();
        recyclerView.setAdapter(adapter);

        viewModelClass = new ViewModelProvider(this).get(VIEWMODELCLASS.class);
        viewModelClass.getAllColleges().observe(this, new Observer<List<Table_Colleges>>() {
            @Override
            public void onChanged(List<Table_Colleges> table_colleges) {

                recyclerItems.addAll(0, table_colleges);
              //  getBannerAdd();
            //    loadBannerAd();

                adapter.setItems(recyclerItems, Selection_College.this);
                adapter.notifyDataSetChanged();
            }



        });

        adapter.setOnItemClickListener(new Adapter_All_Colleges.onItemClickListener() {
            @Override
            public void onCheckClicked(View v, Table_Colleges currentCollege) {
                if (((AppCompatCheckBox) v).isChecked()) {
                    counter = counter + 1;
                    updateCounter(counter);
                    selected_colleges.add(currentCollege);
                    //Toast.makeText(Selection_College.this, currentCollege.getCollege_name(), Toast.LENGTH_SHORT).show();
                } else {
                    counter = counter - 1;
                    updateCounter(counter);
                    selected_colleges.remove(currentCollege);
                   // Toast.makeText(Selection_College.this, currentCollege.getCollege_name(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCheckAllClicked(int collegeSize) {
                // Selection_College.isCheckedAll = isCheckeAll;
                mToolbar.setSubtitle(collegeSize + " colleges selected");
                counter = collegeSize;

            }
        });


    }

    private void updateCounter(int counter) {
        mToolbar.setSubtitle(counter + " colleges selected");
    }

    private void onClickListeners() {
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent data = new Intent();
                data.putExtra(EXTRA_COUNT, counter);
                data.putParcelableArrayListExtra(EXTRA_COLLEGES, (ArrayList<? extends Parcelable>) selected_colleges);
                setResult(RESULT_OK, data);
                finish();
            }
        });

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_selection_and_search, menu);
        MenuItem searchItem = menu.findItem(R.id.item_search);
        SearchView searchView = (SearchView) searchItem.getActionView();
        searchView.setImeOptions(EditorInfo.IME_ACTION_DONE);
        //searchView can be used as editText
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

      //  MenuItem selectAll = menu.findItem(R.id.item_select_all);

        return true;
    }

    private void initAdMob(){

        adView = findViewById(R.id.adView_selection_college);
        AdRequest adRequest_banner = new AdRequest.Builder()
                .addTestDevice(AdRequest.DEVICE_ID_EMULATOR)
                .build();
        adView.loadAd(adRequest_banner);
    }

    // Trailing code is used when we need to add ads in recyclerView
    private void getBannerAdd(){
        for(int i = 0; i< recyclerItems.size();i=i+ITEMS_PER_ADD){
            final AdView adView = new AdView(Selection_College.this);
            adView.setAdSize(AdSize.BANNER);
            adView.setAdUnitId(getResources().getString(R.string.bannerId_selection_colleges)); // or BANNER_AAP_ID

            recyclerItems.add(i,adView);
        }
    }

    private void loadBannerAd(){
        for (int i = 0; i < recyclerItems.size(); i++) {
            Object item = recyclerItems.get(i);
            if (item instanceof AdView) {
                final AdView adView = (AdView) item;
                adView.loadAd(new AdRequest.Builder().build());
            }
        }
    }
}
