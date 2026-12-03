package br.edu.ifrs.petbemestar.dominio;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;

@Entity
public class Atendimento {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull(message = "Escolha o bicho")
	@ManyToOne
	@JoinColumn(name = "bicho_id")
	private Bicho bicho;

	@NotNull(message = "Escolha o tipo de serviço")
	@Enumerated(EnumType.STRING)
	private TipoServicoEnum tipoServico;

	@NotNull(message = "Informe a data e hora")
	private LocalDateTime dataHora;

	@NotNull(message = "Informe o valor")
	private Double valor;

	@NotNull(message = "Informe a situação")
	@Enumerated(EnumType.STRING)
	private SituacaoAtendimentoEnum situacao;

	public Atendimento() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Bicho getBicho() {
		return bicho;
	}

	public void setBicho(Bicho bicho) {
		this.bicho = bicho;
	}

	public TipoServicoEnum getTipoServico() {
		return tipoServico;
	}

	public void setTipoServico(TipoServicoEnum tipoServico) {
		this.tipoServico = tipoServico;
	}

	public LocalDateTime getDataHora() {
		return dataHora;
	}

	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}

	public Double getValor() {
		return valor;
	}

	public void setValor(Double valor) {
		this.valor = valor;
	}

	public SituacaoAtendimentoEnum getSituacao() {
		return situacao;
	}

	public void setSituacao(SituacaoAtendimentoEnum situacao) {
		this.situacao = situacao;
	}
}