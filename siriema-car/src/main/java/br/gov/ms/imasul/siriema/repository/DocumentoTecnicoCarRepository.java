package br.gov.ms.imasul.siriema.repository;

import javax.persistence.EntityManager;

import br.gov.ms.sgi.crud.repository.BaseRepository;

public class DocumentoTecnicoCarRepository extends BaseRepository{

	private static final long serialVersionUID = -6954664465872179095L;

	public DocumentoTecnicoCarRepository(EntityManager em) {
		super(em);
	}
	
}
