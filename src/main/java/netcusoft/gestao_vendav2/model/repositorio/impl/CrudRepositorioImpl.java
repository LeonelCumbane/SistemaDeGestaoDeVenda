package netcusoft.gestao_vendav2.model.repositorio.impl;


import netcusoft.gestao_vendav2.dao.ConnectionBD;
import netcusoft.gestao_vendav2.model.repositorio.impl.CrudRepositorioImpl;//gestao.vendav2.model.repositorio.CrudRepositorio;
import netcusoft.gestao_vendav2.model.util.SQLFormato;
import netcusoft.gestao_vendav2.model.util.SQLFormatoAtualiza;
import netcusoft.gestao_vendav2.model.util.SQLFormatoInserir;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import netcusoft.gestao_vendav2.model.repositorio.CrudRepositorio;
import org.reflections.ReflectionUtils;

/**
 *
 * @author leonel
 * @param <T>
 */
public abstract class CrudRepositorioImpl<T> implements CrudRepositorio<T> {
    
    Class<T> t;
    
    public CrudRepositorioImpl(Class<T> t) {
        this.t = t;
    }
    
  
    public boolean salvar(T t) {
        Object id = null;
        Set<Field> campos = ReflectionUtils.getFields(this.t, e -> true);
        try {
            for (Field campo : campos) {
                campo.setAccessible(true);
                if (campo.getName().equalsIgnoreCase("id")) {
                    id = campo.get(t);
                }
            }
            
            if (id == null) {
                SQLFormato sql = new SQLFormatoInserir(this.t);
                return persistencia(sql.formato(), t, false);
            }
            SQLFormato sql = new SQLFormatoAtualiza(this.t);
            return persistencia(sql.formato(), t, true);
        } catch (IllegalAccessException | IllegalArgumentException e) {
            throw new RuntimeException(e);
        }
    }
    
    private boolean persistencia(String sql, Object t, boolean atualiza) {
        try {
            PreparedStatement ps = ConnectionBD.conect().prepareStatement(sql);
            preencherPreparedStatement(t, ps, atualiza);
            int resultado = ps.executeUpdate();
            
            return resultado == 1;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public void preencherPreparedStatement(Object t, PreparedStatement ps, boolean atualiza) {
        int contador = 1;
        Object id = null;
        
        Set<Field> campos = ReflectionUtils.getFields(this.t, e -> true);
        try {
            for (Field campo : campos) {
                //  campo.setAccessible(true);
                campo.setAccessible(true);
//                if (atualiza && campo.getName().equalsIgnoreCase("id")) {
//                    ps.setObject(campos.size(), campo.get(t));
//                    continue;
//                }
                if (campo.getName().equalsIgnoreCase("id")) {
                    id = campo.get(t);
                    continue;
                }
                
                ps.setObject(contador, campo.get(t));
                contador++;
            }
            if (atualiza) {
                ps.setObject(contador, id);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        
    }
    
   
    public List<T> buscarTodos() {
        
        List<T> lista = new ArrayList<>();
        try {
            String SQL = String.format("Select * from %s", t.getSimpleName().toLowerCase());
            ResultSet resultSet = ConnectionBD.conect().prepareCall(SQL).executeQuery();
            while (resultSet.next()) {
                lista.add(getT(resultSet));
            }
            
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return lista;
        
    }
    
    public T getT(ResultSet resultSet) {
        try {
            T tNovo = t.newInstance(); // T tNovo = t.getDeclaredConstructor().newInstance();

            Method metodo = null;
            Set<Field> campos = ReflectionUtils.getAllFields(t, e -> true);
            for (Field campo : campos) {
                Object valor = null;
                String nome = campo.getName();
                
                switch (campo.getType().getSimpleName().toUpperCase()) {
                    case "STRING" -> {
                        valor = resultSet.getString(nome);
                        metodo = t.getMethod("set" + primeiraLetraMaiuscula(nome), String.class);
                        
                    }
                    case "LONG" -> {
                        valor = resultSet.getLong(nome);
                        metodo = t.getMethod("set" + primeiraLetraMaiuscula(nome), Long.class);
                    }
                    case "INTEGER" -> {
                        valor = resultSet.getInt(nome);
                        metodo = t.getMethod("set" + primeiraLetraMaiuscula(nome), Integer.class);
                    }
                     case "BOOLEAN" -> {
                        valor = resultSet.getBoolean(nome);
                        metodo = t.getMethod("set" + primeiraLetraMaiuscula(nome), Boolean.class);
                    }
                     case "Object" -> {
                        valor = resultSet.getObject(nome);
                        metodo = t.getMethod("set" + primeiraLetraMaiuscula(nome),Object.class);
                    }
                     case "LOCALDATETIME" -> {
                        valor = resultSet.getObject(nome,LocalDateTime.class);
                        metodo = t.getMethod("set" + primeiraLetraMaiuscula(nome),LocalDateTime.class);
                    }
                     case "BIGDECIMAL" -> {
                        valor = resultSet.getBigDecimal(nome);
                        metodo = t.getMethod("set" + primeiraLetraMaiuscula(nome),BigDecimal.class);
                    }
                }
                
                metodo.invoke(tNovo, valor);
            }
            
            return tNovo;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    private String primeiraLetraMaiuscula(String texo) {
        if (!texo.isBlank()) {
            //return texo.substring(0, 1).concat(texo.substring(1));
            return texo.substring(0, 1).toUpperCase().concat(texo.substring(1));

        }
        return "";
    }

  
    public Optional<T> buscarPeloId(Long id) {
        try {
            String SQL=String.format("Select * FROM  %s Where id =? " , t.getSimpleName().toLowerCase());
            System.out.println("SQL: " + SQL);
            PreparedStatement ps=ConnectionBD.conect().prepareCall(SQL);
            ps.setLong(1,id);
            
            ResultSet resultSet = ps.executeQuery();
            
            if(resultSet.next()){
                
                return Optional.ofNullable(getT(resultSet));
            }
        } catch (Exception e) {
      throw new RuntimeException(e);
        }
        
        return Optional.empty();
    }

   
    public boolean removerPeloId(Long id) {
        try {
            String SQL=String.format("DELETE FROM  %s Where id =? " , t.getSimpleName().toLowerCase());
            PreparedStatement ps=ConnectionBD.conect().prepareCall(SQL);
            ps.setLong(1,id);
            int resultado=ps.executeUpdate();
            return resultado==1;
        } catch (Exception e) {
      throw new RuntimeException(e);
        }
    
    }
    
    
    
}
