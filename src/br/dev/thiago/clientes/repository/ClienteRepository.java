package br.dev.thiago.clientes.repository;

import br.dev.thiago.clientes.model.Cliente;

import javax.sound.midi.Patch;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;

public class ClienteRepository {

    private Cliente cliente;

    public void cadastrar(){
        // Obter o caminho para o arquivo
        Path arquivo = Path.of("C:\\Users\\25203656\\ds1m\\clientes\\clientes.csv");
        try {
            Files.writeString(arquivo, "Senai Jandira", StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Erro ao abrir o arquivo!!");
            System.out.println(e.getMessage());
        }

    }

    public void excluir(){

    }

    public void listar(){

    }

    public void exibirPorid(){

    }

    public void atualizar(){

    }

}
