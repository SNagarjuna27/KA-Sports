package TestCases;

import java.awt.AWTException;

import org.testng.annotations.Test;
import BaseClassses.Base_Class;

public class District extends Base_Class {
    
    @Test
    public void testPostiveFlow() throws InterruptedException, AWTException {
    	Select_District_Level();
    	Select_No();
    	Enter_Candidate_Details();
    	Upload_Image();
    	Contact_info();
    	Identification_Details();
    	Address();
    	Click_Submit();
    	Select_District_Sport();
    	Click_Submit();
    	Fill_Bank_Details();
    	Click_Submit();
    	Enter_Password();
    	Sumbit();		
    }
}
