package com.techshastriedu.mhtcet2019;


import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhtcet2019.R;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;


/**
 * A simple {@link Fragment} subclass.
 */
public class Fragment_CollegeWise extends Fragment {
    private TextView tv_college, tv_course, tv_category;
    private TextView tv_college_selected, tv_course_selected, tv_category_selected;
    private List<ALL_JOINT_DATA_POJO> allJoinData;
    private List<Object> recyerItems = new ArrayList<>();
    private Button btGo;

    private Table_Colleges tableCollege;
    private Table_Branch tableBranch;
    private Table_Category_List tableCategory;

    private RecyclerView mRecyclerView;
    private LinearLayoutManager layoutManager;
    private Adapter_Result_CollegeWise adapter;
    private Adapter_Result_YourScore adapterResult;
    private VIEWMODELCLASS viewmodelclass;
    private FrameLayout adContainer;
    private AdView adView_adaptive;

    private FragmentActionListenerDialog listener;

    public interface FragmentActionListenerDialog {
        void onSelectionType(int selectionType); // for ths fragment

        void onSelectionTableType(int selectionType, Object obj); // for fragment_dialog
    }

    public Fragment_CollegeWise() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_fragment__college_wise, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        tv_college = getView().findViewById(R.id.textView_collegeWise_college);
        tv_course = getView().findViewById(R.id.textView_collegeWise_course);
        tv_category = getView().findViewById(R.id.textView_collegeWise_category);
        tv_college_selected = getView().findViewById(R.id.textView_collegeWise_selected_college);
        tv_course_selected = getView().findViewById(R.id.textView_collegeWise_selected_course);
        tv_category_selected = getView().findViewById(R.id.textView_collegeWise_selected_category);
        btGo = getView().findViewById(R.id.bt_collegeWise_go);

        tv_college.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDialog(1);
            }
        });

        tv_course.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDialog(2);
            }
        });

        tv_category.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDialog(3);
            }
        });

        tv_category_selected.setVisibility(View.GONE);
        tv_course_selected.setVisibility(View.GONE);
        tv_college_selected.setVisibility(View.GONE);

        adContainer = getView().findViewById(R.id.adContainer_custom_search);

        //initRecyclerView(getView());

        btGo.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                recyerItems.clear();
                if (tableCollege != null && tableBranch != null && tableCategory != null) {
                    recyerItems.clear();
                    if (adContainer != null) {
                        adContainer.removeAllViews();
                    }
                    initRecyclerView(getView());
                } else {
                    Toast.makeText(getActivity(), "Select All Details as Above", Toast.LENGTH_SHORT).show();
                }

            }
        });
    }

    private void openDialog(int selectionType) {
        listener.onSelectionType(selectionType); // this is pass the data to Activity
    }

    public void setTextViewForSelectionType(Object object, int selectionType) {
        switch (selectionType) {
            case 1:
                tableCollege = (Table_Colleges) object;
                tv_college_selected.setVisibility(View.VISIBLE);
                tv_college_selected.setText(tableCollege.getCollege_name());
                break;

            case 2:
                tableBranch = (Table_Branch) object;
                tv_course_selected.setVisibility(View.VISIBLE);
                tv_course_selected.setText(tableBranch.getBranch_name());
                break;

            case 3:
                tableCategory = (Table_Category_List) object;
                tv_category_selected.setVisibility(View.VISIBLE);
                tv_category_selected.setText(tableCategory.getCategory_name());
                break;
        }
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            listener = (FragmentActionListenerDialog) context;
        } catch (ClassCastException e) {

        }
    }

    private void initRecyclerView(View v) {
        View view = v.findViewById(R.id.view_collegewise);
        view.setVisibility(View.VISIBLE);

        viewmodelclass = new ViewModelProvider(getActivity()).get(VIEWMODELCLASS.class);
        allJoinData = viewmodelclass.getAllJoinDataPojo(tableBranch.getBranch_name(), tableCategory.getCategory_name(),
                tableCollege.getCollege_name());
        if (allJoinData.size() == 0) {
            Toast.makeText(getActivity(), "Selected Combination of\n" + "College: " + tableCollege.getCollege_name() +
                    "\nCourse: " + tableBranch.getBranch_name() + "\nCategory: " + tableCategory.getCategory_name() +
                    "\nHas no result", Toast.LENGTH_LONG).show();
            initAdMob();
        }


        FragmentActivity c = getActivity();
        mRecyclerView = v.findViewById(R.id.recyclerView_collegewise_selection);
        mRecyclerView.setVisibility(View.VISIBLE);
        mRecyclerView.hasFixedSize();
        layoutManager = new LinearLayoutManager(c);
        mRecyclerView.setLayoutManager(layoutManager);
        recyerItems.addAll(0, allJoinData);
        adapterResult = new Adapter_Result_YourScore(recyerItems);
        mRecyclerView.setAdapter(adapterResult);

    }

    private void initAdMob() {
        MobileAds.initialize(getActivity(), getResources().getString(R.string.addAppId)); //App ID
        adView_adaptive = new AdView(getActivity());
        adView_adaptive.setAdUnitId(getString(R.string.bannerId_frag_custom_search));
        adContainer.addView(adView_adaptive);
        loadBanner();
    }


    private void loadBanner() {
        AdRequest adRequest = new AdRequest.Builder().addTestDevice(AdRequest.DEVICE_ID_EMULATOR)
                .build();

        //AdSize adSize = getAdSize();
        AdSize adSize = new AdSize(200, 200);
        adView_adaptive.setAdSize(adSize);
        adView_adaptive.loadAd(adRequest);
    }

    private AdSize getAdSize() {
        Display display = getActivity().getWindowManager().getDefaultDisplay();
        DisplayMetrics outMetrics = new DisplayMetrics();
        display.getMetrics(outMetrics);

        float widthPixels = outMetrics.widthPixels;
        float density = outMetrics.density;
        int adWidth = (int) (widthPixels / density);

        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(getActivity(), adWidth);

    }
}
