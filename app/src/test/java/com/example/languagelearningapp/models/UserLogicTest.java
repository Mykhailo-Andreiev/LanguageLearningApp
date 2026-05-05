package com.example.languagelearningapp.models;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class UserLogicTest {

    @Test
    public void testRankCalculation() {
        User user = new User("Test", 0, 1);
        assertEquals("Новачок", user.getRank());

        user.setExperiencePoints(600);
        assertEquals("Учень", user.getRank());

        user.setExperiencePoints(2000);
        assertEquals("Мандрівник", user.getRank());

        user.setExperiencePoints(4500);
        assertEquals("Знавець", user.getRank());

        user.setExperiencePoints(8000);
        assertEquals("Експерт", user.getRank());

        user.setExperiencePoints(12000);
        assertEquals("Майстер мови", user.getRank());
    }

    @Test
    public void testNextLevelThresholds() {
        User user = new User("Test", 100, 1);
        assertEquals(500, user.getNextLevelXP());

        user.setExperiencePoints(1000);
        assertEquals(1500, user.getNextLevelXP());

        user.setExperiencePoints(2500);
        assertEquals(3000, user.getNextLevelXP());

        user.setExperiencePoints(5000);
        assertEquals(6000, user.getNextLevelXP());

        user.setExperiencePoints(9000);
        assertEquals(10000, user.getNextLevelXP());
    }

    @Test
    public void testCurrentLevelMinThresholds() {
        User user = new User("Test", 100, 1);
        assertEquals(0, user.getCurrentLevelMinXP());

        user.setExperiencePoints(600);
        assertEquals(500, user.getCurrentLevelMinXP());

        user.setExperiencePoints(2000);
        assertEquals(1500, user.getCurrentLevelMinXP());

        user.setExperiencePoints(4000);
        assertEquals(3000, user.getCurrentLevelMinXP());

        user.setExperiencePoints(8000);
        assertEquals(6000, user.getCurrentLevelMinXP());
    }

    @Test
    public void testProgressPercentage() {
        User user = new User("Test", 0, 1);
        assertEquals(0, user.getProgressPercentage());

        user.setExperiencePoints(250);
        assertEquals(50, user.getProgressPercentage());

        user.setExperiencePoints(500);
        assertEquals(0, user.getProgressPercentage());

        user.setExperiencePoints(1000);
        assertEquals(50, user.getProgressPercentage());

        user.setExperiencePoints(15000);
        assertEquals(100, user.getProgressPercentage());
    }
}