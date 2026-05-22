package SistemaAcademico.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import SistemaAcademico.model.NotasEFaltas;
import SistemaAcademico.util.ConnectionFactory;

public class NotasEFaltasDAO {
    public void salvarOuAlterar(NotasEFaltas notas) throws Exception {
        String sql = "INSERT INTO notas_faltas (rgm, disciplina, semestre, nota, faltas) VALUES (?, ?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE nota=VALUES(nota), faltas=VALUES(faltas)";

        Connection con = ConnectionFactory.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, notas.getRgm());
        ps.setString(2, notas.getDisciplina());
        ps.setString(3, notas.getSemestre());
        ps.setDouble(4, notas.getNota());
        ps.setInt(5, notas.getFaltas());
        ps.executeUpdate();
        ps.close();
        con.close();
    }

    public NotasEFaltas consultar(String rgm, String disciplina, String semestre) throws Exception {
        String sql = "SELECT * FROM notas_faltas WHERE rgm=? AND disciplina=? AND semestre=?";

        Connection con = ConnectionFactory.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, rgm);
        ps.setString(2, disciplina);
        ps.setString(3, semestre);
        ResultSet rs = ps.executeQuery();
        NotasEFaltas notas = null;
        if (rs.next()) {
            notas = montar(rs);
        }
        rs.close();
        ps.close();
        con.close();
        return notas;
    }

    public List<NotasEFaltas> listar(String rgm) throws Exception {
        List<NotasEFaltas> lista = new ArrayList<NotasEFaltas>();
        Connection con = ConnectionFactory.getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM notas_faltas WHERE rgm=? ORDER BY semestre, disciplina");
        ps.setString(1, rgm);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            lista.add(montar(rs));
        }
        rs.close();
        ps.close();
        con.close();
        return lista;
    }

    public void excluir(String rgm, String disciplina, String semestre) throws Exception {
        String sql = "DELETE FROM notas_faltas WHERE rgm=? AND disciplina=? AND semestre=?";
        Connection con = ConnectionFactory.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, rgm);
        ps.setString(2, disciplina);
        ps.setString(3, semestre);
        ps.executeUpdate();
        ps.close();
        con.close();
    }

    private NotasEFaltas montar(ResultSet rs) throws Exception {
        NotasEFaltas notas = new NotasEFaltas();
        notas.setRgm(rs.getString("rgm"));
        notas.setDisciplina(rs.getString("disciplina"));
        notas.setSemestre(rs.getString("semestre"));
        notas.setNota(rs.getDouble("nota"));
        notas.setFaltas(rs.getInt("faltas"));
        return notas;
    }
}

