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
public class QuizFlowTest {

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
    public void testFullQuizFlow() throws Exception {
        // 1. Переходимо до розділу Тести через нижнє меню
        UiObject quizTab = device.findObject(new UiSelector()
                .resourceId(PACKAGE_NAME + ":id/navigation_quiz"));
        Assert.assertTrue("Вкладку 'Тести' не знайдено", quizTab.waitForExists(5000));
        quizTab.click();

        // 2. Натискаємо на кнопку "Почати тест"
        UiObject startButton = device.findObject(new UiSelector().text("Почати тест"));
        Assert.assertTrue("Кнопку 'Почати тест' не знайдено! Перевір завантаження списку.",
                startButton.waitForExists(10000));

        startButton.click();

        // 3. Перевіряємо, що ми перейшли на екран питання
        UiObject questionText = device.findObject(new UiSelector()
                .resourceId(PACKAGE_NAME + ":id/text_question"));
        Assert.assertTrue("Екран тесту не завантажився (не знайдено текст питання)",
                questionText.waitForExists(5000));

        // 4. Вибираємо перший варіант відповіді
        UiObject optionOne = device.findObject(new UiSelector()
                .resourceId(PACKAGE_NAME + ":id/option_1"));
        Assert.assertTrue("Варіант відповіді 'option_1' не знайдено", optionOne.waitForExists(5000));
        optionOne.click();

        // 5. Натискаємо кнопку "Далі" (btn_next_question з твого XML)
        UiObject nextButton = device.findObject(new UiSelector()
                .resourceId(PACKAGE_NAME + ":id/btn_next_question"));
        Assert.assertTrue("Кнопку 'Далі' не знайдено", nextButton.waitForExists(5000));
        nextButton.click();

        Thread.sleep(3000);
    }
}