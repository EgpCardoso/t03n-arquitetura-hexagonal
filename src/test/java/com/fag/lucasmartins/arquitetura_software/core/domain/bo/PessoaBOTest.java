package com.fag.lucasmartins.arquitetura_software.core.domain.bo;

import com.fag.lucasmartins.arquitetura_software.core.domain.exceptions.DomainException;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PessoaBOTest {

    @Test
    void deveGerarIdEValidarCadastroQuandoPessoaForValida() {
        PessoaBO pessoaBO = criarPessoaValida();

        assertDoesNotThrow(pessoaBO::prepararParaCadastro);
        assertNotNull(pessoaBO.getId());
    }

    @Test
    void deveLancarExcecaoQuandoPessoaForMenorDeIdade() {
        PessoaBO pessoaBO = criarPessoaValida();
        pessoaBO.setDataNascimento(LocalDate.now().minusYears(17));

        assertThrows(DomainException.class, pessoaBO::prepararParaCadastro);
    }

    @Test
    void deveLancarExcecaoQuandoCpfNaoTiverOnzeCaracteres() {
        PessoaBO pessoaBO = criarPessoaValida();
        pessoaBO.setCpf("123");

        assertThrows(DomainException.class, pessoaBO::prepararParaCadastro);
    }

    @Test
    void deveLancarExcecaoQuandoEmailNaoTiverArroba() {
        PessoaBO pessoaBO = criarPessoaValida();
        pessoaBO.setEmail("emailinvalido.com");

        assertThrows(DomainException.class, pessoaBO::prepararParaCadastro);
    }

    @Test
    void deveLancarExcecaoQuandoTelefoneNaoTiverOnzeCaracteres() {
        PessoaBO pessoaBO = criarPessoaValida();
        pessoaBO.setTelefone("4199999");

        assertThrows(DomainException.class, pessoaBO::prepararParaCadastro);
    }

    private PessoaBO criarPessoaValida() {
        PessoaBO pessoaBO = new PessoaBO();
        pessoaBO.setNomeCompleto("Lucas Martins");
        pessoaBO.setCpf("12345678901");
        pessoaBO.setDataNascimento(LocalDate.now().minusYears(18));
        pessoaBO.setEmail("lucas@teste.com");
        pessoaBO.setTelefone("41999999999");
        return pessoaBO;
    }
}
