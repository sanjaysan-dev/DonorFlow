package com.san.donorflw.donor.manageDonor;

import com.san.donorflw.donor.dto.Donor;
import com.san.donorflw.repository.DonorRepository;

public class ManageDonorModel implements  IMDonorControllerModel{

    private final IMDonorModelController controller;
    private final DonorRepository repository;

    ManageDonorModel(IMDonorModelController controller){
        this.controller = controller;
        this.repository = DonorRepository.getInstance();
    }

    public void requestLoginByPhoneNumber(String phoneNo){
        Donor donor = repository.getDonorByPhoneNo(phoneNo);
        if(donor != null){
            controller.onDonnorFoundByPhoneNo(donor);
        }
        else{
            controller.donorNotFoundByPhoneNo(phoneNo);
        }
    }

    public void requestLoginByDonorId(String donorId){
        donorId = donorId.toUpperCase();
        Donor donor = repository.getDonorById(donorId);
        if(donor != null){
            controller.onDonorFoundByDonorId(donor);
        }
        else{
            controller.donorNotFoundByDonorId(donorId);
        }
    }




}
