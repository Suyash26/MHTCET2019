package com.techshastriedu.mhtcet2019;

import android.graphics.Color;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.example.mhtcet2019.R;
import com.google.android.material.tabs.TabLayout;

public class MainActivity extends AppCompatActivity implements Fragment_CollegeWise.FragmentActionListenerDialog {

    private Toolbar toolbar;
    private ViewPager viewPager;
    private TabLayout tabLayout;
    private Table_Category_List tableCategory;
    private Table_Branch tableBranch;
    private Table_Colleges tableCollege;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        init();
        setUpViewPager(viewPager);
        tabLayout.setupWithViewPager(viewPager);


    }


    private void init() {
        toolbar = findViewById(R.id.myToolbar);
        viewPager = findViewById(R.id.myViewPager);
        tabLayout = findViewById(R.id.tabLayout);
        toolbar.setTitleTextColor(Color.WHITE);
        setSupportActionBar(toolbar);

    }

    private void setUpViewPager(ViewPager viewPager) {
        ViewPagerAdapter viewPagerAdapter = new ViewPagerAdapter(getSupportFragmentManager());
        viewPagerAdapter.addFragment(new Fragment_YourScore(), "Your Score");
        viewPagerAdapter.addFragment(new Fragment_CollegeWise(), "Custom Search");
        viewPagerAdapter.addFragment(new Fragment_CourseWise(), "Search Guide");
        viewPager.setAdapter(viewPagerAdapter);

    }

    private void openDialog(int selectionType) {

       // Toast.makeText(MainActivity.this, "Hello"+String.valueOf(selectionType), Toast.LENGTH_SHORT).show();
        Fragment_Dialog fragmentDialog = new Fragment_Dialog();
        Bundle bundle = new Bundle();
        bundle.putInt(Fragment_Dialog.EXTRA_SELECTION_TYPE, selectionType);
        fragmentDialog.setArguments(bundle);
        fragmentDialog.show(getSupportFragmentManager(),"Fragment Dialog");

    }


    @Override
    public void onSelectionType(int selectionType) {
        // this is coming from Fragment_CollegeWise.java
        openDialog(selectionType);
    }

    @Override
    public void onSelectionTableType(int selectionType, Object obj) { // for fragment dialog

        Fragment page = getSupportFragmentManager().findFragmentByTag("android:switcher:" + R.id.myViewPager+":" + viewPager.getCurrentItem());
        if(page instanceof Fragment_CollegeWise){
            ((Fragment_CollegeWise) page).setTextViewForSelectionType(obj,selectionType);
        }

        switch (selectionType){


            case 1:
                tableCollege = (Table_Colleges) obj;

                break;

        }
    }
}
