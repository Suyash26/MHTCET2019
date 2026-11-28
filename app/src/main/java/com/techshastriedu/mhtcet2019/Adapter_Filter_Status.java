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

public class Adapter_Filter_Status extends RecyclerView.Adapter<Adapter_Filter_Status.VH_Status> implements Filterable {

    List<Table_CollegeStatus> table_collegeStatus = new ArrayList<>();
    List<Table_CollegeStatus> table_collegeStatusFull;
    private OnStatusCheckBoxSelectedListener listener;
    private Context context;

    interface  OnStatusCheckBoxSelectedListener {
        void onCheckBoxClicked(View v, Table_CollegeStatus tableCollegeStatus);
    }

    public void setOnStatusCheckBoxSelectedListener(OnStatusCheckBoxSelectedListener listener){
        this.listener = listener;
    }

    public void setTable_collegeStatus(List<Table_CollegeStatus> table_collegeStatus,Context context){
        this.context = context;
        this.table_collegeStatus = table_collegeStatus;
        table_collegeStatusFull = new ArrayList<>(table_collegeStatus);
    }


    @NonNull
    @Override
    public Adapter_Filter_Status.VH_Status onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_recycler_status, parent, false);

        return new VH_Status(itemView,listener,table_collegeStatus);
    }

    @Override
    public void onBindViewHolder(@NonNull Adapter_Filter_Status.VH_Status holder, int position) {

        holder.status_name.setText(table_collegeStatus.get(position).getCollege_status());
        holder.checkBox.setChecked(table_collegeStatus.get(position).isChecked());
    }

    @Override
    public int getItemCount() {
        return table_collegeStatus.size();
    }

    public class VH_Status extends RecyclerView.ViewHolder {

        private TextView status_name;
        private AppCompatCheckBox checkBox;

        public VH_Status(@NonNull View itemView, final OnStatusCheckBoxSelectedListener listener, final List<Table_CollegeStatus> table_collegeStatus) {
            super(itemView);
            status_name = itemView.findViewById(R.id.textView_statusName);
            checkBox = itemView.findViewById(R.id.checkbox_status);
            checkBox.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if(listener != null){
                        int position = getAdapterPosition();
                        if(position != RecyclerView.NO_POSITION){
                            listener.onCheckBoxClicked(v,table_collegeStatus.get(getAdapterPosition()));
                            table_collegeStatus.get(position).setChecked(!table_collegeStatus.get(position).isChecked());
                        }
                    }


                }
            });
        }
    }

    @Override
    public Filter getFilter() {
        return collegeStatusFulter;

    }

    private Filter collegeStatusFulter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Table_CollegeStatus> filterCollegeStatus = new ArrayList<>();

            if(constraint == null || constraint.length() == 0){
                filterCollegeStatus.addAll(table_collegeStatusFull);
            }else {
                String filterPatterns = constraint.toString().toLowerCase().trim();
                for(Table_CollegeStatus collegeStatus: table_collegeStatusFull ){
                    if(collegeStatus.getCollege_status().toLowerCase().contains(filterPatterns)){
                        filterCollegeStatus.add(collegeStatus);
                    }
                }
            }

            FilterResults results = new FilterResults();
            results.values = filterCollegeStatus;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {

            table_collegeStatus.clear();
            table_collegeStatus.addAll((List)results.values);
            notifyDataSetChanged();
        }
    };

}
