package com.san.donorflw.repository;

import java.util.HashMap;
import java.util.Map;

public class BloodBankRepository {

    private static BloodBankRepository instance;

    private Map<String, Integer> bloodBank = new HashMap<>();

    private BloodBankRepository(){

    }

    public static synchronized BloodBankRepository getInstance(){
        if(instance == null){
            instance = new BloodBankRepository();
        }
        return instance;
    }
}
