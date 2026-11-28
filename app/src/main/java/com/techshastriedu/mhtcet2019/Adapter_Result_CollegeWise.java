package com.techshastriedu.mhtcet2019;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhtcet2019.R;

import java.util.List;

public class Adapter_Result_CollegeWise extends RecyclerView.Adapter<Adapter_Result_CollegeWise.VH_Result_CollegWise> {

    private List<ALL_JOINT_DATA_POJO> allJoinData;

    public Adapter_Result_CollegeWise(List<ALL_JOINT_DATA_POJO> allJointData) {
        this.allJoinData = allJointData;
    }

    @NonNull
    @Override
    public Adapter_Result_CollegeWise.VH_Result_CollegWise onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_recycler_result_yourscore, parent, false);
        return new VH_Result_CollegWise(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull Adapter_Result_CollegeWise.VH_Result_CollegWise holder, int position) {

    }

    @Override
    public int getItemCount() {
        return allJoinData.size();
    }

    public class VH_Result_CollegWise extends RecyclerView.ViewHolder {

        public VH_Result_CollegWise(@NonNull View itemView) {
            super(itemView);
        }
    }
}
