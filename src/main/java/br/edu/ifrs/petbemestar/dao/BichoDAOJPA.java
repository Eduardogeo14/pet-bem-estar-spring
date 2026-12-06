package br.edu.ifrs.petbemestar.dao;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import br.edu.ifrs.petbemestar.dominio.Bicho;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
@Transactional
public class BichoDAOJPA implements BichoDAO{

	
	@PersistenceContext
	private EntityManager em;
	
	@Override
	public void salvar(Bicho bicho) {
		em.persist(bicho);
	}
	
	@Override
	public Bicho buscarPorId(Long id) {
		return em.find(Bicho.class, id);
	}
	
	@Override
	public List<Bicho> listarTodos(){
		return em.createQuery("Select b from Bicho b JOIN FETCH b.tutor ORDER BY b.nome", Bicho.class).getResultList();
	}
	
	@Override
	public void atualizar(Bicho bicho) {
		em.merge(bicho);
	}
	
	@Override
	public void remover(Long id) {
		
		Bicho bicho = em.find(Bicho.class, id);
		
		if(bicho != null) {
			em.remove(bicho);
		}
	}
	
	@Override
	public List<Bicho> buscarPorTutor(Long idTutor){
		return em.createQuery("Select b From Bicho b WHERE b.tutor.id = :idTutor", Bicho.class).setParameter("idTutor", idTutor).getResultList();
	}
	
	@Override
	public boolean temAtendimentos(Long idBicho) {
	    Long total = em.createQuery("SELECT COUNT(a) FROM Atendimento a WHERE a.bicho.id = :idBicho", Long.class)
	                   .setParameter("idBicho", idBicho)
	                   .getSingleResult();
	    return total > 0;
	}
	
}
