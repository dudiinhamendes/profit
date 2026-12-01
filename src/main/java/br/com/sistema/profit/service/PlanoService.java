package br.com.sistema.profit.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import br.com.sistema.profit.model.Aluno;
import br.com.sistema.profit.model.Plano;
import br.com.sistema.profit.model.PlanoAluno;
import br.com.sistema.profit.model.Usuario;
import br.com.sistema.profit.repository.PlanoAlunoRepository;
import br.com.sistema.profit.repository.PlanoRepository;
import br.com.sistema.profit.security.FoiEncontradoException;
import br.com.sistema.profit.security.NaoEncontradoException;
import jakarta.transaction.Transactional;

@Service
public class PlanoService {
	
	private PlanoRepository planoRepository;
	private PlanoAlunoRepository planoAlunoRepository;
	
	public PlanoService(PlanoRepository planoRepository, PlanoAlunoRepository planoAlunoRepository) {
		this.planoRepository = planoRepository;
		this.planoAlunoRepository = planoAlunoRepository;
	}

	
	public List<Plano>listar(){
		
		return planoRepository.findAll();
	}


	public Plano buscarPorId(Long id) throws NaoEncontradoException {
		return planoRepository.findById(id)
				.orElseThrow(() -> new NaoEncontradoException("Plano não encontrado: " + id));
	}
	
	public List<Plano> buscarPorAluno(Aluno aluno) {
		
		List<PlanoAluno> planoAlunos = planoAlunoRepository.findByAluno(aluno);
		return planoAlunos.stream()
				.map(PlanoAluno::getPlano)
				.toList();
		
	}
	
	public void deletar(Long id) {
		planoRepository.deleteById(id);
	}
	
	
	public Long salvar(Plano plano) throws FoiEncontradoException, NaoEncontradoException{ 
		
		boolean existePlanoComMesmoNome = planoRepository.existsByNome(plano.getNome());
		
		if (plano.getId() == null && existePlanoComMesmoNome) {
			throw new FoiEncontradoException("Já existe um plano cadastrado com este nome.");
		}
		
		return planoRepository.save(plano).getId();	 
	}


	@Transactional 
	public void removerAluno(Long idPlano, Long idAluno) {
		Optional<PlanoAluno> planoAluno = planoAlunoRepository.findByPlanoIdAndAlunoId(idPlano, idAluno);
		planoAluno.ifPresent(planoAlunoRepository::delete);
	}
	
}
