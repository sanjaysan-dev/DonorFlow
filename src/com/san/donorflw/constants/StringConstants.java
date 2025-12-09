package com.san.donorflw.constants;

public interface StringConstants {

    // HomePage Inputs
    String[] Home ={"           Main Page ",
                        "=======================================",
                        "1). Register New Donor",
                        "2). Login Existing Donor",
                        "3). Search Donors",
                        "4). Exit",
                        "=======================================",
                        "Enter Your Credentials (1-4) :"};

    String ChoiceExitOption = "Thank You Visit Again! Exiting!!!";

    String InValidInputOption = "Invalid Input Credentials!!! Try Again";

    // New Donor Input Data
    String AddDonorFirstName = "Enter Donor Fist Name";
    String AddDonorLastName = "Enter Donor Last Name";
    String AddDonorPhone = "Enter Donor Phone Number";
    String AddDonorAge = "Enter Donor Age (Above 18 to Below 65) :";
    String ExampleBlood = "( A+, A-, AB+, B+, B-, AB-, O+, O-, Rh )";
    String AddDonorBloodGroup = "Enter Donor Blood Group";
    String AddDonorCity = "Enter Donor Present City of Residence (Tamil Nadu Only)";

    // Validate Input Datas
    String InvalidFirstNameFormat = "First name should be between 2 and 50 characters\nEnter Donor Fist Name :";
    String InvalidLastNameFormat = "First name should be between 1 and 2 characters\nEnter Donor Last Name :";
    String InvalidPhoneNoFormat = "Phone Number Should be 10 Digits (Must Starts with 6-9) \n Enter Donor Valid Phone Number";
    String InvalidAgeFormat = "We Appreciate Your Willingness to Donate, but the eligible age range is 18–65. Please enter a valid age";
    String InvalidBloodGroupFormat = "Invalid Blood Group \n Valid Blood Groups are [A+, A-, B+, B-, AB+, AB-, O+, O-, Rh]\n Enter Donor Valid Blood Group : ";


    // Valid City Name list
    String[] ValidCities = {
            "ARIYALUR", "JAYANKONDAM", "SENDURAI",
            "CHENGALPATTU", "TAMBARAM", "PALLAVARAM", "GUDUVANCHERY", "KELAMBAKKAM",
            "CHENNAI",
            "COIMBATORE", "POLLACHI", "METTUPALAYAM", "VALPARAI",
            "CUDDALORE", "CHIDAMBARAM", "PANRUTI", "NEYVELI", "VRIDHACHALAM",
            "DHARMAPURI", "HARUR", "PALACODE", "PENNAGARAM",
            "DINDIGUL", "PALANI", "ODDANCHATRAM", "BATLAGUNDU",
            "ERODE", "BHAVANI", "GOBICHETTIPALAYAM", "PERUNDURAI",
            "KALLAKURICHI", "ULUNDURPET", "SANKARAPURAM", "CHINNASALEM",
            "KANCHEEPURAM", "SRIPERUMBUDUR", "WALAJABAD",
            "NAGERCOIL", "MARTHANDAM", "COLACHEL", "KUZHITHURAI",
            "KARUR", "KULITHALAI",
            "KRISHNAGIRI", "HOSUR", "DENKANIKOTTAI",
            "MADURAI", "THIRUMANGALAM", "MELUR", "USILAMPATTI",
            "MAYILADUTHURAI", "SIRKAZHI",
            "NAGAPATTINAM", "VELANKANNI",
            "NAMAKKAL", "TIRUCHENGODE", "RASIPURAM", "PARAMATHI VELUR",
            "OOTY", "COONOOR", "KOTAGIRI",
            "PERAMBALUR",
            "PUDUKKOTTAI", "ARANTHANGI", "KEERANUR",
            "RAMANATHAPURAM", "PARAMAKUDI", "RAMESWARAM",
            "RANIPET", "ARCOT", "WALAJAPET",
            "SALEM", "ATTUR", "METTUR", "OMALUR",
            "SIVAGANGAI", "KARAIKUDI", "DEVAKOTTAI",
            "TENKASI", "SHENCOTTAI", "KADAYANALLUR",
            "THANJAVUR", "KUMBAKONAM", "PATTUKKOTTAI",
            "THENI", "PERIYAKULAM", "BODINAYAKANUR",
            "THIRUVALLUR", "AVADI", "POONAMALLEE", "TIRUTTANI",
            "THIRUVANNAMALAI", "ARANI", "CHEYYAR", "VANDAVASI", "POLUR",
            "THIRUVARUR", "MANNARGUDI", "NANNILAM",
            "THOOTHUKUDI", "KOVILPATTI", "ETTAYAPURAM",
            "TIRUCHIRAPPALLI", "SRIRANGAM", "MANAPPARAI", "THURAIYUR",
            "TIRUNELVELI", "AMBASAMUDRAM", "VALLIYUR",
            "TIRUPATHUR", "AMBUR", "VANIYAMBADI",
            "TIRUPPUR", "DHARAPURAM", "UDUMALPET",
            "VELLORE", "KATPADI", "ARAKONAM", "GUDIYATHAM",
            "VILLUPURAM", "TINDIVANAM",
            "VIRUDHUNAGAR", "RAJAPALAYAM", "SIVAKASI"
    };

    String InvalidCityFormat = "Invalid city (Only Tamil Nadu cities allowed) \n Enter Donor Valid Present City of Residence (Tamil Nadu Only)";



    // New Donor Added Success Inputs

    String[] donorAddedSuccessMessage = {"\n--------------------------------------------",
                                        "Donor (Added / Registered) Successfully!",
                                        "--------------------------------------------"};

    String showErrorMessage = "Donor already exists with same phone number or ID.\n Try to Login";


    // Login Exisiting Donor
    String[] LoginPageMessage = { "\n         Login Existing Donor",
                                    "=======================================",
                                    "1) Login using Phone Number ",
                                    "2) Login using Donor ID",
                                    "3) Go Back",
                                    "======================================="};


    String InvalidLoginInputCrendentials = "Invalid Input Credentials!!! Try Again \n Select Options Between 1 to 3 \n";


    // Login By Phone Number
    String GetDonorNumber = "Enter your registered Phone Number";
    String InvalidLoginPhoneNumber = "Phone Number Should be 10 Digits (Must Starts with 6-9) \n Enter Donor Valid Phone Number";

    String LoginByPhoneNoSuccessMessage = "\nLogin Successfully By Using Donor Phone Number !!\n";
    String LoginByPhoneNoFailMessage = "\nLogin Failed — No Donor found for the Entered Phone Number\n";

    // Login By DonorId
    String getDonorId = "Enter Your DonorId ";
    String InvalidLoginDonorId = "Invalid Donor ID. The ID must Start with 2 Letters followed by 4 digit Numbers.\n Please enter a valid Donor ID";

    String LoginByDonorIdSuccessMessage = "\nLogin Successful by Using Donor ID !!\n";
    String LoginByDonorIdFailMessage = "\nLogin Failed — No Donor Found for the Entered Donor ID\n";


    //Login Donor Details
    String EqualtoLine = "========================================================\n";
    String DonorName = "          Welcome Back,";
    String DonorID = "Donor ID            : ";
    String DonorFName = "Full Name           : ";
    String DonorAge = "Age                 : ";
    String DonorBloodGroup = "Blood Group         : ";
    String DonorPhoneNo = "Phone Number        : ";
    String DonorPhoneCity = "City               : ";
    String TipMessage = "Thank you for being an active lifesaver!";
    String SingleHyphen = "-------------------------------------------------------";



    // Donor Login Page input messaage
    String[] DonorChoicePage = {"What would you like to do next?",
                                "-------------------------------------------------------",
                                "1) Donate Blood",
                                "2) View Blood Donation History",
                                "3) Go Back To Main Menu",
                                "-------------------------------------------------------",
                                "Enter Your Choice ",
    };

    // Manage



}
