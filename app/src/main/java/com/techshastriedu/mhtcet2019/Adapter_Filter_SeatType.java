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

public class Adapter_Filter_SeatType extends RecyclerView.Adapter<Adapter_Filter_SeatType.VH_Filter_SeatType> implements Filterable {

    List<Table_CategoryLevel> tableSeatTypes = new ArrayList<>();
    List<Table_CategoryLevel> tableSeatTypesFull;
    private OnSeatTypeCheckBoxSelectedListener listener;
    private Context context;


    interface  OnSeatTypeCheckBoxSelectedListener {
        void onCheckBoxClicked(View v, Table_CategoryLevel tableSeatTypes);
    }

    public void setOnSeatTypeCheckBoxSelectedListener(OnSeatTypeCheckBoxSelectedListener listener){
        this.listener = listener;
    }

    public void setTableSeatTypes(List<Table_CategoryLevel> tableSeatTypes,Context context){
        this.context = context;
        this.tableSeatTypes = tableSeatTypes;
        tableSeatTypesFull = new ArrayList<>(tableSeatTypes);
    }

    @NonNull
    @Override
    public Adapter_Filter_SeatType.VH_Filter_SeatType onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_recycler_seattype, parent, false);

        return new VH_Filter_SeatType(itemView,listener,tableSeatTypes);
    }

    @Override
    public void onBindViewHolder(@NonNull Adapter_Filter_SeatType.VH_Filter_SeatType holder, int position) {

        holder.seatType.setText(tableSeatTypes.get(position).getCategory_level());
        holder.checkBox.setChecked(tableSeatTypes.get(position).isChecked());
    }

    @Override
    public int getItemCount() {
        return tableSeatTypes.size();
    }

    public void clearAllFilters(){
        for(Table_CategoryLevel tableCategoryLevel: tableSeatTypes){
            tableCategoryLevel.setChecked(false);
        }
        notifyDataSetChanged();
    }

    public static class VH_Filter_SeatType extends RecyclerView.ViewHolder {

        private TextView seatType;
        private AppCompatCheckBox checkBox;
        public VH_Filter_SeatType(@NonNull View itemView, final OnSeatTypeCheckBoxSelectedListener listener, final List<Table_CategoryLevel> tableSeatTypes) {
            super(itemView);
            seatType = itemView.findViewById(R.id.textView_seatType);
            checkBox = itemView.findViewById(R.id.checkbox_seattype);
            checkBox.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(listener != null){
                        int position = getAdapterPosition();
                        if(position != RecyclerView.NO_POSITION){
                            tableSeatTypes.get(position).setChecked(!tableSeatTypes.get(position).isChecked());

                            listener.onCheckBoxClicked(v,tableSeatTypes.get(position));
                        }
                    }
                }
            });

        }
    }

    @Override
    public Filter getFilter() {
        return seatTypeFilter;

    }

    private Filter seatTypeFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Table_CategoryLevel> filterSeatTypes = new ArrayList<>();

            if(constraint == null || constraint.length() == 0){
                filterSeatTypes.addAll(tableSeatTypesFull);
            }else {
                String filterPatterns = constraint.toString().toLowerCase().trim();
                for(Table_CategoryLevel seatTypes: tableSeatTypesFull ){
                    if(seatTypes.getCategory_level().toLowerCase().contains(filterPatterns)){
                        filterSeatTypes.add(seatTypes);
                    }
                }
            }

            FilterResults results = new FilterResults();
            results.values = filterSeatTypes;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {

            tableSeatTypes.clear();
            tableSeatTypes.addAll((List)results.values);
            notifyDataSetChanged();
        }
    };

}
