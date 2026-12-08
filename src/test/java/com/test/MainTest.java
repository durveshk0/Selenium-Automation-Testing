package com.test;

import java.io.IOException;

import org.testng.annotations.Test;

import com.parameter.DataProviderInput;
import com.setup.BaseTest;

public class MainTest extends BaseTest {
	
	/* Test Case=1
	 * Created By: Durvesh Kanade
	 * Reviewed By: SME
	 * Motive: Navigate to Used Cars section, select city, browse available used cars,
	 * and apply sorting options based on kilometers driven and model year.
	 */	
	
	@Test(priority = 0)
    public void checkTest() throws InterruptedException {
		test.info("Test Case: TC-01");
		test.info("Module: Buy Used Cars");
		test.info("Objective: Verify city selection and sorting functionality through Relevance for used car listings.");
        ope.hoverOnServices(); 
        
        //Assertion is used to confirm that the Relevance filter is present and accessible before applying sorting options.
    }
	
	/* Test Case=2
	 * Created By: Durvesh
	 * Reviewed By: SME
	 * Motive: Apply used car filters such as price range and brand selection,
	 * then verify that the filtered results are displayed on the Used Cars page.
	 */
	
	@Test(priority = 1,dependsOnMethods = "checkTest")
    public void filterBuy() throws InterruptedException {
		test.info("Test Case: TC-02");
		test.info("Module: Buy Used Cars");
		test.info("Objective: Verify Multiple filtering option of used cars by price range and brand.");
        ope.filterapply();  
        
        //Assertion is used to verify that the user is navigated to the Used Cars page before applying filters.
    }
	
	/* Test Case=3
	 * Created By: Durvesh
	 * Reviewed By: SME
	 * Motive: Navigate to the Sell My Car page, enter vehicle registration number,
	 * select vehicle mileage range, provide pincode details, and proceed with
	 * the car selling process after validating location information.
	 */
	
	@Test(priority=2)
	public void sellcar() throws InterruptedException, IOException{
		test.info("Test Case: TC-03");
		test.info("Module: Sell My Car");
		test.info("Objective: Verify car selling workflow using registration number and pincode.");
		seel.navigateToSellCar();
		
		// Assertions checks whether the entered pincode matches the test data from Excel.
	}
	
	/* Test Case=4
	 * Created By: Durvesh
	 * Reviewed By: SME
	 * Motive: Navigate to the Used Car Valuation page, provide vehicle details
	 * such as brand, year, model, variant, pincode, kilometers driven, and
	 * ownership information, then validate and check the estimated car value.
	 */
	
	@Test(priority = 3,dataProvider = "valuationRows", dataProviderClass = DataProviderInput.class)
	public void CarValue(int rowNum) throws InterruptedException{
		test.info("Test Case: TC-04");
		test.info("Module: Used Car Valuation");
		test.info("Objective: Verify vehicle valuation for positive and negative test data.");
		driver.get("https://www.cardekho.com/");
		uc.clickValuation(rowNum);
		
		// Assertion is used to validates that an appropriate error message is shown when an invalid pincode is entered.
	}
	
	/* Test Case=5
	 * Created By: Durvesh
	 * Reviewed By: SME
	 * Motive: Navigate to a used car listing, open the EMI Calculator,
	 * customize loan parameters such as down payment and tenure, and
	 * view the calculated EMI details for the selected vehicle.
	 */
	
	@Test(priority=4)
	public void EmiBox() throws InterruptedException{
		test.info("Test Case: TC-05");
		test.info("Module: Used Car EMI");
		test.info("Objective: Verify EMI calculation by modifying loan amount and tenure.");
		fb.clickEMI();  
		
		// Assertion validates that the EMI calculator section is displayed before performing EMI calculations.
	}
	
	/* Test Case=6
	 * Created By: Durvesh
	 * Reviewed By: SME
	 * Motive: Search for nearby used car dealerships based on city and locality,
	 * select a dealership, enter customer details, and validate both positive
	 * and negative mobile number scenarios.
	 */
	
	@Test(priority=5,dataProvider = "dealerData", dataProviderClass = DataProviderInput.class)
	public void DealerNearMe(String city, String locality, String name, String mobile, String testType) throws InterruptedException{
		test.info("Test Case: TC-06");
		test.info("Module: Dealership Near Me");
		test.info("Objective: Verify dealership search and customer enquiry form submission.");
		driver.get("https://www.cardekho.com/");
		dne.Deal(city, locality, name, mobile,testType);
		
		// Assertion checks whether the mobile number is intentionally invalid for negative testing.
	}
	
}





