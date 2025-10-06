

import com.thoughtworks.gauge.Step;


import driver.Driver;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;


public class StepImplementation{

    WebDriverWait wait = new WebDriverWait(Driver.webDriver, Duration.ofSeconds(10));

    public WebElement find(By locator){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement scrollToElement(By locator) {
        WebElement element = find(locator); // mevcut find metodunu kullan
        ((JavascriptExecutor) Driver.webDriver).executeScript("arguments[0].scrollIntoView(true);", element);
        return element;
    }


    @Step("Firstname elementine <firstname> girilir")
    public void inputFirstName(String text) {
        find(By.id("firstName")).sendKeys(text);
    }


    @Step("Lastname elementine <lastname> girilir")
    public void inputLastName(String text) {
        find(By.id("lastName")).sendKeys(text);
    }

    @Step("Mail elementine <mail> girilir")
    public void inputMailTextbox(String text) {
        scrollToElement(By.id("userEmail")).sendKeys(text);
    }

    @Step("Gender kısmına tıklanır")
    public void clickToGender() {
        find(By.xpath("//*[@for='gender-radio-1']")).click();
    }

    @Step("Mobile Phone elementine <phone> girilir")
    public void inputPhoneTextbox(String text) {
        scrollToElement(By.cssSelector("input.mr-sm-2#userNumber")).sendKeys(text);
    }

    @Step("Ay <month> ve Yıl <year> bilgileri girilir")
    public void inputDateOfBirth(String month,String year) {

        find(By.id("dateOfBirthInput")).sendKeys("");
        Select selectYear = new Select(find(By.className("react-datepicker__year-select")));
        Select selectMonth = new Select(find(By.className("react-datepicker__month-select")));
        selectYear.selectByVisibleText(year);
        selectMonth.selectByVisibleText(month);
        find(By.cssSelector("div.react-datepicker__day:nth-child(7)")).click();

    }

    @Step("Subject elementine <subject> text bilgisi girilir ve ders seçilir")
    public void inputSubjects(String subjects) {
        WebElement subjectElement = find(By.id("subjectsInput"));
        subjectElement.sendKeys(subjects);
        subjectElement.sendKeys(Keys.ENTER);
    }


    @Step("Hobiler içerisinden bir hobiye tıklanır")
    public void clickToHobbiesCheckBox(){
        find(By.xpath("//*[@for='hobbies-checkbox-3']")).click();
    }

    @Step("Picture alanında Dosya Seç butonuna tıklanır ve <picture> görseli yüklenir")
    public void uploadPicture(String picture) {
        WebElement fileInput = find(By.id("uploadPicture"));
        String fullPath = System.getProperty("user.dir")
                + File.separator + "src"
                + File.separator + "test"
                + File.separator + "resources"
                + File.separator + "uploads"
                + File.separator + picture;
        fileInput.sendKeys(fullPath);

    }

    @Step("CurrentAdress elementine <adress> girilir")
    public void inputCurrentAdressTextbox(String adress) {
        find(By.id("currentAddress")).sendKeys(adress);
    }



    @Step("State <state> and City <city> alanında Select State'den  değerini seç")
    public void selectState(String state,String city) {
        scrollToElement(By.id("state")).click();
        WebElement clickState = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@id,'react-select') and text()='" + state + "']")));
        clickState.click();

        scrollToElement(By.id("city")).click();
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@id,'react-select') and text()='" + city + "']")));
        option.click();


    }



    @Step("Submit butonuna tıklanır")
    public void submitForm() {
        find(By.id("submit")).click();
    }




    @Step("Bellirtilen urlye gidilir")
    public void url_gitme() {
        Driver.webDriver.get("https://demoqa.com/automation-practice-form");
    }



    @Step("Success ekranı metin doğrulama işlemini yap")
    public void verifySuccessMessage() {

        String actualMessage = find(By.id("example-modal-sizes-title-lg")).getText();
        Assert.assertEquals("Thanks for submitting the form", actualMessage);
    }



    @Step("Sayfa URL getir")
    public String getCurrentUrl() {
        return Driver.webDriver.getCurrentUrl();
    }

    @Step("Sayfa URL'sine gider")
    public static void goToUrl() {
        Driver.webDriver.get("https://demoqa.com/automation-practice-form");
    }


}
