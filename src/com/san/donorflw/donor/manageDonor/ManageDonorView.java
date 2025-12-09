package com.san.donorflw.donor.manageDonor;

import com.san.donorflw.base.BaseView;
import com.san.donorflw.constants.StringConstants;
import com.san.donorflw.donor.dto.Donor;

import java.util.Scanner;

public class ManageDonorView extends BaseView implements IMDonorControllerView{

    private final IMDonorViewController controller;
    private StringConstants constants;
    private Scanner sc = new Scanner(System.in);

    ManageDonorView(IMDonorViewController controller ){
        this.controller = controller;
    }

    public void init(){
        boolean run = true;
        while(run){
            printAll(constants.LoginPageMessage);
            int choice = checkInputValidator(sc, 1, 3, constants.InvalidLoginInputCrendentials);
            sc.nextLine();
            switch(choice){
                case 1:
                    String phone = askPhoneNumber(sc);
                    controller.requestLoginByPhoneNumber(phone);
                    break;
                case 2:
                    String donorId = askDonorId(sc);
                    controller.requestLoginByDonorId(donorId);
                    break;
                case 3:
                    run = false;
                    break;
                default:
                    print(constants.InvalidLoginInputCrendentials);
                    break;
            }
        }

    }

    public void showDonorDetails(Donor donor){
        print(constants.EqualtoLine);
        print(constants.DonorName + "Donor " + donor.getFirstName() + " " + donor.getLastName() + " !");
        print(constants.EqualtoLine);
        print(constants.DonorID + donor.getDonorId());
        print(constants.DonorFName + donor.getFirstName() + " " + donor.getLastName());
        print(constants.DonorAge + donor.getAge());
        print(constants.DonorBloodGroup + donor.getBloodGroup());
        print(constants.DonorPhoneNo + donor.getPhoneNo());
        print(constants.DonorPhoneCity + donor.getCity());
        print(constants.TipMessage);

        print(constants.SingleHyphen);

        boolean run = true;
        while(run){
            printAll(constants.DonorChoicePage);
            int choice = donateInputValidator(sc, 1, 3, constants.InvalidLoginInputCrendentials);
            sc.nextLine();
            switch (choice){
                case 1:
                    handleDonateBlood(donor, sc);
                    break;
                case 2:
                    print("View History On Progress");
                    break;
                case 3:
                    run = false;
                    break;
                default:
                    print(constants.InvalidLoginInputCrendentials);
                    break;
            }
        }


    }

    public void onDonnorFoundByPhoneNo(Donor donor){
        print(constants.LoginByPhoneNoSuccessMessage);
        showDonorDetails(donor);
    }

    public void onDonorFoundByDonorId(Donor donor){
        print(constants.LoginByDonorIdSuccessMessage);
        showDonorDetails(donor);

    }

    //For Login by Phone or Id
    private int checkInputValidator(Scanner sc, int min, int max, String message){
       int choice = 0;
       boolean valid = false;
       while(!valid){
           if(sc.hasNextInt()){
               choice = sc.nextInt();
               if(choice >= min && choice <= max){
                   valid = true;
               }
               else{
                   print(constants.InvalidLoginInputCrendentials);
                   printAll(constants.LoginPageMessage);
               }
           }
           else{
               print(constants.InvalidLoginInputCrendentials);
               printAll(constants.LoginPageMessage);
               sc.next();
           }
       }
        return choice;
    }

    // For Donate Page
    private int donateInputValidator(Scanner sc, int min, int max, String message){
        int choice = 0;
        boolean valid = false;
        while(!valid){
            if(sc.hasNextInt()){
                choice = sc.nextInt();
                if(choice >= min && choice <= max){
                    valid = true;
                }
                else{
                    print(constants.InvalidLoginInputCrendentials);
                    printAll(constants.DonorChoicePage);
                }
            }
            else{
                print(constants.InvalidLoginInputCrendentials);
                printAll(constants.DonorChoicePage);
                sc.next();
            }
        }
        return choice;
    }

    private String askPhoneNumber(Scanner sc){
        String phoneNo;

        while(true){
            print(constants.GetDonorNumber);
            phoneNo = sc.nextLine().trim();
            if(phoneNo.matches("^[6-9]\\d{9}$")){
                return phoneNo;
            }
            print(constants.InvalidLoginPhoneNumber);

        }
    }

    private String askDonorId(Scanner sc){
        String donorid;
        while(true){
            print(constants.getDonorId);
            donorid = sc.nextLine().trim();
            if(donorid.matches("^[A-Za-z]{2}\\d{4}$")){
                return donorid;
            }
            print(constants.InvalidLoginDonorId);

        }
    }

    public void donorNotFoundByPhoneNo(String message){
        print(constants.LoginByPhoneNoFailMessage);
    }

    public void donorNotFoundByDonorId(String message){
        print(constants.LoginByDonorIdFailMessage);
    }

    public void handleDonateBlood(Donor donor, Scanner sc){
        print()
    }


}
