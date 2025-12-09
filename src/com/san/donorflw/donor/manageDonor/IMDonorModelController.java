package com.san.donorflw.donor.manageDonor;

import com.san.donorflw.donor.dto.Donor;

public interface IMDonorModelController {

    void onDonnorFoundByPhoneNo(Donor donor);

    void onDonorFoundByDonorId(Donor donor);

    void donorNotFoundByPhoneNo(String message);

    void donorNotFoundByDonorId(String message);
}
