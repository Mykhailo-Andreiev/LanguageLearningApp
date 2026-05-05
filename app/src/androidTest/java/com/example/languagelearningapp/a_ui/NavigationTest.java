package com.example.languagelearningapp.a_ui;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.uiautomator.By;
import androidx.test.uiautomator.UiDevice;
import androidx.test.uiautomator.UiObject;
import androidx.test.uiautomator.UiSelector;
import androidx.test.uiautomator.Until;

import com.example.languagelearningapp.MainActivity;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class NavigationTest {

    private UiDevice device;
    private final String PACKAGE_NAME = "com.example.languagelearningapp";

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Before
    public void setUp() {
        device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation());
        device.wait(Until.hasObject(By.pkg(PACKAGE_NAME)), 10000);
    }

    @Test
    public void testFullBottomNavigation() throws Exception {
        // 1.ПРАВИЛА
        clickMenuAndVerify("navigation_rules", "Загальні правила");

        // 2.ТЕСТИ
        clickMenuAndVerify("navigation_quiz", "Доступні тести");

        // 3.ПРОФІЛЬ
        clickMenuAndVerify("navigation_profile", "Mykhailo");

        // 4. повернення на головну
        clickMenuAndVerify("navigation_dictionary", "Загальний словник");
    }

    private void clickMenuAndVerify(String resourceIdName, String expectedText) throws Exception {
        UiObject menuTab = device.findObject(new UiSelector()
                .resourceId(PACKAGE_NAME + ":id/" + resourceIdName));

        Assert.assertTrue("Не знайдено вкладку: " + resourceIdName, menuTab.waitForExists(5000));
        menuTab.click();

        UiObject expectedView = device.findObject(new UiSelector().textContains(expectedText));
        Assert.assertTrue("Екран '" + expectedText + "' не завантажився!", expectedView.waitForExists(5000));

        Thread.sleep(1000);
    }
}