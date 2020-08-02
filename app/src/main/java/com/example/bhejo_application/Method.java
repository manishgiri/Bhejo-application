package com.example.bhejo_application;

import java.io.File;

public class Method {
    public static void load_Directory_Files(File directory) {
        File[] fileList = directory.listFiles();
        if (fileList !=null && fileList.length > 0) {
            for (int i=0; i<fileList.length; i++) {
                System.out.println("method"+fileList[i]);
                if(fileList[i].isDirectory()){
                    load_Directory_Files(fileList[i]);
                }
                else {
                    String name = fileList[i].getName().toLowerCase();
                    System.out.println(name);
                    for (String extension: Constant.videoExtensions){
                        //check the type of file
                        if(name.endsWith(extension)){
                            Constant.allMediaFiles.add(fileList[i]);
                            //when we found file
                            break;
                        }
                    }
                    for (String extension: Constant.musicExtensions){
                        //check the type of file
                        if(name.endsWith(extension)){
                            Constant.allMusicFiles.add(fileList[i]);
                            //when we found file
                            break;
                        }
                    }
                }
            }
        }
    }
}
