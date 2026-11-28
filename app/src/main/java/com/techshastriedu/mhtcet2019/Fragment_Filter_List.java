package com.techshastriedu.mhtcet2019;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhtcet2019.R;

import java.util.ArrayList;
import java.util.List;

public class Fragment_Filter_List extends Fragment {

    private FragmentActionListenerOnList listener;

    private Adapter_All_Colleges adapter_colleges;
    private Adapter_Filter_Branch adapterBranches;
    private Adapter_Filter_SeatType adapterSeatType;
    private Adapter_Filter_Category adapterFilterCategory;
    private Adapter_Filter_Status adapterFilterStatus;
    private Adapter_Filter_Colleges adapterFilterColleges;
    private Adapter_Filter_Universities adapterFilterUniversities;


    private VIEWMODELCLASS viewModelClass;
    private ArrayList<Object> recyclerItems = new ArrayList<>();
    private String filterName;
    private int filterPosition;
    private FilterScreen filterScreen;
    private boolean isFirstTime;
    private SearchView searchView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_filter_list, container, false);

        initRecyclerView(v);
        return v;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        Bundle bundle = getArguments();
        if (bundle != null) {
            filterName = bundle.getString(FragmentActionListenerOnCategory.KEY_SELECTED_CATEGORY_TYPE, "NULL");
            filterPosition = bundle.getInt(FragmentActionListenerOnCategory.KEY_SELECTED_CATEGORY_TYPE_Position, -1);
            initRecyclerView(getView());
            isFirstTime = true;
            // Toast.makeText(getActivity(), String.valueOf(filterPosition) + ":" + filterName, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {
            //Toast.makeText(getActivity(),  + "inVisible", Toast.LENGTH_SHORT).show();
        } else {

        }
    }

    private void initRecyclerView(View view) {

        searchView = view.findViewById(R.id.filterListSearchView);

        filterScreen = new FilterScreen();
        // filterScreen.setFilterCountActionListener(this);

        final FragmentActivity c = getActivity();
        final RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.recyclerView_filter_list);
        LinearLayoutManager layoutManager = new LinearLayoutManager(c);
        recyclerView.setLayoutManager(layoutManager);

        viewModelClass = new ViewModelProvider(getActivity()).get(VIEWMODELCLASS.class);

        switch (filterPosition) {

            case 0:
                adapterBranches = new Adapter_Filter_Branch();
                recyclerView.setAdapter(adapterBranches);
                viewModelClass.getAllBranches().observe(getActivity(), new Observer<List<Table_Branch>>() {
                    @Override
                    public void onChanged(List<Table_Branch> table_branches) {
                        adapterBranches.setTableBranches(table_branches, getActivity());
                    }
                });
                adapterBranches.setOnBranchCheckBoxSelectedListener(new Adapter_Filter_Branch.OnBranchCheckBoxSelectedListener() {
                    @Override
                    public void onCheckBoxClicked(View v, Table_Branch tableBranch) {
                        listener.onBranchCheckedListner(((AppCompatCheckBox) v).isChecked(), tableBranch);
                    }
                });
                searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                    @Override
                    public boolean onQueryTextSubmit(String query) {
                        return false;
                    }

                    @Override
                    public boolean onQueryTextChange(String newText) {
                        adapterBranches.getFilter().filter(newText);
                        return false;
                    }
                });

                break;

            case 1:
                adapterSeatType = new Adapter_Filter_SeatType();
                recyclerView.setAdapter(adapterSeatType);
                viewModelClass.getAllSeatTypes().observe(getActivity(), new Observer<List<Table_CategoryLevel>>() {
                    @Override
                    public void onChanged(List<Table_CategoryLevel> table_categoryLevels) {
                        adapterSeatType.setTableSeatTypes(table_categoryLevels, getActivity());
                        adapterSeatType.notifyDataSetChanged();
                        //Toast.makeText(getActivity(), "clicked", Toast.LENGTH_SHORT).show();
                    }
                });
                adapterSeatType.setOnSeatTypeCheckBoxSelectedListener(new Adapter_Filter_SeatType.OnSeatTypeCheckBoxSelectedListener() {
                    @Override
                    public void onCheckBoxClicked(View v, Table_CategoryLevel tableSeatTypes) {
                        listener.onSeatTypeCheckedListner(((AppCompatCheckBox) v).isChecked(), tableSeatTypes);
                    }
                });
                searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                    @Override
                    public boolean onQueryTextSubmit(String query) {
                        return false;
                    }

                    @Override
                    public boolean onQueryTextChange(String newText) {
                        adapterSeatType.getFilter().filter(newText);
                        return false;
                    }
                });

                break;


            case 2:
                adapterFilterCategory = new Adapter_Filter_Category();
                recyclerView.setAdapter(adapterFilterCategory);
                viewModelClass.getAllCategories().observe(getActivity(), new Observer<List<Table_Category_List>>() {
                    @Override
                    public void onChanged(List<Table_Category_List> tableCategoryLists) {
                        adapterFilterCategory.setTable_category_lists(tableCategoryLists, getActivity());
                        adapterFilterCategory.notifyDataSetChanged();
                    }
                });
                adapterFilterCategory.setOnCategoryCheckBoxSelectedListener(new Adapter_Filter_Category.OnCategoryCheckBoxSelectedListener() {
                    @Override
                    public void onCheckBoxClicked(View v, Table_Category_List table_category_list) {
                        listener.onCategoryCheckedListner(((AppCompatCheckBox) v).isChecked(), table_category_list);
                    }
                });
                searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                    @Override
                    public boolean onQueryTextSubmit(String query) {
                        return false;
                    }

                    @Override
                    public boolean onQueryTextChange(String newText) {
                        adapterFilterCategory.getFilter().filter(newText);
                        return false;
                    }
                });
                break;

            case 3:
                adapterFilterStatus = new Adapter_Filter_Status();
                recyclerView.setAdapter(adapterFilterStatus);
                viewModelClass.getAllCollgeStatus().observe(getActivity(), new Observer<List<Table_CollegeStatus>>() {
                    @Override
                    public void onChanged(List<Table_CollegeStatus> table_collegeStatuses) {
                        adapterFilterStatus.setTable_collegeStatus(table_collegeStatuses, getActivity());
                        adapterFilterStatus.notifyDataSetChanged();
                    }
                });
                adapterFilterStatus.setOnStatusCheckBoxSelectedListener(new Adapter_Filter_Status.OnStatusCheckBoxSelectedListener() {
                    @Override
                    public void onCheckBoxClicked(View v, Table_CollegeStatus tableCollegeStatus) {
                        listener.onStatusCheckedListner(((AppCompatCheckBox) v).isChecked(), tableCollegeStatus);
                    }
                });
                searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                    @Override
                    public boolean onQueryTextSubmit(String query) {
                        return false;
                    }

                    @Override
                    public boolean onQueryTextChange(String newText) {
                        adapterFilterStatus.getFilter().filter(newText);
                        return false;
                    }
                });
                break;

            case 4:
                adapterFilterColleges = new Adapter_Filter_Colleges();
                recyclerView.setAdapter(adapterFilterColleges);
                viewModelClass.getAllColleges().observe(getActivity(), new Observer<List<Table_Colleges>>() {
                    @Override
                    public void onChanged(List<Table_Colleges> table_colleges) {
                        adapterFilterColleges.setTableColleges(table_colleges, getActivity());
                        adapterFilterColleges.notifyDataSetChanged();
                    }
                });
                adapterFilterColleges.setOnCollegeCheckBoxSelectedListener(new Adapter_Filter_Colleges.OnCollegeCheckBoxSelectedListener() {
                    @Override
                    public void onCheckBoxClicked(View v, Table_Colleges tableColleges) {
                        listener.onCollegeCheckedListner(((AppCompatCheckBox) v).isChecked(), tableColleges);
                    }
                });
                searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                    @Override
                    public boolean onQueryTextSubmit(String query) {
                        return false;
                    }

                    @Override
                    public boolean onQueryTextChange(String newText) {
                        adapterFilterColleges.getFilter().filter(newText);
                        return false;
                    }
                });
                break;


            case 5:
                adapterFilterUniversities = new Adapter_Filter_Universities();
                recyclerView.setAdapter(adapterFilterUniversities);
                viewModelClass.getAllUniversities().observe(getActivity(), new Observer<List<Table_University>>() {
                    @Override
                    public void onChanged(List<Table_University> tableUniversities) {
                        adapterFilterUniversities.setTable_University(tableUniversities, getActivity());
                        adapterFilterUniversities.notifyDataSetChanged();
                    }
                });
                adapterFilterUniversities.setOnUniversityCheckBoxSelectedListener(new Adapter_Filter_Universities.OnUniversityCheckBoxSelectedListener() {
                    @Override
                    public void onCheckBoxClicked(View v, Table_University tableUniversity) {
                        listener.onUniversityCheckedListner(((AppCompatCheckBox) v).isChecked(), tableUniversity);
                    }
                });
                searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                    @Override
                    public boolean onQueryTextSubmit(String query) {
                        return false;
                    }

                    @Override
                    public boolean onQueryTextChange(String newText) {
                        adapterFilterUniversities.getFilter().filter(newText);
                        return false;
                    }
                });
                break;

            default:
                adapterBranches = new Adapter_Filter_Branch();
                recyclerView.setAdapter(adapterBranches);
                viewModelClass.getAllBranches().observe(getActivity(), new Observer<List<Table_Branch>>() {
                    @Override
                    public void onChanged(List<Table_Branch> table_branches) {
                        adapterBranches.setTableBranches(table_branches, getActivity());
                    }
                });
                adapterBranches.setOnBranchCheckBoxSelectedListener(new Adapter_Filter_Branch.OnBranchCheckBoxSelectedListener() {
                    @Override
                    public void onCheckBoxClicked(View v, Table_Branch tableBranch) {
                        listener.onBranchCheckedListner(((AppCompatCheckBox) v).isChecked(), tableBranch);
                    }
                });
                searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                    @Override
                    public boolean onQueryTextSubmit(String query) {
                        return false;
                    }

                    @Override
                    public boolean onQueryTextChange(String newText) {
                        adapterBranches.getFilter().filter(newText);
                        return false;
                    }
                });
                break;
        }
    }


    public void setFragmentActionListenerOnList(FragmentActionListenerOnList listener) {
        this.listener = listener;
    }


    public void onClickClearFilter() {

           // adapterBranches.clearAllFiters();
            adapterSeatType.clearAllFilters();

    }
}
