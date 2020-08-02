package com.example.bhejo_application;

import android.os.Build;

import androidx.annotation.RequiresApi;

import java.io.File;
import java.util.ArrayList;

public class Constant {
    public static String[] videoExtensions = {".mp4",".ts",".mkv",".mov",
            ".3gp",".mv2",".m4v",".webm",".mpeg1",".mpeg2",".mts",".ogm",
            ".bup", ".dv",".flv",".m1v",".m2ts",".mpeg4",".vlc",".3g2",
            ".avi",".mpeg",".mpg",".wmv",".asf"};

    public static String[] musicExtensions = {".mp3",".aa",".aac",".aax",".act",".aiff",".alac",
            ".amr",".ape",".au",".awb",".dct",".dss",".dvf",".flac",".gsm",".iklax",".ivs",".m4a",
            ".m4b",".m4p",".mmf",".mp3",".mpc",".msv",".nmf",".ogg", ".oga", ".mogg",".opus",".ra", ".rm",
            ".raw",".rf64",".sln",".tta",".voc",".vox",".wav",".wma",".wv",".webm",".8svx",".cda"};
    //all loaded files will be here
    public static ArrayList<File> allMediaFiles = new ArrayList<>();
    public static ArrayList<File> allMusicFiles = new ArrayList<>();

}
