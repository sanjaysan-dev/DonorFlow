package com.san.donorflw.donor.manageDonor;

import com.san.donorflw.donor.dto.Donor;

public interface IMDonorControllerModel {

     void requestLoginByPhoneNumber(String phoneNo);

     void requestLoginByDonorId(String donorId);




}
