package org.gali.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtil  {

    public static void takeScreenshot(WebDriver driver, String fileName) {
            try {
                File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

                File destination = new File("screenshots/" + fileName + "_" + System.currentTimeMillis() + ".png");

                FileUtils.copyFile(source, destination);
                System.out.println("Screenshot saved: " + destination.getAbsolutePath());
            } catch (IOException e) {
                throw new RuntimeException("Failed to save screenshot", e);
            }
        }

}
