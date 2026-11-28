package com.techshastriedu.mhtcet2019;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhtcet2019.R;
import com.google.android.gms.ads.AdView;

import java.util.ArrayList;
import java.util.List;

public class Adapter_All_Courses extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements Filterable {

    private List<Object> recyclerViewItems = new ArrayList<>();
    private List<Object> recyclerViewItemsFull;
    private Context context;
    private static final int ITEM_RECYCLER = 0;
    private static final int ITEM_ADVIEW = 1;
    private onItemClickListener listener;
    public boolean isSelectedAll;

    public interface onItemClickListener {
        public void onCheckClicked(View v, Table_Branch tableBranch);

        public void onCheckAllClicked(int courseSize);
    }

    public void setOnItemClickListener(onItemClickListener listener) {
        this.listener = listener;
    }

    public void setItems(List<Object> recyclerViewItems, Context context) {

        this.recyclerViewItems = recyclerViewItems;
        recyclerViewItemsFull = new ArrayList<>(recyclerViewItems);
        this.context = context;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        if (viewType == ITEM_RECYCLER) {
            View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_recycler_branches, parent, false);
            return new CourseHolder(itemView, recyclerViewItems, listener);
        } else if (viewType == ITEM_ADVIEW) {
            View bannerAdView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_admob_adview, parent, false);
            return new BannerHolderCourse(bannerAdView);
        } else {
            View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_recycler_branches, parent, false);
            return new CourseHolder(itemView, recyclerViewItems, listener);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        int viewType = getItemViewType(position);

        switch (viewType) {
            case ITEM_ADVIEW:
                BannerHolderCourse bannerHolder = (BannerHolderCourse) holder;
                AdView adView = (AdView) recyclerViewItems.get(position);
                ViewGroup adCardView = (ViewGroup) bannerHolder.itemView;
                if (adCardView.getChildCount() > 0) {
                    adCardView.removeAllViews();
                }
                if (adCardView.getParent() != null) {
                    ((ViewGroup) adView.getParent()).removeView(adView);
                }
                adCardView.addView(adView);
                break;

            case ITEM_RECYCLER:
                CourseHolder collegeHolder = (CourseHolder) holder;
                Table_Branch currentCollege = (Table_Branch) recyclerViewItems.get(position);
                collegeHolder.branchName.setText(currentCollege.getBranch_name());
                collegeHolder.branchCode.setText(String.valueOf(currentCollege.getBranch_code()));
                collegeHolder.checkBox.setChecked(currentCollege.isChecked());
                break;
        }

    }

    @Override
    public int getItemCount() {
        return recyclerViewItems.size();
    }

    @Override
    public int getItemViewType(int position) {
        Object object = recyclerViewItems.get(position);
        if (object instanceof AdView) {
            return ITEM_ADVIEW;
        } else {
            return ITEM_RECYCLER;
        }
       /* if (position % Selection_College.ITEMS_PER_ADD == 0) {
            return ITEM_ADVIEW;
        } else {
            return ITEM_RECYCLER;
        }*/
    }

    @Override
    public Filter getFilter() {
        return recyclerFilter;
    }

    private Filter recyclerFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Object> filterBranches = new ArrayList<>();

            if (constraint == null || constraint.length() == 0) {
                filterBranches.addAll(recyclerViewItemsFull);
            } else {
                String filterPatterns = constraint.toString().toLowerCase().trim();

                for (Object obj : recyclerViewItemsFull) {
                    if (obj instanceof Table_Branch) {

                        Table_Branch branch = (Table_Branch) obj;
                        if (branch.getBranch_name().toLowerCase().contains(filterPatterns) ||
                                String.valueOf(branch.getBranch_code()).toLowerCase().contains(filterPatterns)) {
                            filterBranches.add(branch);
                        }
                    }
                }
            }

            FilterResults results = new FilterResults();
            results.values = filterBranches;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            recyclerViewItems.clear();
            recyclerViewItems.addAll((List) results.values);
            notifyDataSetChanged();
        }
    };

    public void selectAllCheckBoxes() {
        isSelectedAll = true;
        notifyDataSetChanged();
    }

    public void unSelectAllCheckBoxes() {
        isSelectedAll = false;
        notifyDataSetChanged();
    }

    public static class CourseHolder extends RecyclerView.ViewHolder {

        private TextView branchName, branchCode;
        private AppCompatCheckBox checkBox;

        public CourseHolder(@NonNull View itemView, final List<Object> recyclerViewItems, final onItemClickListener listener) {
            super(itemView);
            branchName = itemView.findViewById(R.id.textView_branchName);
            branchCode = itemView.findViewById(R.id.textView_branchCode);
            checkBox = itemView.findViewById(R.id.checkbox_branch);

            checkBox.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null) {
                        int position = getAdapterPosition();
                        if (position != RecyclerView.NO_POSITION) {
                            Table_Branch tableBranch = (Table_Branch) recyclerViewItems.get(position);
                            tableBranch.setChecked(!tableBranch.isChecked());
                            listener.onCheckClicked(v, tableBranch);  //interface method
                        }
                    }
                }
            });

            // cannot use onCheckChangeListener as view gets change everytime recyclerview scrolls
            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {

                    if (listener != null) {
                        int position = getAdapterPosition();
                        if (position != RecyclerView.NO_POSITION) {
                            // recyclerViewItems.get(position).setChecked(isChecked);
                            //listener.onCheckClicked(buttonView, recyclerViewItems.get(position));  //interface method
                        }
                    }
                }
            });
        }
    }

    public static class BannerHolderCourse extends RecyclerView.ViewHolder {

        public BannerHolderCourse(@NonNull View itemView) {
            super(itemView);
        }
    }
}
