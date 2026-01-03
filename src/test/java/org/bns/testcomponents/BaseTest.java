package org.bns.testcomponents;

import org.apache.commons.io.FileUtils;
import org.framework.scotiabank.pageobjects.LandingPage;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class BaseTest {
    public WebDriver driver;
    public LandingPage landingPage;

    public WebDriver initialDriver() throws IOException {
        Properties properties=new Properties();
        FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"/src/main/java/org/framework/scotiabank/resources/configuration.properties");
        properties.load(fis);
        String browserName=System.getProperty("browser")!=null?System.getProperty("browser"):properties.getProperty("browser");
        if(browserName.contains("chrome")){
            ChromeOptions options=new ChromeOptions();
            if(browserName.contains("headless")){
                options.addArguments("headless");
                driver=new ChromeDriver(options);
//                driver.manage().window().setSize(new Dimension(1920,1040));
            }else {
                driver=new ChromeDriver(options);
            }

        } else if (browserName.equalsIgnoreCase("edge")) {
            driver=new EdgeDriver();
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        return driver;
    }
    @Parameters({"url"})
    @BeforeMethod(alwaysRun = true)
    public void launchApplication(String url) throws IOException {
        landingPage=new LandingPage(initialDriver());
        landingPage.goToLandingPage(url);
    }
    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        driver.quit();
    }
    public String takeScreenshot(String testCaseName,WebDriver localDriver) throws IOException {
        TakesScreenshot takesScreenshot=(TakesScreenshot)localDriver;
        File src=takesScreenshot.getScreenshotAs(OutputType.FILE);
        File target=new File(System.getProperty("user.dir")+"/src/main/java/org/framework/scotiabank/reports/"+testCaseName+".png");
        FileUtils.copyFile(src,target);
        return System.getProperty("user.dir")+"/src/main/java/org/framework/scotiabank/reports/"+testCaseName+".png";
    }

    public List<Map<String,Object>> convertToMapFromJson(String filePath) throws IOException {
        String testdata=FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);

        ObjectMapper mapper=new ObjectMapper();
        List<Map<String,Object>> javaObject=mapper.readValue(testdata, new TypeReference<List<Map<String,Object>>>() {
        });
        return javaObject;
    }
}
