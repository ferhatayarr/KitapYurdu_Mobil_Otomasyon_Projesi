package com.testinium.And.Pages.KitapYurduLogin;

import com.testinium.And.PageElement.PageElementModel;
import com.testinium.And.PageElement.TestiniumButton;
import com.testinium.And.PageElement.TestiniumTextBox;
import com.testinium.And.Pages.TestiniumMasterPage;
import com.testinium.And.Util.Driver.Driver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.cucumber.java.en.Given;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static com.testinium.And.Util.Driver.Driver.driver;

public class KitapYurduSearchPage extends TestiniumMasterPage {
    private static final TestiniumButton BTN_SEARCH = new TestiniumButton(PageElementModel.selectorNames.ID,"com.mobisoft.kitapyurdu:id/navigation_search");
    private static final TestiniumTextBox TXT_SEARCH_BOX = new TestiniumTextBox(PageElementModel.selectorNames.ID, "com.mobisoft.kitapyurdu:id/searchEditText");
    private static final TestiniumButton BTN_CLİCK = new TestiniumButton(PageElementModel.selectorNames.XPATH,"//android.widget.ListView[@resource-id=\"com.mobisoft.kitapyurdu:id/searchListView\"]/android.widget.LinearLayout[1]");

    public void clickSearch() {
        BTN_SEARCH.click();
    }

    public void inputSearch() {
        TXT_SEARCH_BOX.click();
        TXT_SEARCH_BOX.type("çalıkuşu");
        BTN_CLİCK.click();
    }
}
