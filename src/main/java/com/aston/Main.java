package com.aston;

import com.aston.utils.Map;
import com.aston.utils.OwnHashMap;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws UnsupportedEncodingException {
        System.setProperty("console.encoding", "UTF-8");
        System.setOut(new PrintStream(System.out, true, "UTF-8"));

        Map<String, Integer> ownMap = new OwnHashMap<>();
        ownMap.put("A", 1);
        ownMap.put("B", 2);
        ownMap.put("C", 3);
        ownMap.put("D", 4);
        System.out.printf("Количество элементов - %d\n", ownMap.size());

        ownMap.put("A", 109);
        ownMap.put("D", 12);
        ownMap.put("C", 2123);
        System.out.printf("Число под буквой A - %d\n", ownMap.get("A"));
        System.out.printf("Число под буквой D - %d\n", ownMap.get("D"));
        System.out.printf("Число под буквой C - %d\n", ownMap.get("C"));

        ownMap.put("DSAD", 22312);
        ownMap.put("DSAqwD", 22312);
        ownMap.remove("A");
        System.out.printf("Количество элементов - %d\n", ownMap.size());
    }
}