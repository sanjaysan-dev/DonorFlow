package com.san.donorflw.donor.manageDonor;

import com.san.donorflw.donor.dto.Donor;
import com.san.donorflw.repository.DonorRepository;

public class ManageDonorController implements IMDonorViewController, IMDonorModelController{

    private final IMDonorControllerView view;
    private final IMDonorControllerModel model;


    public ManageDonorController(){
        this.view = new ManageDonorView(this);
        this.model = new ManageDonorModel(this);
    }

    public void init(){
        view.init();
    }

    public void requestLoginByPhoneNumber(String phoneNo){
        model.requestLoginByPhoneNumber(phoneNo);
    }

    public void requestLoginByDonorId(String donorId){
        model.requestLoginByDonorId(donorId);
    }


    public void onDonnorFoundByPhoneNo(Donor donor){
        view.onDonnorFoundByPhoneNo(donor);
    }

    public void onDonorFoundByDonorId(Donor donor){
        view.onDonorFoundByDonorId(donor);
    }

    public void donorNotFoundByPhoneNo(String message){
        view.donorNotFoundByPhoneNo(message);
    }

    public void donorNotFoundByDonorId(String message){
        view.donorNotFoundByDonorId(message);
    }


}
