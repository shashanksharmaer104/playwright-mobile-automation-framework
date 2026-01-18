package com.example.pages;

import com.microsoft.playwright.Page;

public class HomePage extends BasePage {
    
    private final String searchInput = "textarea[name='q']";
    private final String searchButton = "input[name='btnK']";
    private final String firstResult = "h3";

    public HomePage(Page page) {
        super(page);
    }

    public void enterSearchQuery(String query) {
        type(searchInput, query);
        page.keyboard().press("Enter");
    }

    public String getFirstResultText() {
        page.waitForSelector(firstResult);
        return getText(firstResult);
    }
}
