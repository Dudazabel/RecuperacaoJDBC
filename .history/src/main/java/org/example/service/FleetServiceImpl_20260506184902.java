package org.example.service;

import org.example.model.*;

import java.sql.SQLException;
import java.util.List;

import org.example.repository.FleetRepository;

public class FleetServiceImpl implements FleetService {

    FleetRepository repository = new FleetRepository();

    @Override
    public Incidente registrarIncidente(Incidente incidente) throws SQLException {
        Boolean alocacaoExiste = repository.existeAlocacao(incidente.getAlocacao_id());

        if(alocacaoExiste == false){
            throw new RuntimeException("Registro de alocação não localizado para atualização");
        }

        if(incidente.getGravidade() == "ALTA"){
            repository.alterarStatusVeiculo();
        }

        return repository.registrarIncidente(incidente;)
    }

    @Override
    public Alocacao atualizarAlocacao(Alocacao alocacao) throws SQLException {
        return null;
    }

    @Override
    public void excluirMotorista(Integer id) throws SQLException {

    }

    @Override
    public List<RelatorioIncidente> relatorioIncidentes() throws SQLException {
        return List.of();
    }

    @Override
    public List<Veiculo> buscarVeiculosPorIds(List<Integer> ids) throws SQLException {
        return List.of();
    }

    @Override
    public List<Motorista> buscarMotoristasPorNome(String nome) throws SQLException {
        return List.of();
    }
}
