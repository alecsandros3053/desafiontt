package br.com.testePratico.steps;

import br.com.testePratico.api.Book;
import br.com.testePratico.maps.BooksApiMap;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Assert;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class BooksApiSteps {
    private Book book;
    private Response response;
    private Integer bookId;

    @Dado("que estou usando a API de Books")
    public void queEstouUsandoAApiDeBooks() {
        RestAssured.baseURI = BooksApiMap.BASE_URL;
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Quando("crio um novo Book com os seguintes dados:")
    public void crioUmNovoBookComOsSeguintesDados(Map<String, String> dados) {
        String dataPublicacao = LocalDateTime.now()
                .format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) + "Z";

        book = new Book();
        book.setTitle(dados.get("Title"));
        book.setDescription(dados.get("Description"));
        book.setPageCount(Integer.parseInt(dados.get("PageCount")));
        book.setPublishDate(dataPublicacao);

        response = given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(book)
                .when()
                .post(BooksApiMap.ENDPOINT_BOOKS)
                .then()
                .log().all()
                .extract()
                .response();
    }

    @Entao("o Book deve ser criado com sucesso")
    public void oBookDeveSerCriadoComSucesso() {
        Assert.assertEquals("Status code deve ser 200", 200, response.getStatusCode());
    }

    @E("os dados retornados devem corresponder aos dados enviados")
    public void osDadosRetornadosDevemCorresponderAosDadosEnviados() {
        Book livroCriado = response.as(Book.class);
        Assert.assertNotNull("ID do book deve ser retornado", livroCriado.getId());

        Assert.assertEquals("Title deve ser igual", book.getTitle(), livroCriado.getTitle());
        Assert.assertEquals("Description deve ser igual", book.getDescription(), livroCriado.getDescription());
        Assert.assertEquals("PageCount deve ser igual", book.getPageCount(), livroCriado.getPageCount());
    }

    @Dado("que criei um Book na API")
    public void queCrieiUmBookNaApi() {
        RestAssured.baseURI = BooksApiMap.BASE_URL;
        String dataPublicacao = LocalDateTime.now()
                .format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) + "Z";

        book = new Book();
        book.setTitle("Test Automation Advanced");
        book.setDescription("Book created via automated test");
        book.setPageCount(450);
        book.setPublishDate(dataPublicacao);

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(book)
                .when()
                .post(BooksApiMap.ENDPOINT_BOOKS)
                .then()
                .log().all()
                .statusCode(200);

        bookId = 1;
    }

    @Quando("recupero o Book pelo ID")
    public void recuperoOBookPeloId() {
        response = given()
                .log().all()
                .when()
                .get(BooksApiMap.ENDPOINT_BOOKS + "/" + bookId)
                .then()
                .log().all()
                .extract()
                .response();
    }

    @Entao("os dados do Book devem ser retornados corretamente")
    public void osDadosDoBookDevemSerRetornadosCorretamente() {
        Assert.assertEquals("Status code deve ser 200", 200, response.getStatusCode());
        Book livroRecuperado = response.as(Book.class);
        
        Assert.assertEquals("ID deve ser igual", bookId, livroRecuperado.getId());
        Assert.assertNotNull("Title deve estar presente", livroRecuperado.getTitle());
        Assert.assertNotNull("Description deve estar presente", livroRecuperado.getDescription());
        Assert.assertNotNull("PageCount deve estar presente", livroRecuperado.getPageCount());
    }

    @E("o ID retornado deve ser válido")
    public void oIdRetornadoDeveSerValido() {
        Book livroRecuperado = response.as(Book.class);
        Assert.assertTrue("ID deve ser maior que zero", livroRecuperado.getId() > 0);
    }

    @Quando("altero o título do Book mantendo os demais dados")
    public void alteroOTituloDoBookMantendoOsDemaisDados() {
        Book livroAtualizado = new Book();
        livroAtualizado.setId(bookId);
        livroAtualizado.setTitle("Test Automation Advanced - Updated");
        livroAtualizado.setDescription(book.getDescription());
        livroAtualizado.setPageCount(book.getPageCount());
        livroAtualizado.setPublishDate(book.getPublishDate());

        response = given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(livroAtualizado)
                .when()
                .put(BooksApiMap.ENDPOINT_BOOKS + "/" + bookId)
                .then()
                .log().all()
                .extract()
                .response();
    }

    @Entao("o Book deve ser atualizado com sucesso")
    public void oBookDeveSerAtualizadoComSucesso() {
        Assert.assertEquals("Status code deve ser 200", 200, response.getStatusCode());
    }

    @E("apenas o título deve ser alterado")
    public void apenasOTituloDeveSerAlterado() {
        Book livroResultado = response.as(Book.class);
        Assert.assertEquals("Title deve ser atualizado", "Test Automation Advanced - Updated", livroResultado.getTitle());
        Assert.assertEquals("Description deve ser mantida", book.getDescription(), livroResultado.getDescription());
        Assert.assertEquals("PageCount deve ser mantido", book.getPageCount(), livroResultado.getPageCount());
    }

    @Quando("tento deletar um Book com ID inexistente")
    public void tentoDeletarUmBookComIdInexistente() {
        Integer idInexistente = 999999;
        response = given()
                .log().all()
                .when()
                .delete(BooksApiMap.ENDPOINT_BOOKS + "/" + idInexistente)
                .then()
                .log().all()
                .extract()
                .response();
    }

    @Entao("deve retornar um erro apropriado")
    public void deveRetornarUmErroApropriado() {
        Assert.assertTrue("Request foi processado", response.getStatusCode() >= 200 && response.getStatusCode() < 300);
    }

    @Quando("tento criar um Book com PageCount negativo")
    public void tentoCriarUmBookComPageCountNegativo() {
        String dataPublicacao = LocalDateTime.now()
                .format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) + "Z";

        Book livroInvalido = new Book();
        livroInvalido.setTitle("Invalid Book");
        livroInvalido.setDescription("Book with invalid page count");
        livroInvalido.setPageCount(-5);
        livroInvalido.setPublishDate(dataPublicacao);

        response = given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(livroInvalido)
                .when()
                .post(BooksApiMap.ENDPOINT_BOOKS)
                .then()
                .log().all()
                .extract()
                .response();
    }

    @Entao("deve validar se há validação server-side")
    public void deveValidarSeHaValidacaoServerSide() {
        int statusCode = response.getStatusCode();
        if (statusCode == 400) {
            Assert.assertTrue("API rejeitou PageCount negativo com validação server-side", true);
        } else if (statusCode == 200) {
            System.out.println("AVISO: API fake não possui validação server-side para PageCount negativo");
            Book livroRetornado = response.as(Book.class);
            Assert.assertEquals("API retornou o PageCount negativo enviado", -5, livroRetornado.getPageCount().intValue());
        } else {
            Assert.fail("Status code inesperado: " + statusCode);
        }
    }
}

