package com.adocaopets.projeto.Models;

import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdocaoService {

    @Autowired
    AdocaoDAO adocaoDao;

    @Autowired
    PetDAO pdao;

    @Autowired
    AdotanteService adotanteService;

    /** Cria um pedido pendente e deixa o pet indisponível. */
    @Transactional
    public void solicitarAdocao(int idPet, Adotante adotante) {
        Pet pet = pdao.obterPet(idPet);
        if (pet == null || !pet.isDisponivel()) {
            throw new IllegalArgumentException("Este pet não está disponível para adoção.");
        }

        Adocao adocao = new Adocao();
        adocao.setIdPet(idPet);
        adocao.setIdAdotante(adotanteService.obterOuInserir(adotante));
        adocao.setStatus(StatusAdocao.PENDENTE);
        adocao.setData(LocalDate.now());
        adocaoDao.inserirAdocao(adocao);
        pdao.atualizarDisponibilidade(idPet);
    }

    public List<Adocao> listarAdocao() {
        return adocaoDao.listarAdocao();
    }

    public List<Adocao> listarPorAdotante(int idAdotante) {
        return adocaoDao.listarPorAdotante(idAdotante);
    }

    @Transactional
    public void atualizarStatus(int id, StatusAdocao status) {
        Adocao adocao = adocaoDao.obterAdocao(id);
        if (adocao == null) {
            throw new IllegalArgumentException("Pedido não encontrado.");
        }
        if (status != StatusAdocao.CANCELADA && adocaoDao.existeOutraAtiva(adocao.getIdPet(), id)) {
            throw new IllegalArgumentException("Este pet já tem outro pedido pendente ou aprovado.");
        }
        adocaoDao.atualizarStatus(id, status);
        pdao.atualizarDisponibilidade(adocao.getIdPet());
    }

    @Transactional
    public void excluirAdocao(int id) {
        Adocao adocao = adocaoDao.obterAdocao(id);
        if (adocao != null) {
            adocaoDao.excluirAdocao(id);
            pdao.atualizarDisponibilidade(adocao.getIdPet());
        }
    }
}
