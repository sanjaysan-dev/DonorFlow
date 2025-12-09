package com.san.donorflw.donor.addDonor;

public interface IAddDonorControllerView {

    void init();

    void showDonorAddedSuccessMessage(String donorId);

    void showErrorMessage();

}
