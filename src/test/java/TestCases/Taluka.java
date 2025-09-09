package TestCases;

import java.awt.AWTException;

import org.testng.annotations.Test;
import BaseClassses.Base_Class;

public class Taluka extends Base_Class {
    
    @Test
    public void testPostiveFlow() throws InterruptedException, AWTException {
    	Select_Taluka_Level();
    	Enter_Candidate_Details();
    	Upload_Image();
    	Contact_info();
    	Identification_Details();
    	Address();
    	Click_Submit();
    	Select_Taluka_Sport();
    	Click_Submit();
    	Enter_Password();
    	Sumbit();		
    }
}
