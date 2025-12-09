package com.san.donorflw.repository;

import com.san.donorflw.donor.dto.DonationRecord;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DonationHistoryRepository {

    private static DonationHistoryRepository instance;

    private Map<String, List<DonationRecord>> history = new HashMap<>();

    private DonationHistoryRepository(){

    }

    public static synchronized DonationHistoryRepository getInstance(){
        if(instance == null){
            instance = new DonationHistoryRepository();
        }
        return instance;
    }





}
