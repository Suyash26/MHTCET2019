package com.techshastriedu.mhtcet2019;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhtcet2019.R;

import java.util.List;

public class Adapter_Filter_Fragment extends RecyclerView.Adapter<Adapter_Filter_Fragment.VH_Filter_Category> {

    List<FILTER_CATEGORY_POJO> filterCategories;
    private RecyclerViewActionListener listener;
    public int selectedPosition = -1;
    private boolean isFilterCountVisible = false;

    public Adapter_Filter_Fragment(List<FILTER_CATEGORY_POJO> filterCategories) {
        this.filterCategories = filterCategories;
    }

    @NonNull
    @Override
    public Adapter_Filter_Fragment.VH_Filter_Category onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_fragment_recyclerview_category, parent
                , false);
        return new VH_Filter_Category(itemView, listener);
    }

    @Override
    public void onBindViewHolder(@NonNull Adapter_Filter_Fragment.VH_Filter_Category holder, final int position) {

        String filterCategory = filterCategories.get(position).getFilterCategory();
        holder.tv_filter_category.setText(filterCategory);

        // For no. of filter selection 4
        if (filterCategories.get(position).getFilterCount() > 0) {
            holder.tv_filter_category_count.setVisibility(View.VISIBLE);
        } else if (filterCategories.get(position).getFilterCount() == 0) {
            holder.tv_filter_category_count.setVisibility(View.INVISIBLE);
        }
        holder.tv_filter_category_count.setText(String.valueOf(filterCategories.get(position).getFilterCount()));

        if (selectedPosition == -1) {
            if (position == 0) {
                holder.itemView.setBackgroundColor(Color.parseColor("#ffffff"));
            } else {
                holder.itemView.setBackgroundColor(Color.parseColor("#e3e3e3"));
            }
        } else if (selectedPosition == position) {
            holder.itemView.setBackgroundColor(Color.parseColor("#ffffff"));
        } else {
            holder.itemView.setBackgroundColor(Color.parseColor("#e3e3e3"));
        }
    }

    @Override
    public int getItemCount() {
        return filterCategories.size();
    }

    public class VH_Filter_Category extends RecyclerView.ViewHolder {
        private TextView tv_filter_category;
        private TextView tv_filter_category_count;
        private RecyclerViewActionListener listener;

        public VH_Filter_Category(@NonNull final View itemView, final RecyclerViewActionListener listener) {
            super(itemView);
            this.listener = listener;
            tv_filter_category = itemView.findViewById(R.id.tv_filter_category);
            tv_filter_category_count = itemView.findViewById(R.id.tv_filter_category_item_count);


            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int position = getAdapterPosition();
                    if (listener != null) {
                        if (position != RecyclerView.NO_POSITION) {
                            selectedPosition = position; // for setting background color to items
                            notifyDataSetChanged();
                            listener.onFilterCategorySelected(position);
                        }
                    }
                }
            });
        }
    }

    public void setRecyclerViewActionListener(RecyclerViewActionListener listener) {
        this.listener = listener;
    }


}
