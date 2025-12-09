package com.san.donorflw.donor.addDonor;

import com.san.donorflw.donor.dto.Donor;
import com.san.donorflw.home.Home;

public class AddDonorController implements  IAddDonorViewController, IAddDonorModelController{
    private final IAddDonorControllerView view;
    private final IAddDonorControllerModel model;


    public AddDonorController(){
        this.view = new AddDonorView(this);
        this.model = new AddDonorModel(this);
    }
    public void init(){
        view.init();
    }

    public void submitDonor(Donor donor){
        model.submitDonor(donor);
    }


    public void showDonorAddedSuccessMessage(String donorId){
        view.showDonorAddedSuccessMessage(donorId);
    }

    public void showErrorMessage(){
        view.showErrorMessage();
    }

    public void getBackHome(){
        new Home().init();
    }



}
