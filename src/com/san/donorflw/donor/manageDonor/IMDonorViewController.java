package com.san.donorflw.donor.manageDonor;

import com.san.donorflw.donor.dto.Donor;

public interface IMDonorViewController {

    void requestLoginByPhoneNumber(String phone);

    void requestLoginByDonorId(String donorId);



}
