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

public class Adapter_Filter_Branch extends RecyclerView.Adapter<Adapter_Filter_Branch.VH_Filter_Branch> implements Filterable {

    List<Table_Branch> tableBranches = new ArrayList<>();
    List<Table_Branch> tableBranchesFull;
    private OnBranchCheckBoxSelectedListener listner;
    private Context context;
    private String searchText;

    interface OnBranchCheckBoxSelectedListener {
        void onCheckBoxClicked(View v, Table_Branch tableBranch);
    }

    public void setOnBranchCheckBoxSelectedListener(OnBranchCheckBoxSelectedListener listener) {
        this.listner = listener;
    }

    public void setTableBranches(List<Table_Branch> tableBranches, Context context) {
        this.tableBranches = tableBranches;
        tableBranchesFull = new ArrayList<>(tableBranches);
        this.context = context;
    }

    @NonNull
    @Override
    public Adapter_Filter_Branch.VH_Filter_Branch onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_recycler_branches, parent, false);

        return new VH_Filter_Branch(itemView, tableBranches, listner);
    }

    @Override
    public void onBindViewHolder(@NonNull Adapter_Filter_Branch.VH_Filter_Branch holder, int position) {



        holder.tv_branch_name.setText(tableBranches.get(position).getBranch_name());
        holder.tv_branch_code.setText(String.valueOf(tableBranches.get(position).getBranch_code()));

        holder.checkBox.setChecked(tableBranches.get(position).isChecked());


    }

    @Override
    public int getItemCount() {
        return tableBranches.size();
    }

    public void clearAllFiters() {
        for (Table_Branch tableBranch : tableBranches) {
            tableBranch.setChecked(false);
        }
        notifyDataSetChanged();
    }

    public static class VH_Filter_Branch extends RecyclerView.ViewHolder {

        private TextView tv_branch_name, tv_branch_code;
        public AppCompatCheckBox checkBox;


        public VH_Filter_Branch(@NonNull View itemView, final List<Table_Branch> tableBranches, final OnBranchCheckBoxSelectedListener listner) {
            super(itemView);
            tv_branch_code = itemView.findViewById(R.id.textView_branchCode);
            tv_branch_name = itemView.findViewById(R.id.textView_branchName);
            checkBox = itemView.findViewById(R.id.checkbox_branch);
            checkBox.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listner != null) {
                        int position = getAdapterPosition();
                        if (position != RecyclerView.NO_POSITION) {
                            tableBranches.get(position).setChecked(!tableBranches.get(position).isChecked());

                            listner.onCheckBoxClicked(v, tableBranches.get(position));
                        }
                    }
                }
            });

        }

    }

    @Override
    public Filter getFilter() {
        return branchFilter;

    }

    private Filter branchFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Table_Branch> filterBranch = new ArrayList<>();
            searchText = constraint.toString();

            if (constraint == null || constraint.length() == 0) {
                filterBranch.addAll(tableBranchesFull);
            } else {
                String filterPatterns = constraint.toString().toLowerCase().trim();
                for (Table_Branch branch : tableBranchesFull) {
                    if (branch.getBranch_name().toLowerCase().contains(filterPatterns) ||
                            String.valueOf(branch.getBranch_code()).contains(filterPatterns)) {
                        filterBranch.add(branch);
                    }
                }
            }
            FilterResults results = new FilterResults();
            results.values = filterBranch;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {

            tableBranches.clear();
            tableBranches.addAll((List) results.values);
            notifyDataSetChanged();
        }
    };

}
