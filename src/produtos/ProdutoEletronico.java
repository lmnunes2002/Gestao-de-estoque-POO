package produtos;

import enums.StatusProduto;
import enums.UnidadeMedida;

public class ProdutoEletronico extends Produto implements Tributavel {
	private int garantiaMeses;

	public ProdutoEletronico() {
	}

	public ProdutoEletronico(String id, String nome, Double preco, Integer estoqueMinimo, UnidadeMedida unidade,
			StatusProduto status, Localizacao localizacao, int garantiaMeses) {
		super(id, nome, preco, estoqueMinimo, unidade, status, localizacao);
		this.garantiaMeses = garantiaMeses;
	}

	public int getGarantiaMeses() {
		return garantiaMeses;
	}

	public void setGarantiaMeses(int garantiaMeses) {
		this.garantiaMeses = garantiaMeses;
	}

	public double calcularImposto() {
		return this.getPreco() * 0.15;
	}

	@Override
	public String getDescricao() {
		return "";
	}
}
