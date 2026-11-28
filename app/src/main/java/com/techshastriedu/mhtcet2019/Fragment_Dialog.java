package com.techshastriedu.mhtcet2019;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhtcet2019.R;

import java.util.ArrayList;
import java.util.List;

public class Fragment_Dialog extends AppCompatDialogFragment {

    public static final String EXTRA_SELECTION_TYPE = "com.example.mhtcet2019.EXTRA_SELECTION_TYPE";
    private int selectionType;
    private List<Table_Branch> tableBranches = new ArrayList<>();
    private List<Table_Colleges> tableColleges = new ArrayList<>();
    private List<Table_Category_List> tableCategoryLists = new ArrayList<>();
    private List<Object> objectList = new ArrayList<>();
    private AlertDialog.Builder builder;

    private VIEWMODELCLASS viewmodelclass;
    private SearchView searchView;
    private Adapter_Simple_Selection adapter;
    private Fragment_CollegeWise.FragmentActionListenerDialog listenerDialog;



    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        builder = new AlertDialog.Builder(getActivity());
        viewmodelclass = new ViewModelProvider(getActivity()).get(VIEWMODELCLASS.class);

        Bundle bundle = getArguments();
        if(bundle != null){
            selectionType = bundle.getInt(EXTRA_SELECTION_TYPE);
        }
        LayoutInflater inflater = getActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.layout_dialog,null);
        searchView = view.findViewById(R.id.searchView_simple_selection);
        String dialogBoxTitle = getDialogBoxTitle(selectionType);
        initRecyclerView(view);


        builder.setView(view)
        .setTitle("Select "+ dialogBoxTitle)
        .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {

            }
        });



        return builder.create();
    }

    private String getDialogBoxTitle(int selectionType){
        String dialogBoxTitle = "";
        switch (selectionType){
            case 1:
                dialogBoxTitle = "a College";
                tableColleges = viewmodelclass.getAllCollegesList();
                objectList.clear();
                objectList.addAll(tableColleges);
                break;
            case 2:
                dialogBoxTitle = "a Course";
                tableBranches = viewmodelclass.getAllBranchList();
                objectList.clear();
                objectList.addAll(tableBranches);
                break;
            case 3:
                dialogBoxTitle = "a Category";
                tableCategoryLists = viewmodelclass.getAllCategoriesList();
                objectList.clear();
                objectList.addAll(tableCategoryLists);
                break;
        }
        return dialogBoxTitle;
    }

    private void initRecyclerView(View view){
        FragmentActivity c = getActivity();
        RecyclerView mRecyclerView = view.findViewById(R.id.recyclerView_simple_selection);
        LinearLayoutManager layoutManager = new LinearLayoutManager(c);
        mRecyclerView.setLayoutManager(layoutManager);
        adapter = new Adapter_Simple_Selection(objectList,selectionType,getContext());
        mRecyclerView.setAdapter(adapter);
        adapter.setListItems(tableColleges,selectionType);

        adapter.setOnItemClickSimpleSelectionListener(new Adapter_Simple_Selection.OnItemClickSimpleSelectionListener() {
            @Override
            public void onClickSimpleSelection(Object obj) {

                listenerDialog.onSelectionTableType(selectionType,obj);
            }
        });

        onClickListeners();
    }

    private void onClickListeners(){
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
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            listenerDialog  = (Fragment_CollegeWise.FragmentActionListenerDialog) context;
        }catch (ClassCastException e){

        }
    }
}
