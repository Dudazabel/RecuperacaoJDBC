package org.example.repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import org.example.connection.ConnectionFactory;
import org.example.model.Alocacao;
import org.example.model.Incidente;
import org.example.model.Motorista;

public class FleetRepository {

    public Incidente registrarIncidente(Incidente incidente) throws SQLException{
        String query = "INSERT INTO Incidente(alocacao_id, descricao, gravidade, data_incidente) VALUES (?,?,?,?)";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)){

                stmt.setInt(1, incidente.getAlocacao_id());
                stmt.setString(2, incidente.getDescricao());
                stmt.setString(3, incidente.getGravidade());
                stmt.setDate(4, Date.valueOf(incidente.getData_incidente()));
                stmt.executeUpdate();
        }

        return incidente;
    }

    public Alocacao existeAlocacao(int id) throws SQLException{
        String query = "SELECT id, motorista_id, veiculo_id, data_inicio, data_fim FROM Alocacao WHERE id = ?";
        
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)){

                stmt.setInt(1, id);
                ResultSet rs = stmt.executeQuery();

                if(rs.next()){
                    int idAlocacao = rs.getInt("id");
                    int idMotorista = rs.getInt("motorista_id");
                    int idVeiculo = rs.getInt("veiculo_id");
                    LocalDate dataInicio = rs.getDate("data_inicio").toLocalDate();
                    LocalDate dataFim;
                    if(rs.getDate("data_fim") != null){
                        dataFim = rs.getDate("data_fim").toLocalDate();
                    }else{
                        dataFim = null;
                    }
                    

                    var alocacao = new Alocacao(idAlocacao,idMotorista, idVeiculo, dataInicio, dataFim);
                    return alocacao;
                }
        }

        return null;
    }

    public void alterarStatusVeiculo(int id) throws SQLException{
        String query = "UPDATE Veiculo SET status = 'MANUTENCAO' WHERE id = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)){

                stmt.setInt(1, id);
                stmt.executeUpdate();
            }
    }

    public void AtualizarAlocacaoMotorista(Alocacao alocacao) throws SQLException{
        String query = "UPDATE Alocacao SET motorista_id = ? WHERE id = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)){

                stmt.setInt(1, alocacao.getMotorista_id());
                stmt.setInt(2, alocacao.getId());
                stmt.executeUpdate();
            }
    }

    public void AtualizarAlocacaoDataFim(Alocacao alocacao) throws SQLException{
        String query = "UPDATE Alocacao SET data_fim = ? WHERE id = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)){

                stmt.setDate(1, Date.valueOf(alocacao.getData_fim()));
                stmt.setInt(2, alocacao.getId());
                stmt.executeUpdate();
            }
    }

    public Motorista existeMotorista(int id) throws SQLException{
        String query = "SELECT id, nome, cnh, ativo FROM Motorista WHERE id = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)){

                stmt.setInt(1, id);
                ResultSet rs = stmt.executeQuery();

                if(rs.next()){
                    int idMotorista = rs.getInt("id");
                    String nome = rs.getString("nome");
                    String cnh = rs.getString("cnh");
                    boolean ativo = rs.getBoolean("ativo");

                    var motorista = new Motorista(idMotorista, nome, cnh, ativo);
                    return motorista;
                }
        }

        return null;
    }

    public void deletarMotorista(int id) throws SQLException{
        String query = "DELETE FROM Motorista WHERE id = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)){

                stmt.setInt(1, id);
                stmt.executeUpdate();
            }
    }

    public Alocacao existeAlocacaoMotorista(int id_motorista) throws SQLException{
        String query = "SELECT id, motorista_id, veiculo_id, data_inicio, data_fim FROM Alocacao WHERE motorista_id = ?";
        
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)){

                stmt.setInt(1, id_motorista);
                ResultSet rs = stmt.executeQuery();

                if(rs.next()){
                    int idMotorista = rs.getInt("motorista_id");
                    int idVeiculo = rs.getInt("veiculo_id");
                    LocalDate dataInicio = rs.getDate("data_inicio").toLocalDate();
                    LocalDate dataFim = rs.getDate("data_fim").toLocalDate();

                    var alocacao = new Alocacao(idMotorista, idVeiculo, dataInicio, dataFim);
                    return alocacao;
                }
        }

        return null;
    }

}
