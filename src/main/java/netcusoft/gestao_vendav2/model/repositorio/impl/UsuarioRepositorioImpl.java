/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package netcusoft.gestao_vendav2.model.repositorio.impl;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Optional;
import static javax.swing.UIManager.get;
import netcusoft.gestao_vendav2.dao.ConnectionBD;
import netcusoft.gestao_vendav2.model.entidade.Usuario;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 *
 * @author leonel
 */
public class UsuarioRepositorioImpl extends CrudRepositorioImpl {

    public UsuarioRepositorioImpl() {
        super(Usuario.class);
    }

    public Optional<Object> buscarPeloEmail(String email) {
        try {
            String SQL = "SELECT  * FROM usuario Where email=?";
            PreparedStatement ps = ConnectionBD.conect().prepareStatement(SQL);
            ps.setString(1, email);
            ResultSet resultSet = ps.executeQuery();

            if (resultSet.next()) {
                return Optional.ofNullable(getT(resultSet));

            }
        } catch (Exception e) {
            System.out.println(e);
        }
        return Optional.empty();
    }

    public void atualizarUltimoLogin(int idUsuario) throws IOException {
        String sql = "UPDATE usuario SET ultimoLogin = NOW() WHERE id = ?";

        try (Connection conn = ConnectionBD.conect(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idUsuario);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

//    public static void main(String[] args) {
//
//        Usuario usuario = Usuario.builder()
//                .nome("admin")
//                .email("admin@gmail.com")
//                .senha(new BCryptPasswordEncoder().encode("admin"))
//                .perfil("Admin")
//                .estado(false)
//                .dataCriacao(LocalDateTime.now())
//                .ultimoLogin(LocalDateTime.now())
//                .build();
//        UsuarioRepositorioImpl rep = new UsuarioRepositorioImpl();
//        rep.salvar(usuario);
//    }
}
