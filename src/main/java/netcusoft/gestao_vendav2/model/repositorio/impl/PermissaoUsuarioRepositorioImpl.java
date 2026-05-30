package netcusoft.gestao_vendav2.model.repositorio.impl;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import netcusoft.gestao_vendav2.controller.FormularioUsuarioControler;
import netcusoft.gestao_vendav2.dao.ConnectionBD;
import netcusoft.gestao_vendav2.model.entidade.PermissaoUsuario;

/**
 *
 * @author leonel
 */
public class PermissaoUsuarioRepositorioImpl extends CrudRepositorioImpl<PermissaoUsuario> {

    public PermissaoUsuarioRepositorioImpl() {
        super(PermissaoUsuario.class);
    }
//
//    public List<PermissaoUsuario> buscarPeloUsuarioId(Long usuarioId) throws IOException {
//        List<PermissaoUsuario> lista = new ArrayList<>();
//        try {
//
//            String sql = " select p.* from usuario u, permissao p,"
//                    + " permissaousuario pu where pu.permissaoId=p.id and pu.usuarioId= ?";
//            PreparedStatement ps = ConnectionBD.conect().prepareStatement(sql);
//            ps.setLong(1, usuarioId);
//            ResultSet rs = ps.executeQuery();
//            while (rs.next()) {
//                lista.add(getT(rs));
//            }
//
//        } catch (Exception e) {
//            throw new RuntimeException("Erro ao buscar permissões por usuarioId: " + usuarioId + e);
//
//        }
//        return lista;
//    }
    public List<PermissaoUsuario> buscarPeloUsuarioId(Long usuarioId) throws IOException {
    List<PermissaoUsuario> lista = new ArrayList<>();
    String sql = "SELECT pu.permissaoId, pu.usuarioId " +
                 "FROM permissaousuario pu " +
                 "WHERE pu.usuarioId = ?";
    try (PreparedStatement ps = ConnectionBD.conect().prepareStatement(sql)) {
        ps.setLong(1, usuarioId);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                PermissaoUsuario pu = PermissaoUsuario.builder()
                        .permissaoId(rs.getLong("permissaoId"))
                        .usuarioId(rs.getLong("usuarioId"))
                        .build();
                lista.add(pu);
            }
        }
    } catch (SQLException | IOException e) {
        throw new RuntimeException("Erro ao buscar permissões por usuarioId: " + usuarioId, e);
    }
    return lista;
}

//    public List<PermissaoUsuario> buscarPeloPermissaoIdEUsuarioId(Long permissaoId, Long usuarioId) throws IOException {
//    List<PermissaoUsuario> lista = new ArrayList<>();
//    String sql = "SELECT permissaoId, usuarioId FROM permissaousuario "
//            + "WHERE permissaoId = ? AND usuarioId = ?";
//
//    try (Connection con = ConnectionBD.conect();
//         PreparedStatement pst = con.prepareStatement(sql)) {
//
//        pst.setLong(1, permissaoId);
//        pst.setLong(2, usuarioId);
//
//        try (ResultSet rs = pst.executeQuery()) {
//            while (rs.next()) {
//                PermissaoUsuario pu = new PermissaoUsuario();
//                pu.setPermissaoId(rs.getLong("permissaoId"));
//                pu.setUsuarioId(rs.getLong("usuarioId"));
//                lista.add(pu);
//            }
//        }
//
//    } catch (SQLException e) {
//        throw new RuntimeException("Erro ao buscar permissões no banco: " + e.getMessage(), e);
//    }
//
//    return lista;
//}

    public Optional<PermissaoUsuario> buscarPeloPermissaoIdEUsuarioId(PermissaoUsuario permissaoUsuario) throws IOException {
        List<PermissaoUsuario> lista = new ArrayList<>();
        String sql = "SELECT permissaoId, usuarioId FROM permissaousuario "
                + "WHERE permissaoId = ? AND usuarioId = ?";

        try (Connection con = ConnectionBD.conect(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setLong(1, permissaoUsuario.getPermissaoId());
            pst.setLong(2, permissaoUsuario.getUsuarioId());

            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    PermissaoUsuario pu = new PermissaoUsuario();
                    pu.setPermissaoId(rs.getLong("permissaoId"));
                    pu.setUsuarioId(rs.getLong("usuarioId"));
                    lista.add(pu);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar permissões no banco: " + e.getMessage(), e);
        }

        //return lista;
    return lista.isEmpty() ? Optional.empty() : Optional.of(lista.get(0));

    }

    public boolean salvar(PermissaoUsuario permissaoUsuario) {

        try {
            String SQL = "insert into permissaousuario (permissaoId, usuarioId) values (?,?)";
            PreparedStatement ps = (PreparedStatement) ConnectionBD.conect().prepareStatement(SQL);
            ps.setLong(1, permissaoUsuario.getPermissaoId());
            ps.setLong(2, permissaoUsuario.getUsuarioId());

            int resultado = ps.executeUpdate();

            return resultado == 1;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean removerPeloId(PermissaoUsuario permissaoUsuario) {
        try {
            String SQL = String.format("DELETE FROM permissaousuario where permissaoId=? and usuarioId=?");
            PreparedStatement ps = (PreparedStatement) ConnectionBD.conect().prepareStatement(SQL);
            ps.setLong(1, permissaoUsuario.getPermissaoId());
            ps.setLong(2, permissaoUsuario.getUsuarioId());
            int resultado = ps.executeUpdate();
            return resultado == 1;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
