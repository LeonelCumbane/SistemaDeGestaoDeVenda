package netcusoft.gestao_vendav2.model.repositorio.impl;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;
import netcusoft.gestao_vendav2.dao.ConnectionBD;
import netcusoft.gestao_vendav2.model.entidade.Permissao;
import netcusoft.gestao_vendav2.model.entidade.PermissaoUsuario;

public class PermissaoRepositorioImpl  extends CrudRepositorioImpl{
    
    public PermissaoRepositorioImpl() {
        super(Permissao.class);
    }
    public Optional<Permissao> buscarPeloNome(String nome) throws SQLException {
    String sql = "SELECT id, nome, descricao FROM permissao WHERE nome = ?";
    try (Connection con = ConnectionBD.conect();
         PreparedStatement pst = con.prepareStatement(sql)) {
        pst.setString(1, nome);
        try (ResultSet rs = pst.executeQuery()) {
            if (rs.next()) {
                Permissao p = new Permissao();
                p.setId(rs.getLong("id"));
                p.setNome(rs.getString("nome"));
                p.setDescricao(rs.getString("descricao"));
                return Optional.of(p);
            }
        }
    } catch (IOException | SQLException e) {
        throw new RuntimeException("Erro ao buscar permissão pelo nome", e);
    }
    return Optional.empty();
}

    
}
