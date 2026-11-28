package com.techshastriedu.mhtcet2019;


import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import com.example.mhtcet2019.R;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;


/**
 * A simple {@link Fragment} subclass.
 */
public class Fragment_CourseWise extends Fragment {

    private FrameLayout adContainer;
    private AdView adView_adaptive;

    public Fragment_CourseWise() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_fragment__course_wise, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initAdMob();
    }

    private void initAdMob(){
        MobileAds.initialize(getActivity(), getResources().getString(R.string.addAppId)); //App ID
        adContainer = getView().findViewById(R.id.adContainer_search_guide);
        adView_adaptive = new AdView(getActivity());
        adView_adaptive.setAdUnitId(getString(R.string.bannerId_frag_search_guide));
        adContainer.addView(adView_adaptive);
        loadBanner();
    }

    private void loadBanner(){
        AdRequest adRequest = new AdRequest.Builder().addTestDevice(AdRequest.DEVICE_ID_EMULATOR)
                .build();

        AdSize adSize = getAdSize();
        adView_adaptive.setAdSize(adSize);
        adView_adaptive.loadAd(adRequest);
    }

    private AdSize getAdSize(){
        Display display = getActivity().getWindowManager().getDefaultDisplay();
        DisplayMetrics outMetrics = new DisplayMetrics();
        display.getMetrics(outMetrics);

        float widthPixels = outMetrics.widthPixels;
        float density = outMetrics.density;
        int adWidth = (int) (widthPixels / density);

        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(getActivity(),adWidth);
        //return AdSize.getPortraitAnchoredAdaptiveBannerAdSize(getActivity(),adWidth);

    }
}
