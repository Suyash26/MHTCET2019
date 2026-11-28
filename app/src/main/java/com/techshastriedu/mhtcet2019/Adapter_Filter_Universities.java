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

public class Adapter_Filter_Universities extends RecyclerView.Adapter<Adapter_Filter_Universities.VH_Universities> implements Filterable {
    List<Table_University> tableUniversities = new ArrayList<>();
    List<Table_University> tableUniversitiesFull;
    private OnUniversityCheckBoxSelectedListener listener;
    private Context context;

    interface  OnUniversityCheckBoxSelectedListener {
        void onCheckBoxClicked(View v, Table_University tableUniversity);
    }

    public void setOnUniversityCheckBoxSelectedListener(OnUniversityCheckBoxSelectedListener listener){
        this.listener = listener;
    }

    public void setTable_University(List<Table_University>tableUniversities,Context context){
        this.context = context;
        this.tableUniversities = tableUniversities;
        tableUniversitiesFull = new ArrayList<>(tableUniversities);
    }

    @NonNull
    @Override
    public Adapter_Filter_Universities.VH_Universities onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_recycler_university, parent, false);
        return new VH_Universities(itemView,listener,tableUniversities);
    }

    @Override
    public void onBindViewHolder(@NonNull Adapter_Filter_Universities.VH_Universities holder, int position) {

        holder.universityName.setText(tableUniversities.get(position).getUniversity_name());
        holder.checkBox.setChecked(tableUniversities.get(position).isChecked());

    }

    @Override
    public int getItemCount() {
        return tableUniversities.size();
    }

    public class VH_Universities extends RecyclerView.ViewHolder {
        private TextView universityName;
        private AppCompatCheckBox checkBox;
        public VH_Universities(View itemView, final OnUniversityCheckBoxSelectedListener listener, final List<Table_University> tableUniversities) {
            super(itemView);
            universityName = itemView.findViewById(R.id.textView_universityName);
            checkBox = itemView.findViewById(R.id.checkbox_university);
            checkBox.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null){
                        int position = getAdapterPosition();
                        if(position != RecyclerView.NO_POSITION)
                        {
                            listener.onCheckBoxClicked(v,tableUniversities.get(position));
                            tableUniversities.get(position).setChecked(!tableUniversities.get(position).isChecked());
                        }
                    }
                }
            });
        }
    }

    @Override
    public Filter getFilter() {
        return universityFilter;

    }

    private Filter universityFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Table_University> filterUniversity = new ArrayList<>();

            if(constraint == null || constraint.length() == 0){
                filterUniversity.addAll(tableUniversitiesFull);
            }else {
                String filterPatterns = constraint.toString().toLowerCase().trim();
                for(Table_University university: tableUniversitiesFull ){
                    if(university.getUniversity_name().toLowerCase().contains(filterPatterns)){
                        filterUniversity.add(university);
                    }
                }
            }

            FilterResults results = new FilterResults();
            results.values = filterUniversity;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {

            tableUniversities.clear();
            tableUniversities.addAll((List)results.values);
            notifyDataSetChanged();
        }
    };
}
