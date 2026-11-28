package com.techshastriedu.mhtcet2019;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhtcet2019.R;
import com.google.android.gms.ads.AdView;

import java.util.ArrayList;
import java.util.List;

public class Adapter_Result_YourScore extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements Filterable {
    private static final int ITEM_RECYCLER = 0;
    private static final int ITEM_ADVIEW = 1;

    //private List<Object> recyclerItems;
    private List<Object> allJoinDataPojo, allJointDataPojosFull;

    public Adapter_Result_YourScore(List<Object> allJoinDataPojo) {
        this.allJoinDataPojo = allJoinDataPojo;
        allJointDataPojosFull = new ArrayList<>(allJoinDataPojo);
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        if (viewType == ITEM_RECYCLER) {
            View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_recycler_result_yourscore, parent, false);
            return new ResultYourScoreHolderCollegeWISE(itemView, allJoinDataPojo);
        } else if (viewType == ITEM_ADVIEW) {
            View bannerAdView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_admob_adview, parent, false);
            return new BannerHolderResult(bannerAdView);
        } else {
            View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.items_recycler_result_yourscore, parent, false);
            return new ResultYourScoreHolderCollegeWISE(itemView, allJoinDataPojo);
        }


    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        int viewType = getItemViewType(position);

        switch (viewType) {
            case ITEM_ADVIEW:
                BannerHolderResult bannerHolder = (BannerHolderResult) holder;
                AdView adView = (AdView) allJoinDataPojo.get(position);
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
                ResultYourScoreHolderCollegeWISE holderCollegeWISE = (ResultYourScoreHolderCollegeWISE) holder;
                boolean itemViewVisibility = false;
                ALL_JOINT_DATA_POJO currentJoinData = (ALL_JOINT_DATA_POJO) allJoinDataPojo.get(position);

                if (currentJoinData.getPercentile_s1() == 0 || currentJoinData.getRank_s1() == 0) {
                    holderCollegeWISE.v_SL.setVisibility(View.GONE);
                    holderCollegeWISE.tr_SL.setVisibility(View.GONE);
                } else {
                    holderCollegeWISE.v_SL.setVisibility(View.VISIBLE);
                    holderCollegeWISE.tr_SL.setVisibility(View.VISIBLE);
                    itemViewVisibility = true;
                }

                if (currentJoinData.getPercentile_ohoh() == 0 || currentJoinData.getRank_ohoh() == 0) {
                    holderCollegeWISE.v_OHOH.setVisibility(View.GONE);
                    holderCollegeWISE.tr_OHOH.setVisibility(View.GONE);
                } else {
                    holderCollegeWISE.v_OHOH.setVisibility(View.VISIBLE);
                    holderCollegeWISE.tr_OHOH.setVisibility(View.VISIBLE);
                    itemViewVisibility = true;
                }

                if (currentJoinData.getPercentile_ohh() == 0 || currentJoinData.getRank_ohh() == 0) {
                    holderCollegeWISE.v_OHH.setVisibility(View.GONE);
                    holderCollegeWISE.tr_OHH.setVisibility(View.GONE);
                } else {
                    holderCollegeWISE.v_OHH.setVisibility(View.VISIBLE);
                    holderCollegeWISE.tr_OHH.setVisibility(View.VISIBLE);
                    itemViewVisibility = true;
                }

                if (currentJoinData.getPercentile_hoh() == 0 || currentJoinData.getRank_hoh() == 0) {
                    holderCollegeWISE.v_HOH.setVisibility(View.GONE);
                    holderCollegeWISE.tr_HOH.setVisibility(View.GONE);
                } else {
                    holderCollegeWISE.v_HOH.setVisibility(View.VISIBLE);
                    holderCollegeWISE.tr_HOH.setVisibility(View.VISIBLE);
                    itemViewVisibility = true;
                }

                if (currentJoinData.getPercentile_hh() == 0 || currentJoinData.getRank_hh() == 0) {
                    holderCollegeWISE.v_HH.setVisibility(View.GONE);
                    holderCollegeWISE.tr_HH.setVisibility(View.GONE);
                } else {
                    holderCollegeWISE.v_HH.setVisibility(View.VISIBLE);
                    holderCollegeWISE.tr_HH.setVisibility(View.VISIBLE);
                    itemViewVisibility = true;
                }
                holderCollegeWISE.collegeName.setText(currentJoinData.getColName());
                holderCollegeWISE.courseName.setText(currentJoinData.getBrName());
                holderCollegeWISE.categoryName.setText(currentJoinData.getCatName());
                holderCollegeWISE.universityName.setText("University: " + currentJoinData.getUnivName());
                holderCollegeWISE.collegeStatus.setText("Status :" + currentJoinData.getColStatus());
                holderCollegeWISE.percentile_ohoh.setText(String.valueOf(currentJoinData.getPercentile_ohoh()));
                holderCollegeWISE.rank_ohoh.setText(String.valueOf(currentJoinData.getRank_ohoh()));
                holderCollegeWISE.percentile_ohh.setText(String.valueOf(currentJoinData.getPercentile_ohh()));
                holderCollegeWISE.rank_ohh.setText(String.valueOf(currentJoinData.getRank_ohh()));
                holderCollegeWISE.percentile_hoh.setText(String.valueOf(currentJoinData.getPercentile_hoh()));
                holderCollegeWISE.rank_hoh.setText(String.valueOf(currentJoinData.getRank_hoh()));
                holderCollegeWISE.percentile_hh.setText(String.valueOf(currentJoinData.getPercentile_hh()));
                holderCollegeWISE.rank_hh.setText(String.valueOf(currentJoinData.getRank_hh()));
                holderCollegeWISE.percentile_sl.setText(String.valueOf(currentJoinData.getPercentile_s1()));
                holderCollegeWISE.rank_sl.setText(String.valueOf(currentJoinData.getRank_s1()));

                if (!itemViewVisibility) {
                    holderCollegeWISE.itemView.setVisibility(View.GONE);
                    holderCollegeWISE.itemView.setLayoutParams(new RecyclerView.LayoutParams(0, 0));
                    //removeItem(holderCollegeWISE.getAdapterPosition());
                } else {
                    holderCollegeWISE.itemView.setVisibility(View.VISIBLE);
                    holderCollegeWISE.itemView.setLayoutParams(new RecyclerView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
                }

                break;
        }

    }

    @Override
    public int getItemCount() {
        return allJoinDataPojo.size();
    }

    @Override
    public int getItemViewType(int position) {

        Object object = allJoinDataPojo.get(position);
        if (object instanceof AdView) {
            return ITEM_ADVIEW;
        } else {
            return ITEM_RECYCLER;
        }
    }


    public static class ResultYourScoreHolderCollegeWISE extends RecyclerView.ViewHolder {

        private TextView collegeName, courseName, collegeStatus, categoryName, universityName;

        private TextView rank_sl, rank_ohoh, rank_ohh, rank_hoh, rank_hh;
        private TextView percentile_sl, percentile_ohoh, percentile_ohh, percentile_hoh, percentile_hh;
        private TableRow tr_SL, tr_OHOH, tr_OHH, tr_HOH, tr_HH;
        private View v_SL, v_OHOH, v_OHH, v_HOH, v_HH;

        public ResultYourScoreHolderCollegeWISE(@NonNull View itemView, List<Object> allJoinDataPojo) {
            super(itemView);
            collegeName = itemView.findViewById(R.id.CV_TV_CollegeName);
            courseName = itemView.findViewById(R.id.CV_TV_CourseName);
            collegeStatus = itemView.findViewById(R.id.CV_TV_Status);
            universityName = itemView.findViewById(R.id.CV_TV_University);
            categoryName = itemView.findViewById(R.id.CV_TV_Category);

            rank_sl = itemView.findViewById(R.id.CV_TV_Marks_SL);
            percentile_sl = itemView.findViewById(R.id.CV_TV_Percentile_SL);
            rank_ohoh = itemView.findViewById(R.id.CV_TV_Marks_OHOH);
            percentile_ohoh = itemView.findViewById(R.id.CV_TV_Percentile_OHOH);
            rank_ohh = itemView.findViewById(R.id.CV_TV_Marks_OHH);
            percentile_ohh = itemView.findViewById(R.id.CV_TV_Percentile_OHH);
            rank_hoh = itemView.findViewById(R.id.CV_TV_Marks_HOH);
            percentile_hoh = itemView.findViewById(R.id.CV_TV_Percentile_HOH);
            rank_hh = itemView.findViewById(R.id.CV_TV_Marks_HH);
            percentile_hh = itemView.findViewById(R.id.CV_TV_Percentile_HH);

            tr_SL = itemView.findViewById(R.id.table_row_SL);
            tr_OHOH = itemView.findViewById(R.id.table_row_OHOH);
            tr_OHH = itemView.findViewById(R.id.table_row_OHH);
            tr_HOH = itemView.findViewById(R.id.table_row_HOH);
            tr_HH = itemView.findViewById(R.id.table_row_HH);

            v_SL = itemView.findViewById(R.id.table_view_SL);
            v_OHOH = itemView.findViewById(R.id.table_view_OHOH);
            v_OHH = itemView.findViewById(R.id.table_view_OHH);
            v_HOH = itemView.findViewById(R.id.table_view_HOH);
            v_HH = itemView.findViewById(R.id.table_view_HH);

        }
    }

    public static class BannerHolderResult extends RecyclerView.ViewHolder {

        public BannerHolderResult(@NonNull View itemView) {
            super(itemView);
        }
    }

    @Override
    public Filter getFilter() {
        return resultYourScoreFilter;
    }

    private Filter resultYourScoreFilter = new Filter() {

        @Override
        protected FilterResults performFiltering(CharSequence constraint) {

            List<Object> filterAllJoinData = new ArrayList<>();


            if (constraint == null && constraint.length() == 0) {
                filterAllJoinData.addAll(allJointDataPojosFull);
            } else {
                String filterPattern = constraint.toString().toLowerCase().trim();
                for (Object object : allJointDataPojosFull) {
                    if (object instanceof ALL_JOINT_DATA_POJO) {
                        ALL_JOINT_DATA_POJO allJointDataPojo = (ALL_JOINT_DATA_POJO) object;
                        if (allJointDataPojo.getColName().toLowerCase().contains(filterPattern) ||
                                allJointDataPojo.getBrName().toLowerCase().contains(filterPattern)) {
                            filterAllJoinData.add(allJointDataPojo);
                        }
                    }
                }
            }

            FilterResults results = new FilterResults();
            results.values = filterAllJoinData;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            allJoinDataPojo.clear();
            allJoinDataPojo.addAll((List) results.values);
            notifyDataSetChanged();
        }
    };

    private void removeItem(int position) {
        allJoinDataPojo.remove(position);
        notifyItemRemoved(position);
        notifyItemRangeChanged(position, allJoinDataPojo.size());
    }

}
