package com.san.donorflw.base;

public class BaseView {
      protected static double version = 0.1;
    protected void print(String message){
        System.out.println(message);
    }
    protected void printAll(String[] inputs){
        for(String s: inputs){
            print(s);
        }
    }



}
