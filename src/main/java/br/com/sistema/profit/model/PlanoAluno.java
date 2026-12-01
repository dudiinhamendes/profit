package br.com.sistema.profit.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "plano_aluno")
@Getter
@Setter

public class PlanoAluno {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "plano_id", nullable = false)
	private Plano plano;
	
	@ManyToOne
	@JoinColumn(name = "aluno_id", nullable = false) 
	private Aluno aluno;
	
	private LocalDate dataInicio;
	
}