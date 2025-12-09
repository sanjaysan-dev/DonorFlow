package com.san.donorflw.repository;

import com.san.donorflw.donor.dto.Donor;

import java.util.HashMap;
import java.util.Map;

public class DonorRepository {
    private static  DonorRepository instance;

    private final Map<String , Donor> idMap = new HashMap<>();
    private final  Map<String, Donor> phoneMap = new HashMap<>();

    private DonorRepository(){

    }

    public static synchronized DonorRepository getInstance(){
        if(instance == null){
            instance = new DonorRepository();
        }
        return instance;
    }

    public boolean addDonor(Donor donor){
        if(idMap.containsKey(donor.getDonorId()) || phoneMap.containsKey(donor.getPhoneNo())){
            return false;
        }
        idMap.put(donor.getDonorId(), donor);
        phoneMap.put(donor.getPhoneNo(), donor);
        return true;
    }

    public Donor getDonorById(String id){
        return idMap.get(id);
    }

    public Donor getDonorByPhoneNo(String phoneNo){
        return phoneMap.get(phoneNo);
    }
}
