package com.techshastriedu.mhtcet2019;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhtcet2019.R;

import java.util.ArrayList;
import java.util.List;

public class Adapter_Filter_Category extends RecyclerView.Adapter<Adapter_Filter_Category.VH_Category> implements Filterable {

    List<Table_Category_List> tableCategoryLists = new ArrayList<>();
    List<Table_Category_List> tableCategoryListsFull;
    private OnCategoryCheckBoxSelectedListener listener;
    private Context context;

    interface  OnCategoryCheckBoxSelectedListener {
        void onCheckBoxClicked(View v, Table_Category_List table_category_list);
    }

    public void setOnCategoryCheckBoxSelectedListener(OnCategoryCheckBoxSelectedListener listener){
        this.listener = listener;
    }

    public void setTable_category_lists(List<Table_Category_List> tableCategoryLists,Context context){
        this.context = context;
        this.tableCategoryLists = tableCategoryLists;
        tableCategoryListsFull = new ArrayList<>(tableCategoryLists);
    }

    @NonNull
    @Override
    public VH_Category onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_recycler_category, parent, false);

        return new VH_Category(itemView,tableCategoryLists,listener);
    }

    @Override
    public void onBindViewHolder(@NonNull VH_Category holder, int position) {

        holder.categoryName.setText(tableCategoryLists.get(position).getCategory_name());
        holder.checkBox.setChecked(tableCategoryLists.get(position).isChecked());

    }

    @Override
    public int getItemCount() {
        return tableCategoryLists.size();
    }

    public static class VH_Category extends RecyclerView.ViewHolder {

        private TextView categoryName;
        private AppCompatCheckBox checkBox;

        public VH_Category(View itemView, final List<Table_Category_List> tableCategoryLists, final OnCategoryCheckBoxSelectedListener listener) {
            super(itemView);
            categoryName = itemView.findViewById(R.id.textView_categoryName);
            checkBox = itemView.findViewById(R.id.checkbox_category);

            checkBox.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(listener != null){
                        int position = getAdapterPosition();
                        if(position != RecyclerView.NO_POSITION){
                            tableCategoryLists.get(position).setChecked(!tableCategoryLists.get(position).isChecked());
                            listener.onCheckBoxClicked(v,tableCategoryLists.get(position));
                        }
                    }
                }
            });
        }
    }

    @Override
    public Filter getFilter() {
        return categoryFilter;

    }

    private Filter categoryFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Table_Category_List> filterCategory = new ArrayList<>();

            if(constraint == null || constraint.length() == 0){
                filterCategory.addAll(tableCategoryListsFull);
            }else {
                String filterPatterns = constraint.toString().toLowerCase().trim();
                for(Table_Category_List category: tableCategoryListsFull ){
                    if(category.getCategory_name().toLowerCase().contains(filterPatterns)){
                        filterCategory.add(category);
                    }
                }
            }

            FilterResults results = new FilterResults();
            results.values = filterCategory;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {

            tableCategoryLists.clear();
            tableCategoryLists.addAll((List)results.values);
            notifyDataSetChanged();
        }
    };

}
