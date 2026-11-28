package com.techshastriedu.mhtcet2019;


import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.method.ScrollingMovementMethod;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.mhtcet2019.R;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;


/**
 * A simple {@link Fragment} subclass.
 */
public class Fragment_YourScore extends Fragment {

    public static final int SELECTION_COLLEGE_REQUEST = 1;
    public static final int SELECTION_COURSES_REQUEST = 2;
    private Intent intent;

    // For extras
    public static final String EXTRA_COLLEGES_RESULT_YOURSCORE = "com.example.mhtcet2019.EXTRA_COLLEGES_RESULT_YOURSCORE";
    public static final String EXTRA_COURSES_RESULT_YOURSCORE = "com.example.mhtcet2019.EXTRA_COURSES_RESULT_YOURSCORE";
    public static final String EXTRA_SWITCH_CRITERIA = "com.example.mhtcet2019.EXTRA_SWITCH_CRITERIA";
    public static final String EXTRA_MERIT_RANK = "com.example.mhtcet2019.EXTRA_MERIT_RANK";

    private Button bSubmit;
    private TextView tvColleges, tvCourses, tvSelectedColleges, tvSelectedCourses;
    private int switchCriteria;
    List<Table_Colleges> table_colleges;
    List<Table_Branch> tableBranches;
    private TextInputLayout mRank;
    private AdView adView, adView_adaptive;
    private FrameLayout adContainer;

    public Fragment_YourScore() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_your_score, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initAdMob();
        initMembers();
        onClickListenerMethods();


    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == SELECTION_COLLEGE_REQUEST && resultCode == getActivity().RESULT_OK) {
            switchCriteria = 1;
            tvSelectedCourses.setText("");
            tvSelectedCourses.setVisibility(View.GONE);
            String selectionColleges = "";
            int counter = data.getIntExtra(Selection_College.EXTRA_COUNT, -1);
            if (counter != -1) {
                String txt_counter = counter + " colleges Selected:";
                selectionColleges += txt_counter;
            }
            table_colleges = data.getParcelableArrayListExtra(Selection_College.EXTRA_COLLEGES);

            if (table_colleges != null) {
                String collegesInfo = "";
                for (Table_Colleges current_college : table_colleges) {
                    collegesInfo += "\n" + current_college.getCollege_code() + ":\t\t" + current_college.getCollege_name();
                }
                selectionColleges += collegesInfo;

                tvSelectedColleges.setVisibility(View.VISIBLE);
                tvSelectedColleges.setMovementMethod(new ScrollingMovementMethod());
                tvSelectedColleges.setText(selectionColleges);
                //Toast.makeText(getActivity(),table_colleges.get(0).getCollege_name(),Toast.LENGTH_SHORT).show();
            }
        }

        if (requestCode == SELECTION_COURSES_REQUEST && resultCode == getActivity().RESULT_OK) {
            switchCriteria = 2;
            tvSelectedColleges.setText("");
            tvSelectedColleges.setVisibility(View.GONE);
            String selectionCourses = "";
            int counter = data.getIntExtra(Selection_Courses.EXTRA_COUNT_COURSES, -1);
            if (counter != -1) {
                String txt_counter = counter + " courses Selected:";
                selectionCourses += txt_counter;
            }
            tableBranches = data.getParcelableArrayListExtra(Selection_Courses.EXTRA_COURSES);
            if (tableBranches != null) {
                String collegesInfo = "";
                for (Table_Branch current_branch : tableBranches) {
                    collegesInfo += "\n" + current_branch.getBranch_code() + ":\t\t" + current_branch.getBranch_name();
                }
                selectionCourses += collegesInfo;

                tvSelectedCourses.setVisibility(View.VISIBLE);
                tvSelectedCourses.setMovementMethod(new ScrollingMovementMethod());
                tvSelectedCourses.setText(selectionCourses);
                //Toast.makeText(getActivity(),table_colleges.get(0).getCollege_name(),Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void initAdMob(){
        MobileAds.initialize(getActivity(), getResources().getString(R.string.addAppId)); //App ID
        adContainer = getView().findViewById(R.id.adContainer);
        adView_adaptive = new AdView(getActivity());
        adView_adaptive.setAdUnitId(getString(R.string.bannerId_frag_your_score));
        adContainer.addView(adView_adaptive);
        loadBanner();

    }

    private void initMembers(){
        bSubmit = (Button) getView().findViewById(R.id.bt_yourscore_submit);
        tvColleges = getView().findViewById(R.id.textView_yourscore_colleges);
        tvCourses = getView().findViewById(R.id.textView_yourscore_courses);
        tvSelectedColleges = getView().findViewById(R.id.textView_yourscore_selected_colleges);
        tvSelectedCourses = getView().findViewById(R.id.textView_yourscore_selected_courses);
        mRank = getView().findViewById(R.id.editText_yourscore_rank);
    }

    private void onClickListenerMethods(){

        bSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int merit_rank = -1;
                String rank = mRank.getEditText().getText().toString().trim();
                if(rank.isEmpty()){
                    mRank.setError("Field Can't be empty!");
                    return;
                }else {
                    mRank.setError(null);
                    merit_rank = Integer.parseInt(rank);
                    if(merit_rank <= 0){
                        mRank.setError("Plz enter correct rank");
                        return;
                    }else {
                        mRank.setError(null);
                    }
                }
                intent = new Intent(getActivity(), Result_YourScore.class);
                if (switchCriteria == 1) {
                    intent.putParcelableArrayListExtra(EXTRA_COLLEGES_RESULT_YOURSCORE, (ArrayList<? extends Parcelable>) table_colleges);
                }else if(switchCriteria == 2){
                    intent.putParcelableArrayListExtra(EXTRA_COURSES_RESULT_YOURSCORE, (ArrayList<? extends Parcelable>) tableBranches);
                }
                intent.putExtra(EXTRA_SWITCH_CRITERIA,switchCriteria);
                intent.putExtra(EXTRA_MERIT_RANK,merit_rank);

                startActivity(intent);

            }
        });

        tvColleges.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), Selection_College.class);
                startActivityForResult(intent, SELECTION_COLLEGE_REQUEST);

            }
        });

        tvCourses.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), Selection_Courses.class);
                startActivityForResult(intent, SELECTION_COURSES_REQUEST);
            }
        });

    }

    private void loadBanner(){
        AdRequest adRequest = new AdRequest.Builder().addTestDevice(AdRequest.DEVICE_ID_EMULATOR)
                .build();

        AdSize adSize = getAdSize();
        adView_adaptive.setAdSize(adSize);
        adView_adaptive.loadAd(adRequest);
    }
    private AdSize getAdSize(){
        Display display = getActivity().getWindowManager().getDefaultDisplay();
        DisplayMetrics outMetrics = new DisplayMetrics();
        display.getMetrics(outMetrics);

        float widthPixels = outMetrics.widthPixels;
        float density = outMetrics.density;
        int adWidth = (int) (widthPixels / density);

        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(getActivity(),adWidth);

    }
}
