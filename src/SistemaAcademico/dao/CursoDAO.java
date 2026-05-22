package SistemaAcademico.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import SistemaAcademico.model.Curso;
import SistemaAcademico.util.ConnectionFactory;

public class CursoDAO {
    public void salvarOuAlterar(Curso curso) throws Exception {
        String sql = "INSERT INTO cursos (rgm, curso, campus, periodo) VALUES (?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE curso=VALUES(curso), campus=VALUES(campus), periodo=VALUES(periodo)";

        Connection con = ConnectionFactory.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, curso.getRgm());
        ps.setString(2, curso.getCurso());
        ps.setString(3, curso.getCampus());
        ps.setString(4, curso.getPeriodo());
        ps.executeUpdate();
        ps.close();
        con.close();
    }

    public Curso consultar(String rgm) throws Exception {
        Connection con = ConnectionFactory.getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM cursos WHERE rgm=?");
        ps.setString(1, rgm);
        ResultSet rs = ps.executeQuery();
        Curso curso = null;
        if (rs.next()) {
            curso = new Curso();
            curso.setRgm(rs.getString("rgm"));
            curso.setCurso(rs.getString("curso"));
            curso.setCampus(rs.getString("campus"));
            curso.setPeriodo(rs.getString("periodo"));
        }
        rs.close();
        ps.close();
        con.close();
        return curso;
    }
}

