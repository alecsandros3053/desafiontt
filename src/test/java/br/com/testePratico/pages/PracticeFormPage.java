package br.com.testePratico.pages;

import br.com.testePratico.core.Driver;
import br.com.testePratico.maps.PracticeFormMap;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class PracticeFormPage {
    PracticeFormMap practiceFormMap;

    public PracticeFormPage() {
        practiceFormMap = new PracticeFormMap();
        PageFactory.initElements(Driver.getDriver(), practiceFormMap);
    }

    public PracticeFormPage setFirstName(String firstName) {
        Driver.visibilityOf(practiceFormMap.inpFirstName);
        practiceFormMap.inpFirstName.sendKeys(firstName);
        return this;
    }

    public PracticeFormPage setLastName(String lastName) {
        practiceFormMap.inpLastName.sendKeys(lastName);
        return this;
    }

    public PracticeFormPage setEmail(String email) {
        practiceFormMap.inpUserEmail.sendKeys(email);
        return this;
    }

    public PracticeFormPage selectGender(String gender) {
        if ("Male".equalsIgnoreCase(gender)) {
            scrollToElement(practiceFormMap.optGenderMale);
            aguardar(500);
            clickWithFallback(practiceFormMap.optGenderMale);
        }
        return this;
    }

    public PracticeFormPage setPhoneNumber(String phoneNumber) {
        practiceFormMap.inpUserNumber.sendKeys(phoneNumber);
        return this;
    }

    public PracticeFormPage setDateOfBirth(String day, String month, String year) {
        Driver.visibilityOf(practiceFormMap.inpDateOfBirth);
        practiceFormMap.inpDateOfBirth.click();
        aguardar(500);
        
        WebElement selectMes = Driver.getDriver().findElement(By.className("react-datepicker__month-select"));
        selectMes.click();
        String valorMes = String.valueOf(Integer.parseInt(month) - 1);
        selectMes.findElement(By.xpath(".//option[@value='" + valorMes + "']")).click();
        
        WebElement selectAno = Driver.getDriver().findElement(By.className("react-datepicker__year-select"));
        selectAno.click();
        selectAno.findElement(By.xpath(".//option[@value='" + year + "']")).click();
        
        aguardar(500);
        
        String xpathDia = "//div[contains(@class, 'react-datepicker__day') and not(contains(@class, 'react-datepicker__day--outside-month')) and text()='" + day + "']";
        WebElement elementoDia = Driver.getDriver().findElement(By.xpath(xpathDia));
        elementoDia.click();
        
        return this;
    }

    public PracticeFormPage setDateOfBirth(String date) {
        String[] partes = date.split(" de ");
        if (partes.length == 3) {
            String dia = partes[0].trim();
            String nomeMes = partes[1].trim();
            String ano = partes[2].trim();
            
            String[] meses = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
                    "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};
            int numeroMes = 1;
            for (int i = 0; i < meses.length; i++) {
                if (meses[i].equalsIgnoreCase(nomeMes)) {
                    numeroMes = i + 1;
                    break;
                }
            }
            
            return setDateOfBirth(dia, String.valueOf(numeroMes), ano);
        }
        return this;
    }

    public PracticeFormPage setSubjects(String subject) {
        Driver.visibilityOf(practiceFormMap.inpSubjects);
        practiceFormMap.inpSubjects.click();
        practiceFormMap.inpSubjects.sendKeys(subject);
        aguardar(1000);
        practiceFormMap.inpSubjects.sendKeys(Keys.ENTER);
        return this;
    }

    public PracticeFormPage selectHobbies(String hobby) {
        if ("Sports".equalsIgnoreCase(hobby)) {
            practiceFormMap.optHobbiesSports.click();
        }
        return this;
    }

    public PracticeFormPage uploadFile(String filePath) {
        practiceFormMap.inpUploadPicture.sendKeys(filePath);
        return this;
    }

    public PracticeFormPage setCurrentAddress(String address) {
        practiceFormMap.inpCurrentAddress.sendKeys(address);
        return this;
    }

    public PracticeFormPage selectState(String state) {
        WebElement elementoEstado = Driver.getDriver().findElement(By.id("state"));
        scrollToElement(elementoEstado);
        aguardar(500);
        
        elementoEstado.click();
        aguardar(1500);
        
        String xpathEstado = "//div[contains(@id, 'react-select-3-option') and text()='" + state + "']";
        WebElement opcaoEstado = Driver.getDriver().findElement(By.xpath(xpathEstado));
        opcaoEstado.click();
        
        return this;
    }

    public PracticeFormPage selectCity(String city) {
        aguardar(1000);
        
        WebElement elementoCidade = Driver.getDriver().findElement(By.id("city"));
        elementoCidade.click();
        aguardar(1500);
        
        String xpathCidade = "//div[contains(@id, 'react-select-4-option') and text()='" + city + "']";
        WebElement opcaoCidade = Driver.getDriver().findElement(By.xpath(xpathCidade));
        opcaoCidade.click();
        
        return this;
    }

    public PracticeFormPage clickSubmit() {
        practiceFormMap.btnSubmit.click();
        return this;
    }

    public boolean isModalVisible() {
        try {
            Driver.visibilityOf(practiceFormMap.txtModalTitle);
            return true;
        } catch (Exception ignored) {
            return false;
        }
    }

    private void scrollToElement(WebElement element) {
        ((JavascriptExecutor) Driver.getDriver())
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    private void clickWithFallback(WebElement element) {
        try {
            element.click();
        } catch (Exception e) {
            ((JavascriptExecutor) Driver.getDriver())
                    .executeScript("arguments[0].click();", element);
        }
    }

    private void aguardar(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public String getModalTitle() {
        Driver.visibilityOf(practiceFormMap.txtModalTitle);
        return practiceFormMap.txtModalTitle.getText();
    }

    public String getModalTableContent() {
        Driver.visibilityOf(practiceFormMap.tableModalBody);
        return practiceFormMap.tableModalBody.getText();
    }

    public String getValueFromModalTable(String label) {
        List<WebElement> linhas = practiceFormMap.tableModalBody.findElements(By.tagName("tr"));
        for (WebElement linha : linhas) {
            List<WebElement> celulas = linha.findElements(By.tagName("td"));
            if (celulas.size() == 2 && celulas.get(0).getText().equals(label)) {
                return celulas.get(1).getText();
            }
        }
        return null;
    }
}

