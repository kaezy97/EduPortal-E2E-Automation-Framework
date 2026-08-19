package com.tka.dataprovider;

import org.testng.annotations.DataProvider;

public class RegisterData  {

	@DataProvider(name = "validRegistrationData")
    public static Object[][] getValidRegistrationData() {
        return new Object[][] {
            // { Name, Mobile, Email, Password }
            { "Rahul Patil", "8585456525", "rahul@gmail.com", "123456" },
        };
    }

}
