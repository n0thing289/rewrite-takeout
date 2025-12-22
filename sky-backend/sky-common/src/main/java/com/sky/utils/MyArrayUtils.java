package com.sky.utils;

import java.util.ArrayList;
import java.util.List;

public class MyArrayUtils {

    /**
     * 默认的分隔符
     */
    public static final String SEQ = ",";

    /**
     * 将字符串转换成list
     *
     * @param strArray 字符串
     * @param seq      分隔符
     * @return
     */
    public static List<Long> strArrToLongList(String strArray, String seq) {
        String[] split = strArray.split(seq);
        ArrayList<Long> list = new ArrayList<>();
        for (String s : split) {
            list.add(Long.parseLong(s));
        }
        return list;
    }
}
