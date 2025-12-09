package com.san.donorflw;

import com.san.donorflw.base.BaseView;
import com.san.donorflw.home.Home;

public class Main extends BaseView {
    private static double version = 0.1;
    public static void main(String[] args) {
        System.out.println("========================================================================");
        System.out.println("Wellcome to the Blood Donation Bank System Version : "+version);
        System.out.println("========================================================================");

        new Home().init();

    }
}