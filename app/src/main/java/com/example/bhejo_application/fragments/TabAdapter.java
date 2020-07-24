package com.example.bhejo_application.fragments;
import android.content.Context;


import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.example.bhejo_application.fragments.ApkFragment;
import com.example.bhejo_application.fragments.FolderFragment;
import com.example.bhejo_application.fragments.HistoryFragment;
import com.example.bhejo_application.fragments.ImageFragment;
import com.example.bhejo_application.fragments.MusicFragment;
import com.example.bhejo_application.fragments.VideoFragment;

public class TabAdapter extends FragmentPagerAdapter {

    private Context myContext;
    int totalTabs;

    public TabAdapter(Context context, FragmentManager fm, int totalTabs) {
        //noinspection deprecation
        super(fm);
        myContext = context;
        this.totalTabs = totalTabs;
    }

    // this is for fragment tabs
    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0:
                HistoryFragment history = new HistoryFragment();
                return history;
            case 1:
                 FolderFragment folder = new FolderFragment();
                return folder;
            case 2:
                VideoFragment video = new VideoFragment();
                return video;
            case 3:
                ImageFragment image = new ImageFragment();
                return image;
            case 4:
                ApkFragment apk = new ApkFragment();
                return apk;
            case 5:
                MusicFragment music = new MusicFragment();
                return music;
            default:
                return null;
        }
    }
    // this counts total number of tabs
    @Override
    public int getCount() {
        return totalTabs;
    }
}
