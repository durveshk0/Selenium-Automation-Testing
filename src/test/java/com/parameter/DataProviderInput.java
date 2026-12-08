package com.parameter;

import org.testng.annotations.DataProvider;

public class DataProviderInput {

    @DataProvider(name = "dealerData")
    public Object[][] dealerData() {
        return new Object[][] {
            {"Mumbai", "Antop Hill, Mumbai", "Messi", "12345689","Negative"},
            {"Mumbai", "Antop Hill, Mumbai", "Ronaldo", "9457865937","Positive"}
        };
    }
    
    @DataProvider(name = "valuationRows")
    public Object[][] valuationRows() {
        return new Object[][] {
            {1},
            {2}
        };
    }
    
    @DataProvider(name = "searchText", parallel = true)
    public Object[][] searchText() {
        return new Object[][] {
            {"chrome", "All popular cars"},
            {"edge", "All popular cars"}
        };
    }
}