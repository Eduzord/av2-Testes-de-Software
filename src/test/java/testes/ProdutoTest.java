package testes;

import static org.junit.Assert.assertEquals;

import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;
import org.openqa.selenium.Keys;

import pageObject.ProdutoPO;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ProdutoTest extends BaseTest{
	
	private static ProdutoPO produtoPage;
	
	@BeforeClass
	public static void prepararTestes() {
		produtoPage = new ProdutoPO(driver);
	}
	
	@Test
	public void TC001_naoDeveCriarProdutoComTodosCamposVazios(){
		produtoPage.abrirModalCadastro();
		produtoPage.cadastrarProduto("", "", "", "", "");
		
		String mensagem = produtoPage.obterMensagem();
		produtoPage.fecharModalCadastro();
		
		
		assertEquals(mensagem, "Todos os campos são obrigatórios para o cadastro!");
	}
	@Test
	public void TC002_naoDeveCriarProdutoComUmCampoPreenchido(){
		produtoPage.abrirModalCadastro2();
		produtoPage.cadastrarProduto("01", "", "", "", "");
		
		String mensagem = produtoPage.obterMensagem();
		produtoPage.fecharModalCadastro2();
		
		
		assertEquals(mensagem, "Todos os campos são obrigatórios para o cadastro!");
	}
	
	@Test
	public void TC003_naoDeveCriarProdutoComDoisCamposPreenchidos(){
		produtoPage.abrirModalCadastro2();
		produtoPage.cadastrarProduto("01", "Produto Teste", "", "", "");
		
		String mensagem = produtoPage.obterMensagem();
		
		produtoPage.fecharModalCadastro2();
		assertEquals(mensagem, "Todos os campos são obrigatórios para o cadastro!");
	}
	
	@Test
	public void TC004_naoDeveCriarProdutoComTresCamposPreenchidos(){
		produtoPage.abrirModalCadastro2();
		produtoPage.cadastrarProduto("01", "Produto Teste", "1", "", "");
		
		String mensagem = produtoPage.obterMensagem();
		produtoPage.fecharModalCadastro2();
		
		assertEquals(mensagem, "Todos os campos são obrigatórios para o cadastro!");
	}
	
	@Test
	public void TC005_naoDeveCriarProdutoComQuatroCamposPreenchidos(){
		produtoPage.abrirModalCadastro2();
		produtoPage.cadastrarProduto("01", "Produto Teste", "1", "100", "");
		
		
		String mensagem = produtoPage.obterMensagem();
		
		produtoPage.fecharModalCadastro2();
		
		assertEquals(mensagem, "Todos os campos são obrigatórios para o cadastro!");
	}
	
	@Test
	public void TC006_DeveCriarProdutoComTodosCamposPreenchidos(){
		produtoPage.abrirModalCadastro2();
		produtoPage.cadastrarProduto("01", "Produto Teste", "1", "100", "29/07/1997");
		
		produtoPage.fecharModalCadastro2();
		String codigoProduto = produtoPage.obterCodigoProduto();
		
		assertEquals(codigoProduto, "01");
	}

}
