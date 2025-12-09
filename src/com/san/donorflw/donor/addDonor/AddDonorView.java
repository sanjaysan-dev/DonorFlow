package com.san.donorflw.donor.addDonor;

import com.san.donorflw.base.BaseView;
import com.san.donorflw.constants.StringConstants;
import com.san.donorflw.donor.dto.Donor;

import java.util.Scanner;

public class AddDonorView extends BaseView implements  IAddDonorControllerView{


    private final IAddDonorViewController controller;
    private StringConstants constants;
    private static final Scanner scanner = new Scanner(System.in);


    public AddDonorView(IAddDonorViewController controller){
        this.controller = controller;
    }

    public void init(){
        Donor donor = new Donor();
        Scanner sc = new Scanner(System.in);

        print(constants.AddDonorFirstName);
        String firstName = validateFirstName(sc.nextLine());
        donor.setFirstName(firstName);

        print(constants.AddDonorLastName);
        String lastName = validateLastName(sc.nextLine());
        donor.setLastName(lastName);

        print(constants.AddDonorPhone);
        String phoneNo = validatePhoneNo(sc.nextLine());
        donor.setPhoneNo(phoneNo);

        print(constants.AddDonorAge);
        int age = validateAge(sc.nextLine());
        donor.setAge(age);

        print(constants.ExampleBlood);
        print(constants.AddDonorBloodGroup);
        String bloodGroup = validateBlood(sc.nextLine());
        donor.setBloodGroup(bloodGroup);

        print(constants.AddDonorCity);
        String city = validateCity(sc.nextLine());
        donor.setCity(city);


        controller.submitDonor(donor);



    }

    private String validateFirstName(String firstName){
        while(true){
            firstName = firstName.trim();
            if(firstName.matches("[A-Za-z]{2,50}")){
                return firstName;
            }
            print(constants.InvalidFirstNameFormat);
            firstName = scanner.nextLine();
        }

    }

    private String validateLastName(String lastName){
        while(true){
            lastName.trim();
            if(lastName.matches("[A-Za-z]{1,10}")){
                return lastName;
            }
            print(constants.InvalidLastNameFormat);
            lastName = scanner.nextLine();
        }

    }

    private String validatePhoneNo(String phoneNo){
        while(true){
            phoneNo = phoneNo.trim();
            if(phoneNo.matches("^[6-9]\\d{9}$")){
                return phoneNo;
            }
            print(constants.InvalidPhoneNoFormat);
            phoneNo = scanner.nextLine();
        }

    }

    private int validateAge(String ageInput){
        while(true){
            try{
                int age = Integer.parseInt(ageInput.trim());
                if(age > 17 && age <66){
                    return age;
                }
                print(constants.InvalidAgeFormat);
                controller.getBackHome();
            }
            catch (NumberFormatException e){
                print(constants.InvalidAgeFormat);
                ageInput = scanner.nextLine();
            }


        }

    }

    private String validateBlood(String bloodGroup){
        String[] validBloodGroups = {"A+", "A-", "AB+", "B+", "B-", "AB-", "O+", "O-", "Rh"};
        while(true){

            bloodGroup = bloodGroup.trim().toUpperCase();
            boolean isValid = false;

            for(String bg : validBloodGroups){
                if(bg.equals(bloodGroup)){
                    isValid = true;
                    break;
                }

            }
            if(isValid){
                return bloodGroup;
            }
            print(constants.InvalidBloodGroupFormat);
            bloodGroup = scanner.nextLine();
        }
    }

    private String validateCity(String city){

        while(true){
            city = city.trim().toUpperCase();

            for(String c : constants.ValidCities){
                if(city.equals(c)) {
                    return city;
                }
            }
            print(constants.InvalidCityFormat);
            city = scanner.nextLine();
        }
    }

    public void showDonorAddedSuccessMessage(String donorId){
        printAll(constants.donorAddedSuccessMessage);
        System.out.println("Your Unique ID Generated Here : " + donorId + " Use this DonorId To Login (or) Use Your Phone Numebr to Login");
        controller.getBackHome();

    }

    public void showErrorMessage(){
        print(constants.showErrorMessage);
        controller.getBackHome();

    }






}
