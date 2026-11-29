package com.adocaopets.projeto.Models;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdotanteService {

    @Autowired
    AdotanteDAO adao;

    @Autowired
    AdocaoDAO adocaoDao;

    @Autowired
    PetDAO pdao;

    public int inserirAdotante(Adotante a) {
        validar(a);
        if (adao.obterPorCpf(a.getCpf()) != null) {
            throw new IllegalArgumentException("Já existe um adotante com este CPF.");
        }
        return adao.inserirAdotante(a);
    }

    public Adotante obterAdotante(int id) {
        return adao.obterAdotante(id);
    }

    /** Usado no pedido de adoção: reaproveita o cadastro quando o CPF já existe. */
    public int obterOuInserir(Adotante a) {
        validar(a);
        Adotante existente = adao.obterPorCpf(a.getCpf());
        return existente != null ? existente.getId() : adao.inserirAdotante(a);
    }

    public List<Adotante> listarAdotante() {
        return adao.listarAdotante();
    }

    public void atualizarAdotante(Adotante a) {
        validar(a);
        Adotante mesmoCpf = adao.obterPorCpf(a.getCpf());
        if (mesmoCpf != null && mesmoCpf.getId() != a.getId()) {
            throw new IllegalArgumentException("Já existe um adotante com este CPF.");
        }
        adao.atualizarAdotante(a);
    }

    /** Exclui o adotante e os pedidos dele, liberando os pets. */
    @Transactional
    public void excluirAdotante(int id) {
        List<Adocao> adocoes = adocaoDao.listarPorAdotante(id);
        adao.excluirAdotante(id); // o banco exclui os pedidos junto (ON DELETE CASCADE)
        for (Adocao adocao : adocoes) {
            pdao.atualizarDisponibilidade(adocao.getIdPet());
        }
    }

    /** Confere os campos e deixa o CPF só com números. */
    private void validar(Adotante a) {
        if (a.getNome() == null || a.getNome().isBlank()) {
            throw new IllegalArgumentException("Informe o nome.");
        }
        String cpf = a.getCpf() == null ? "" : a.getCpf().replaceAll("[^0-9]", "");
        if (cpf.length() != 11) {
            throw new IllegalArgumentException("O CPF deve ter 11 números.");
        }
        a.setCpf(cpf);
        if (a.getTelefone() == null || a.getTelefone().isBlank()) {
            throw new IllegalArgumentException("Informe o telefone.");
        }
        if (a.getEmail() == null || !a.getEmail().contains("@")) {
            throw new IllegalArgumentException("Informe um e-mail válido.");
        }
    }
}
