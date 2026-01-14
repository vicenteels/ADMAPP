package br.com.adminfo.model;

public enum Sabor {

	ADOCICADA("Adocicada"), 
	AMARGA("Amarga"),
	FORTE("Forte"),
	FRUTADA("Frutada"),
	ENERGETICO("SaBOR Energetico");
	
	private String descricao;
	
	Sabor(String descricao){
		this.descricao = descricao;
	}
	
	public String getDescricao() {
		return descricao;
	}
	
}
