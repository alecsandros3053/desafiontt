package br.com.testePratico.maps;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PracticeFormMap {
    @FindBy(id = "firstName")
    public WebElement inpFirstName;
    
    @FindBy(id = "lastName")
    public WebElement inpLastName;
    
    @FindBy(id = "userEmail")
    public WebElement inpUserEmail;
    
    @FindBy(xpath = "//input[@value='Male']/following-sibling::label")
    public WebElement optGenderMale;
    
    @FindBy(id = "userNumber")
    public WebElement inpUserNumber;
    
    @FindBy(id = "dateOfBirthInput")
    public WebElement inpDateOfBirth;
    
    @FindBy(id = "subjectsInput")
    public WebElement inpSubjects;
    
    @FindBy(xpath = "//label[text()='Sports']")
    public WebElement optHobbiesSports;
    
    @FindBy(id = "uploadPicture")
    public WebElement inpUploadPicture;
    
    @FindBy(id = "currentAddress")
    public WebElement inpCurrentAddress;
    
    @FindBy(id = "state")
    public WebElement slcState;
    
    @FindBy(id = "city")
    public WebElement slcCity;
    
    @FindBy(id = "submit")
    public WebElement btnSubmit;
    
    @FindBy(id = "example-modal-sizes-title-lg")
    public WebElement txtModalTitle;
    
    @FindBy(xpath = "//table//tbody")
    public WebElement tableModalBody;
}

