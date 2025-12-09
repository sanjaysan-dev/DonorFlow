package com.san.donorflw.home;

import com.san.donorflw.base.BaseView;
import com.san.donorflw.constants.StringConstants;
import com.san.donorflw.donor.addDonor.AddDonorController;
import com.san.donorflw.donor.addDonor.AddDonorView;
import com.san.donorflw.donor.manageDonor.ManageDonorController;

import java.util.Scanner;
public class Home extends BaseView {

    private StringConstants constants;



    public void init() {

        Scanner sc = new Scanner(System.in);
        boolean run = true;

        while(run) {

            printAll(constants.Home);

            int choice = checkInputValidator(sc, 1, 4, constants.InValidInputOption);
            switch(choice){
                case 1:
                    new AddDonorController().init();
                    break;
                case 2:
                    new ManageDonorController().init();
                    break;
                case 3:
                    print("Search Module On Progress");
                    break;
                case 4:
                    print(constants.ChoiceExitOption);
                    System.exit(0);
                    break;
                default:
                    print(constants.InValidInputOption);
                    break;
            }
            if(choice == 4){
                run = false;
            }
            System.out.println();
        }
    }

    public int checkInputValidator(Scanner sc, int min, int max, String message){
        int choice = 0;
        boolean valid = false;
        while(!valid){
            if(sc.hasNextInt()){
                choice = sc.nextInt();
                if(choice >= min && choice <= max){
                    valid = true;
                }
                else{
                    print(constants.InValidInputOption);
                    printAll(constants.Home);
                }
            }
            else{
                print(constants.InValidInputOption);
                printAll(constants.Home);
                sc.next();
            }
        }

        return choice;
    }




}
