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

public class Adapter_All_Colleges extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements Filterable {

    private List<Object> recyclerViewItems = new ArrayList<>();
    private List<Object> recyclerViewItemsFull;
    private Context context;
    private static final int ITEM_RECYCLER = 0;
    private static final int ITEM_ADVIEW = 1;
    private onItemClickListener listener;
    public boolean isSelectedAll;
    private boolean filteringProgress;


    public interface onItemClickListener {
        public void onCheckClicked(View v, Table_Colleges table_college);

        public void onCheckAllClicked(int collegeSize);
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
            View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_recycler_colleges, parent, false);
            return new CollegeHolder(itemView, recyclerViewItems, listener);
        } else if (viewType == ITEM_ADVIEW) {
            View bannerAdView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_admob_adview, parent, false);
            return new BannerHolder(bannerAdView);
        } else {
            View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_recycler_colleges, parent, false);
            return new CollegeHolder(itemView, recyclerViewItems, listener);
        }

    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        int viewType = getItemViewType(position);

        switch (viewType) {
            case ITEM_ADVIEW:
                BannerHolder bannerHolder = (BannerHolder) holder;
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
                CollegeHolder collegeHolder = (CollegeHolder) holder;
                Table_Colleges currentCollege = (Table_Colleges) recyclerViewItems.get(position);
                collegeHolder.collegeName.setText(currentCollege.getCollege_name());
                collegeHolder.collegeCode.setText(String.valueOf(currentCollege.getCollege_code()));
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
        if( object instanceof  AdView){
            return ITEM_ADVIEW;
        }else{
            return ITEM_RECYCLER;
        }


    }

    @Override
    public Filter getFilter() {
        return recyclerFilter;
    }

    private Filter recyclerFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Object> filterColleges = new ArrayList<>();

            if (constraint == null || constraint.length() == 0) {
                filterColleges.addAll(recyclerViewItemsFull);
            } else {

                String filterPatterns = constraint.toString().toLowerCase().trim();

                for (Object object : recyclerViewItemsFull) {
                    if (object instanceof Table_Colleges) {
                        Table_Colleges colleges = (Table_Colleges) object;
                        if (colleges.getCollege_name().toLowerCase().contains(filterPatterns) ||
                                String.valueOf(colleges.getCollege_code()).toLowerCase().contains(filterPatterns)) {
                            filterColleges.add(colleges);
                        }
                    }
                }
            }


            FilterResults results = new FilterResults();
            results.values = filterColleges;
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

    public static class CollegeHolder extends RecyclerView.ViewHolder {

        private TextView collegeName, collegeCode;
        private AppCompatCheckBox checkBox;

        public CollegeHolder(@NonNull View itemView, final List<Object> recyclerViewItems, final onItemClickListener listener) {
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
                            Table_Colleges tableCollege = (Table_Colleges) recyclerViewItems.get(position);
                            tableCollege.setChecked(!tableCollege.isChecked());
                            //  ((Table_Colleges) recyclerViewItems.get(position)).setChecked(!recyclerViewItems.get(position).isChecked());
                            listener.onCheckClicked(v, tableCollege);  //interface method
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

    public static class BannerHolder extends RecyclerView.ViewHolder {

        public BannerHolder(@NonNull View itemView) {
            super(itemView);
        }
    }
}
