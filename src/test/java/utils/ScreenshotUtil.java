package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class ScreenshotUtil {

    private ScreenshotUtil() {
    }

    /** Screenshot reports/screenshots/ me save karta hai. Return: reports folder ke andar ka relative path. */
    public static String capture(WebDriver driver, String testName) {
        try {
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String safeName = testName.replaceAll("[^a-zA-Z0-9_-]", "_");
            String fileName = safeName + "_" + new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + ".png";
            Path destination = Paths.get("reports", "screenshots", fileName);
            Files.createDirectories(destination.getParent());
            Files.copy(source.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);
            return "screenshots/" + fileName;
        } catch (Exception e) {
            return null;
        }
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : ScreenshotUtil.java
 * KIS KI HAI     : Utility / Helper file
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/utils/ScreenshotUtil.java
 * KYA KARTI HAI  : Test fail hone par screenshot leti hai (ExtentReportListener isko call karta hai)
 * NOTE           : Screenshots project ke reports/screenshots/ folder me milenge.
 */
