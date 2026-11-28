package com.techshastriedu.mhtcet2019;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhtcet2019.R;

import java.util.ArrayList;
import java.util.List;

public class Adapter_Simple_Selection extends RecyclerView.Adapter<Adapter_Simple_Selection.VH_Simple_Selection> implements Filterable {

    private List<Object> objectList;
    private List<Object> objectListFull2;
    private List<Table_Colleges> tableColleges;

    //private List<Object> objectListFull2 = new ArrayList<>();
    private int selectionType;
    private Context context;
    private int selectedPosition = -1;

    private OnItemClickSimpleSelectionListener listener;

    public interface OnItemClickSimpleSelectionListener {
        void onClickSimpleSelection(Object obj);
    }

    public void setOnItemClickSimpleSelectionListener(OnItemClickSimpleSelectionListener listener) {
        this.listener = listener;
    }

    public void setListItems(List<Table_Colleges> tableColleges, int selectionType) {
        //  this.tableColleges = tableColleges;
        // this.selectionType = selectionType;
        //objectListFull2 = new ArrayList<>(tableColleges);
    }

    public Adapter_Simple_Selection(List<Object> objectList, int selectionType, Context context) {
        this.context = context;
        this.objectList = objectList;
        //objectListFull2.addAll(objectList);
        objectListFull2 = new ArrayList<>(objectList);
        // Collections.addAll(objectList,objectListFull2);
        this.selectionType = selectionType;
    }

    @NonNull
    @Override
    public Adapter_Simple_Selection.VH_Simple_Selection onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_recycler_simple_selection, parent, false);
        return new Adapter_Simple_Selection.VH_Simple_Selection(itemView, objectList, listener);
    }

    @Override
    public void onBindViewHolder(@NonNull Adapter_Simple_Selection.VH_Simple_Selection holder, final int position) {

        if (selectedPosition == position) {
            holder.tv_simple_selection.setBackgroundColor(Color.parseColor("#d3d3d3"));
        } else {
            holder.tv_simple_selection.setBackgroundColor(Color.parseColor("#ffffff"));
        }
        Object obj = objectList.get(position);
        switch (selectionType) {
            case 1:
                Table_Colleges tableCollege = (Table_Colleges) obj;
                holder.tv_simple_selection.setText(tableCollege.getCollege_name());
                break;
            case 2:
                Table_Branch tableBranch = (Table_Branch) obj;
                holder.tv_simple_selection.setText(tableBranch.getBranch_name());
                break;
            case 3:
                Table_Category_List tableCategory = (Table_Category_List) obj;
                holder.tv_simple_selection.setText(tableCategory.getCategory_name());
                break;

        }

    }

    private void setBackgroundColor(Adapter_Simple_Selection.VH_Simple_Selection holder, int position) {

    }

    @Override
    public int getItemCount() {
        return objectList.size();
    }


    public class VH_Simple_Selection extends RecyclerView.ViewHolder {
        private TextView tv_simple_selection;
        private LinearLayout ll_simple_selection;

        public VH_Simple_Selection(@NonNull View itemView, final List<Object> objectList, final OnItemClickSimpleSelectionListener listener) {
            super(itemView);
            tv_simple_selection = itemView.findViewById(R.id.tv_simple_selection);
            ll_simple_selection = itemView.findViewById(R.id.LL_simple_selection);


            tv_simple_selection.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    int position = getAdapterPosition();
                    if (listener != null) {
                        if (position != RecyclerView.NO_POSITION) {

                            selectedPosition = position;
                            notifyDataSetChanged();

                            listener.onClickSimpleSelection(objectList.get(position));
                        }
                    }

                }
            });
        }
    }


    @Override
    public Filter getFilter() {
        return SimpleSelectionFilter;
    }

    private Filter SimpleSelectionFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Object> filterObjects = new ArrayList<>();

            if (constraint == null || constraint.length() == 0) {
                filterObjects.addAll(objectListFull2);
            } else {
                String filterPatterns = constraint.toString().toLowerCase().trim();

                for (Object object : objectListFull2) {
                    // need to write code
                    switch (selectionType) {
                        case 1:
                            Table_Colleges tableCollege = (Table_Colleges) object;
                            if (tableCollege.getCollege_name().toLowerCase().contains(filterPatterns)) {
                                filterObjects.add(object);
                            }
                            break;

                        case 2:
                            Table_Branch tableBranch = (Table_Branch) object;
                            if (tableBranch.getBranch_name().toLowerCase().contains(filterPatterns) ||
                                    String.valueOf(tableBranch.getBranch_code()).toLowerCase().contains(filterPatterns)) {
                                filterObjects.add(object);
                            }
                            break;
                        case 3:
                            Table_Category_List tableCategory = (Table_Category_List) object;
                            if (tableCategory.getCategory_name().toLowerCase().contains(filterPatterns)) {
                                filterObjects.add(object);
                            }
                            break;

                    }

                }
            }

            FilterResults results = new FilterResults();
            results.values = filterObjects;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            objectList.clear();
            objectList.addAll((List) results.values);
            notifyDataSetChanged();
        }
    };
}
