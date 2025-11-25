package com.senac.workshopadminconfig.model.DAO;

import com.senac.workshopadminconfig.model.Endereco;
import jakarta.persistence.EntityManager;

public class EnderecoDAO {

    private EntityManager entityManager;
    public EnderecoDAO(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void salvar(Endereco endereco) {
        entityManager.getTransaction().begin();

        entityManager.persist(endereco);
        entityManager.getTransaction().commit();


    }

}
