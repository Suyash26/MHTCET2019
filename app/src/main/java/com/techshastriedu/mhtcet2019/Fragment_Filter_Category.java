package com.techshastriedu.mhtcet2019;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhtcet2019.R;

import java.util.ArrayList;
import java.util.List;

public class Fragment_Filter_Category extends Fragment {

    FragmentActionListenerOnCategory listener;
    private Adapter_Filter_Fragment adapter;
    private List<String> filterCategories;
    private List<FILTER_CATEGORY_POJO> filterCategoryPojos;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_filter_category, container, false);
        initRecyclerViewData();
        initRecyclerView(v);
        //Toast.makeText(getActivity(), "started", Toast.LENGTH_SHORT).show();
        return v;
    }

    public void setFragmentActionListenerOnCategory(FragmentActionListenerOnCategory listener){
        this.listener = listener;
    }

    private void initRecyclerViewData() {

        filterCategoryPojos = new ArrayList<>();
        filterCategoryPojos.add( new FILTER_CATEGORY_POJO("Branch",0));
        filterCategoryPojos.add( new FILTER_CATEGORY_POJO("Seat Type",0));
        filterCategoryPojos.add( new FILTER_CATEGORY_POJO("Category List",0));
        filterCategoryPojos.add( new FILTER_CATEGORY_POJO("College Status",0));
        filterCategoryPojos.add( new FILTER_CATEGORY_POJO("Colleges",0));
        filterCategoryPojos.add( new FILTER_CATEGORY_POJO("Universities",0));


        filterCategories = new ArrayList<>();
        filterCategories.add("Branch");
        filterCategories.add("Seat Type");
        filterCategories.add("Category List");
        filterCategories.add("College Status");
        filterCategories.add("Colleges");
        filterCategories.add("Universities");

    }

    public void updateFilterCount(int position, int filterCount){

        filterCategoryPojos.get(position).setFilterCount(filterCount);
        adapter.notifyItemChanged(position);
       // Toast.makeText(getActivity(),String.valueOf(filterCategoryPojos.get(1).getFilterCount()),Toast.LENGTH_SHORT).show();
    }
    private void initRecyclerView(View view) {

        final FragmentActivity c = getActivity();
        final RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.recyclerView_filter_category);
        LinearLayoutManager layoutManager = new LinearLayoutManager(c);
        recyclerView.setLayoutManager(layoutManager);
        adapter = new Adapter_Filter_Fragment(filterCategoryPojos);
        recyclerView.setAdapter(adapter);

        adapter.setRecyclerViewActionListener(new RecyclerViewActionListener() {
            @Override
            public void onFilterCategorySelected(int position) {
                String filterName;
                switch (position){
                    case 0: filterName = getResources().getString(R.string.BranchTable); break;
                    case 1: filterName = getResources().getString(R.string.SeatType); break;
                    case 2: filterName = getResources().getString(R.string.CategoryType); break;
                    case 3: filterName = getResources().getString(R.string.CollegeStatus); break;
                    case 4: filterName = getResources().getString(R.string.Colleges); break;
                    case 5: filterName = getResources().getString(R.string.Universities); break;
                    default:filterName = getResources().getString(R.string.BranchTable); break;
                }

                listener.onCategoryTypeSelected(position, filterName);
            }
        });
    }


}
