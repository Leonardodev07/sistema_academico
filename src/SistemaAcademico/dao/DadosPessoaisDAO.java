package SistemaAcademico.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;

import SistemaAcademico.model.DadosPessoais;
import SistemaAcademico.util.ConnectionFactory;

public class DadosPessoaisDAO {
    private final SimpleDateFormat tela = new SimpleDateFormat("dd/MM/yyyy");

    public void salvar(DadosPessoais dados) throws Exception {
        String sql = "INSERT INTO dados_pessoais "
                + "(rgm, nome, cpf, data_nascimento, email, endereco, municipio, uf, celular) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        Connection con = ConnectionFactory.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        preencher(ps, dados);
        ps.executeUpdate();
        ps.close();
        con.close();
    }

    public void alterar(DadosPessoais dados) throws Exception {
        String sql = "UPDATE dados_pessoais SET nome=?, cpf=?, data_nascimento=?, email=?, "
                + "endereco=?, municipio=?, uf=?, celular=? WHERE rgm=?";

        Connection con = ConnectionFactory.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, dados.getNome());
        ps.setString(2, dados.getCpf());
        ps.setDate(3, toSqlDate(dados.getDataDeNascimento()));
        ps.setString(4, dados.getEmail());
        ps.setString(5, dados.getEndereco());
        ps.setString(6, dados.getMunicipio());
        ps.setString(7, dados.getUf());
        ps.setString(8, dados.getTelefone());
        ps.setString(9, dados.getRgm());
        ps.executeUpdate();
        ps.close();
        con.close();
    }

    public DadosPessoais consultar(String rgm) throws Exception {
        String sql = "SELECT * FROM dados_pessoais WHERE rgm=?";

        Connection con = ConnectionFactory.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, rgm);
        ResultSet rs = ps.executeQuery();
        DadosPessoais dados = null;
        if (rs.next()) {
            dados = new DadosPessoais();
            dados.setRgm(rs.getString("rgm"));
            dados.setNome(rs.getString("nome"));
            dados.setCpf(rs.getString("cpf"));
            dados.setDataDeNascimento(tela.format(rs.getDate("data_nascimento")));
            dados.setEmail(rs.getString("email"));
            dados.setEndereco(rs.getString("endereco"));
            dados.setMunicipio(rs.getString("municipio"));
            dados.setUf(rs.getString("uf"));
            dados.setTelefone(rs.getString("celular"));
        }
        rs.close();
        ps.close();
        con.close();
        return dados;
    }

    public void excluir(String rgm) throws Exception {
        Connection con = ConnectionFactory.getConnection();
        PreparedStatement ps = con.prepareStatement("DELETE FROM dados_pessoais WHERE rgm=?");
        ps.setString(1, rgm);
        ps.executeUpdate();
        ps.close();
        con.close();
    }

    public boolean existe(String rgm) throws Exception {
        return consultar(rgm) != null;
    }

    private void preencher(PreparedStatement ps, DadosPessoais dados) throws Exception {
        ps.setString(1, dados.getRgm());
        ps.setString(2, dados.getNome());
        ps.setString(3, dados.getCpf());
        ps.setDate(4, toSqlDate(dados.getDataDeNascimento()));
        ps.setString(5, dados.getEmail());
        ps.setString(6, dados.getEndereco());
        ps.setString(7, dados.getMunicipio());
        ps.setString(8, dados.getUf());
        ps.setString(9, dados.getTelefone());
    }

    private Date toSqlDate(String data) throws Exception {
        return new Date(tela.parse(data).getTime());
    }
}

