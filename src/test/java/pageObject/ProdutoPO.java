package pageObject;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProdutoPO extends BasePO {
	
	public ProdutoPO(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id = "codigo")
	public WebElement inputCodigo;
	
	@FindBy(id = "nome")
	public WebElement inputNome;
	
	@FindBy(id = "quantidade")
	public WebElement inputQuantidade;
	
	@FindBy(id = "valor")
	public WebElement inputValor;
	
	@FindBy(id = "data")
	public WebElement inputData;
	
	@FindBy(id = "btn-adicionar")
	public WebElement botaoCriar;
	
	@FindBy(id = "btn-salvar")
	public WebElement botaoSalvar;
	
	@FindBy(id = "btn-sair")
	public WebElement botaoSair;
	
	@FindBy(id = "mensagem")
	public WebElement spanMensagem;
	
	@FindBy(css = "body > div > div:nth-child(2) > table > tbody > tr > td:nth-child(1)")
	public WebElement codigoProduto;
	
	public String obterMensagem() {
		return this.spanMensagem.getText();
	}
	
	public String obterCodigoProduto() {
		return this.codigoProduto.getText();
	}
	
	public void escrever(WebElement input, String texto) {
		input.clear();
		input.sendKeys(texto + Keys.TAB);
	}
	
	public String obterTituloPagina() {
		return driver.getTitle();
	}
	
	public void abrirModalCadastro() {
		botaoCriar.click();
		botaoCriar.click();
		
	}
	public void abrirModalCadastro2() {
		botaoCriar.click();
		
		
	}
	public void fecharModalCadastro() {
		botaoSair.click();
		botaoSair.click();
		
	}
	public void fecharModalCadastro2() {
		botaoSair.click();
		
		
	}
	
	public void cadastrarProduto(String codigo, String nome, String quantidade, String valor, String dataCadastro) {
		escrever(inputCodigo, codigo);
		escrever(inputNome, nome);
		escrever(inputQuantidade, quantidade);
		escrever(inputValor, valor);
		escrever(inputData, dataCadastro);
		botaoSalvar.click();
		botaoSalvar.click();
	}

}
