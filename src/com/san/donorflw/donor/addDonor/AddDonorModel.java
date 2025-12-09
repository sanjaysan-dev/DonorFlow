package com.san.donorflw.donor.addDonor;

import com.san.donorflw.donor.dto.Donor;
import com.san.donorflw.repository.DonorRepository;

public class AddDonorModel implements  IAddDonorControllerModel{
    private static int counter = 0;
    private final IAddDonorModelController controller;

    AddDonorModel(IAddDonorModelController controller){
        this.controller = controller;

    }

    public void submitDonor(Donor donor){

        if(!validateDonor(donor)){
            controller.showErrorMessage();
            return;
        }

        String donorId = generateDonorId(donor.getFirstName());
        donor.setDonorId(donorId);

        boolean isAdded = DonorRepository.getInstance().addDonor(donor);

        if(isAdded){
            controller.showDonorAddedSuccessMessage(donorId);
        }
        else{
            controller.showErrorMessage();

        }



    }

    public String generateDonorId(String firstName){
        counter += 1;
        String start = firstName.substring(0,2).toUpperCase();
        String end = String.format("%04d", counter);
        return start+end;


    }

    public boolean validateDonor(Donor donor){
        if(donor == null){
            return false;
        }
        return donor.getFirstName() != null && donor.getFirstName().length() >= 2
                && donor.getLastName() != null && donor.getLastName().length() >= 1
                && donor.getPhoneNo() != null && donor.getPhoneNo().matches("\\d{10}")
                && donor.getAge() > 17 && donor.getAge() < 66 && donor.getBloodGroup() != null
                && !donor.getBloodGroup().isEmpty() && donor.getCity() != null && !donor.getCity().isEmpty();
    }

}
