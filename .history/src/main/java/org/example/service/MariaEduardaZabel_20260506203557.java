package org.example.service;

import java.sql.SQLException;
import java.util.List;

import org.example.model.Alocacao;
import org.example.model.Incidente;
import org.example.model.Motorista;
import org.example.model.RelatorioIncidente;
import org.example.model.Veiculo;
import org.example.repository.FleetRepository;

public class FleetServiceImpl implements FleetService {

    FleetRepository repository = new FleetRepository();

    @Override
    public Incidente registrarIncidente(Incidente incidente) throws SQLException {
        Alocacao alocacaoExiste = repository.existeAlocacao(incidente.getAlocacao_id());

        if(alocacaoExiste == null){
            throw new RuntimeException("Alocação não encontrada ou inválida");
        }

        if("ALTA".equals(incidente.getGravidade())){
            repository.alterarStatusVeiculo(alocacaoExiste.getVeiculo_id());
        }
        
        return repository.registrarIncidente(incidente);
    }

    @Override
    public Alocacao atualizarAlocacao(Alocacao alocacao) throws SQLException {
        Alocacao alocacaoExiste = repository.existeAlocacao(alocacao.getId());

        if(alocacaoExiste == null){
            throw new RuntimeException("Registro de alocação não localizado para atualização");
        }

        if(alocacaoExiste.getData_fim() != null){
            repository.AtualizarAlocacaoDataFim(alocacao);
        }else{
            repository.AtualizarAlocacaoMotorista(alocacao);
        }

        return alocacao;
    }

    @Override
    public void excluirMotorista(Integer id) throws SQLException {
        Motorista motorista = repository.existeMotorista(id);

        if(motorista == null){
            throw new RuntimeException("Motorista inexistente");
        }

        Alocacao alocacaoMotorista = repository.existeAlocacaoMotorista(motorista.getId());

        if(alocacaoMotorista != null){
            throw new RuntimeException("Motorista possui alocações ativas e não pode ser excluído");
        }

        repository.deletarMotorista(id);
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
