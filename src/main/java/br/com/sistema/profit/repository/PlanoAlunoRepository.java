package br.com.sistema.profit.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.sistema.profit.model.Aluno;
import br.com.sistema.profit.model.PlanoAluno;

public interface PlanoAlunoRepository extends JpaRepository<PlanoAluno, Long> {

	Optional<PlanoAluno> findByPlanoIdAndAlunoId(Long planoId, Long alunoId);

	List<PlanoAluno> findByAluno(Aluno aluno);

	boolean existsByPlanoIdAndAlunoId(Long planoId, Long alunoId);
	
}