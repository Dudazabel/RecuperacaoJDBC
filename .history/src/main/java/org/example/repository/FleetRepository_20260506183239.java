package org.example.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.example.connection.ConnectionFactory;
import org.example.model.Incidente;

public class FleetRepository {

    public Incidente registrarIncidente(Incidente incidente) throws SQLException{
        String query = "INSERT INTO Incidente(alocacao_id, descricao, gravidade, data_incidente) VALUES (?,?,?,?)";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(query)){

                stmt.setInt(1, incidente.getAlocacao_id());
                stmt.setString(2, incidente.getDescricao());
                stmt.setString(3, incidente.getGravidade());
                stmt.setDate(parameterIndex, x);(4, incidente.valueOf.getData_incidente());
            }
    }

}
