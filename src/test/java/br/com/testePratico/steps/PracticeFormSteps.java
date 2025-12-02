package br.com.testePratico.steps;

import br.com.testePratico.core.Driver;
import br.com.testePratico.enums.Browser;
import br.com.testePratico.pages.PracticeFormPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public class PracticeFormSteps {
    PracticeFormPage practiceFormPage;
    String imagePath;

    @Before("@practiceForm")
    public void iniciaNavegador(Scenario cenario) {
        new Driver(Browser.CHROME);
        Driver.setNomeCenario(cenario.getName());
        Driver.criaDiretorio();
        imagePath = new File("src/test/resources/test-image.jpg").getAbsolutePath();
    }

    @After("@practiceForm")
    public void fechaNavegador(Scenario cenario) throws IOException {
        if (Driver.getDriver() != null) {
            if (cenario.isFailed()) {
                Driver.printScreen("erro no cenario");
            }
            Driver.getDriver().quit();
        }
    }

    @Dado("que estou na página do formulário de prática")
    public void queEstouNaPaginaDoFormularioDePratica() {
        String url = "https://demoqa.com/automation-practice-form";
        Driver.getDriver().get(url);
        practiceFormPage = new PracticeFormPage();
    }

    @Quando("preencho o formulário com os seguintes dados:")
    public void preenchoOFormularioComOsSeguintesDados(Map<String, String> dados) {
        practiceFormPage
                .setFirstName(dados.get("Nome"))
                .setLastName(dados.get("Sobrenome"))
                .setEmail(dados.get("Email"))
                .selectGender(dados.get("Gênero"))
                .setPhoneNumber(dados.get("Telefone"))
                .setDateOfBirth(dados.get("DataNascimento"))
                .setSubjects(dados.get("Matéria"))
                .selectHobbies(dados.get("Hobbies"))
                .setCurrentAddress(dados.get("Endereço"))
                .selectState(dados.get("Estado"))
                .selectCity(dados.get("Cidade"));
    }

    @E("faço upload de uma imagem")
    public void facoUploadDeUmaImagem() {
        practiceFormPage.uploadFile(imagePath);
    }

    @E("submeto o formulário")
    public void submetoOFormulario() {
        practiceFormPage.clickSubmit();
    }

    @Entao("o modal de sucesso deve ser exibido")
    public void oModalDeSucessoDeveSerExibido() {
        Assert.assertTrue("Modal de sucesso deve estar visível",
                practiceFormPage.isModalVisible());
        Assert.assertEquals("Thanks for submitting the form",
                practiceFormPage.getModalTitle());
    }

    @E("devo validar que os dados preenchidos estão corretos na tabela do modal")
    public void devoValidarQueOsDadosPreenchidosEstaoCorretosNaTabelaDoModal() {
        Assert.assertEquals("João da Silva",
                practiceFormPage.getValueFromModalTable("Student Name"));
        Assert.assertEquals("joao@email.com",
                practiceFormPage.getValueFromModalTable("Student Email"));
        Assert.assertEquals("Male",
                practiceFormPage.getValueFromModalTable("Gender"));
        Assert.assertEquals("9999999999",
                practiceFormPage.getValueFromModalTable("Mobile"));
        Assert.assertEquals("10 October,1990",
                practiceFormPage.getValueFromModalTable("Date of Birth"));
        Assert.assertEquals("Maths",
                practiceFormPage.getValueFromModalTable("Subjects"));
        Assert.assertEquals("Sports",
                practiceFormPage.getValueFromModalTable("Hobbies"));
        Assert.assertEquals("Rua dos Testes, 123",
                practiceFormPage.getValueFromModalTable("Address"));
        Assert.assertEquals("NCR Delhi",
                practiceFormPage.getValueFromModalTable("State and City"));
    }
}

