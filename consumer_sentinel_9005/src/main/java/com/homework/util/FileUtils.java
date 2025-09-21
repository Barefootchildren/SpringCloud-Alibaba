package com.homework.util;

import java.io.File;
import java.util.Map;

public class FileUtils {
    public static void mkdir(String filePath){
        File dir = new File(filePath);
        if(!dir.exists()){
            dir.mkdirs();
        }
    }
    public static void createFiles(Map<String,String>  ruleFileMap){
        for(Map.Entry<String,String> entry:ruleFileMap.entrySet()){
            File file = new File(entry.getValue());
            if(!file.exists()){
                try {
                    file.createNewFile();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
