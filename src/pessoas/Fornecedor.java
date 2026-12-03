package pessoas;

import java.util.ArrayList;
import java.util.List;

import notasfiscais.NotaCompra;
import produtos.Produto;
import service.Estoque;

public class Fornecedor extends Pessoa{
	private String cnpj;
    private int prazoEntregaDias;
    
    private List<Produto> produtosFornecidos = new ArrayList<>();
    
	public Fornecedor() {
	}

	public Fornecedor(String id, String nome, String email, String cnpj, int prazoEntregaDias) {
		super(id, nome, email);
		this.cnpj = cnpj;
		this.prazoEntregaDias = prazoEntregaDias;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public int getPrazoEntregaDias() {
		return prazoEntregaDias;
	}

	public void setPrazoEntregaDias(int prazoEntregaDias) {
		this.prazoEntregaDias = prazoEntregaDias;
	}

	public List<Produto> getProdutosFornecidos() {
		return produtosFornecidos;
	}

	public void adicionarProdutoFornecido(Produto produto) {
		this.produtosFornecidos.add(produto);
	}
	
	public void removerProdutoFornecido(Produto produto) {
		this.produtosFornecidos.remove(produto);
	}
	
	public NotaCompra fornecer(String numero, Estoque estoque, Produto produto, int quantidade, double precoCusto) {
	    if (!produtosFornecidos.contains(produto)) {
	        throw new IllegalArgumentException("Este fornecedor não fornece o produto: " + produto.getNome());
	    }
	    NotaCompra nota = new NotaCompra(numero, this);
	    nota.adicionarItem(produto, quantidade, precoCusto);
	    estoque.processarNota(nota);
	    return nota;
	}
	
	@Override
	public String getDocumento() {
		return "Fornecedor: " + super.getNome() + " (CNPJ: " + getCnpj() + ")" + "\nE-mail: " + super.getEmail();
	}
}
