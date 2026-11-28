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

public class Adapter_Filter_Colleges extends RecyclerView.Adapter<Adapter_Filter_Colleges.VH_Colleges> implements Filterable {

    List<Table_Colleges> tableColleges = new ArrayList<>();
    List<Table_Colleges> tableCollegesFull;
    private OnCollegeCheckBoxSelectedListener listener;
    private Context context;

    interface OnCollegeCheckBoxSelectedListener {
        void onCheckBoxClicked(View v, Table_Colleges tableBranch);
    }

    public void setOnCollegeCheckBoxSelectedListener(OnCollegeCheckBoxSelectedListener listener) {
        this.listener = listener;
    }

    public void setTableColleges(List<Table_Colleges> tableColleges, Context context) {
        this.tableColleges = tableColleges;
        tableCollegesFull = new ArrayList<>(tableColleges);
        this.context = context;
    }


    @NonNull
    @Override
    public VH_Colleges onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_recycler_colleges, parent, false);

        return new VH_Colleges(itemView, listener, tableColleges);
    }

    @Override
    public void onBindViewHolder(@NonNull VH_Colleges holder, int position) {

        holder.collegeCode.setText(String.valueOf(tableColleges.get(position).getCollege_code()));
        holder.collegeName.setText(tableColleges.get(position).getCollege_name());
        holder.checkBox.setChecked(tableColleges.get(position).isChecked());

    }

    @Override
    public int getItemCount() {
        return tableColleges.size();
    }

    public class VH_Colleges extends RecyclerView.ViewHolder {
        private TextView collegeName, collegeCode;
        private AppCompatCheckBox checkBox;

        public VH_Colleges(@NonNull View itemView, final OnCollegeCheckBoxSelectedListener listener, final List<Table_Colleges> tableColleges) {
            super(itemView);
            collegeName = itemView.findViewById(R.id.textView_collegeName);
            collegeCode = itemView.findViewById(R.id.textView_collegeCode);
            checkBox = itemView.findViewById(R.id.checkbox_colleges);

            checkBox.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null) {
                        int position = getAdapterPosition();
                        if (position != RecyclerView.NO_POSITION) {
                            tableColleges.get(position).setChecked(!tableColleges.get(position).isChecked());
                            listener.onCheckBoxClicked(v, tableColleges.get(position));  //interface method
                        }
                    }
                }
            });
        }
    }

    @Override
    public Filter getFilter() {
        return collegesFilter;

    }

    private Filter collegesFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Table_Colleges> filterCollegeStatus = new ArrayList<>();

            if (constraint == null || constraint.length() == 0) {
                filterCollegeStatus.addAll(tableCollegesFull);
            } else {
                String filterPatterns = constraint.toString().toLowerCase().trim();
                for (Table_Colleges college : tableCollegesFull) {
                    if (college.getCollege_name().toLowerCase().contains(filterPatterns)
                            || (String.valueOf(college.getCollege_code()).contains(filterPatterns)))
                    {
                        filterCollegeStatus.add(college);
                    }
                }
            }

            FilterResults results = new FilterResults();
            results.values = filterCollegeStatus;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {

            tableColleges.clear();
            tableColleges.addAll((List) results.values);
            notifyDataSetChanged();
        }
    };
}
