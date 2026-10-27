package service;

import dto.EmpregadoDTO;
import model.Empregado;
import java.util.ArrayList;
import java.util.List;

public class EmpregadoService {
    private final List<Empregado> empregados = new ArrayList<>();
    private int proximoId = 1;

    public synchronized List<EmpregadoDTO> listar(){
        return empregados.stream().map(this::paraDTO).toList();
    }

    public synchronized EmpregadoDTO cadastrar(EmpregadoDTO dados){
        if(dados == null || dados.nome() == null || dados.nome().isBlank()
            || dados.cargo() == null || dados.cargo().isBlank()){
            throw new IllegalArgumentException("Nome e cargo são obrigatórios.");
        }
        if(!Double.isFinite(dados.salario()) || dados.salario() <= 0){
            throw new IllegalArgumentException("Salário deve ser maior que zero.");
        }

        Empregado empregado = new Empregado(proximoId++, dados.nome().trim(), dados.cargo().trim(), dados.salario());
        empregados.add(empregado);
        return paraDTO(empregado);
    }

    private EmpregadoDTO paraDTO(Empregado empregado){
        return new EmpregadoDTO(empregado.getId(), empregado.getNome(), empregado.getCargo(), empregado.getSalario());
    }
}
