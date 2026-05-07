package org.example.repository;

import java.sql.SQLException;

import org.example.model.Incidente;

public class FleetRepository {

    public Incidente registrarIncidente(Incidente incidente) throws SQLException{
        String query = "INSERT INTO Incidente(
                                    alocacao_id, 
                                    descricao, 
                                    gravidade, 
                                    data_incidente) 
                        VALUES (?,?,?,?)";
    }

}
