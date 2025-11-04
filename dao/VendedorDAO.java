package com.atividade.dao;

import com.atividade.config.DatabaseConfig;
import com.atividade.model.Vendedor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

public class VendedorDAO {
    private Connection conexao;
    
    public VendedorDAO() {
        this.conexao = getConnection();
    }
    
    private Connection getConnection() {
        try {
            return DatabaseConfig.getConnection();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar com o banco: " + e.getMessage(), e);
        }
    }
    
    /**
     * Lista todos os vendedores do banco de dados usando a stored procedure
     * @return Lista de vendedores
     */
    public List<Vendedor> listarTodos() {
        List<Vendedor> vendedores = new ArrayList<>();
        String sql = "CALL sp_listar_vendedores()";
        
        try (CallableStatement stmt = conexao.prepareCall(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Vendedor vendedor = new Vendedor();
                vendedor.setId(rs.getInt("id"));
                vendedor.setNome(rs.getString("nome"));
                vendedor.setSalario(rs.getBigDecimal("salario"));
                vendedores.add(vendedor);
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar vendedores: " + e.getMessage(), e);
        }
        
        return vendedores;
    }
    
    /**
     * Busca um vendedor pelo ID (usando consulta direta já que não há procedure)
     * @param id ID do vendedor
     * @return Vendedor encontrado ou null se não existir
     */
    public Vendedor buscarPorId(int id) {
        String sql = "SELECT id, nome, salario FROM vendedor WHERE id = ?";
        Vendedor vendedor = null;
        
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    vendedor = new Vendedor();
                    vendedor.setId(rs.getInt("id"));
                    vendedor.setNome(rs.getString("nome"));
                    vendedor.setSalario(rs.getBigDecimal("salario"));
                }
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar vendedor com ID " + id + ": " + e.getMessage(), e);
        }
        
        return vendedor;
    }
    
    /**
     * Insere um novo vendedor no banco de dados (usando INSERT direto)
     * @param vendedor Vendedor a ser inserido
     * @return true se inserido com sucesso, false caso contrário
     */
    public boolean inserir(Vendedor vendedor) {
        String sql = "INSERT INTO vendedor (nome, salario) VALUES (?, ?)";
        
        try (PreparedStatement stmt = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, vendedor.getNome());
            stmt.setBigDecimal(2, vendedor.getSalario());
            
            int linhasAfetadas = stmt.executeUpdate();
            
            // Recupera o ID gerado
            if (linhasAfetadas > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        vendedor.setId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
            return false;
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir vendedor: " + e.getMessage(), e);
        }
    }
    
    /**
     * Atualiza um vendedor existente
     * @param vendedor Vendedor com os dados atualizados
     * @return true se atualizado com sucesso, false caso contrário
     */
    public boolean atualizar(Vendedor vendedor) {
        String sql = "UPDATE vendedor SET nome = ?, salario = ? WHERE id = ?";
        
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, vendedor.getNome());
            stmt.setBigDecimal(2, vendedor.getSalario());
            stmt.setInt(3, vendedor.getId());
            
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar vendedor: " + e.getMessage(), e);
        }
    }
    
    /**
     * Exclui um vendedor pelo ID
     * @param id ID do vendedor a ser excluído
     * @return true se excluído com sucesso, false caso contrário
     */
    public boolean excluir(int id) {
        String sql = "DELETE FROM vendedor WHERE id = ?";
        
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir vendedor com ID " + id + ": " + e.getMessage(), e);
        }
    }
    
    /**
     * Busca vendedores por nome (busca parcial)
     * @param nome Parte do nome a ser buscada
     * @return Lista de vendedores que contém o nome especificado
     */
    public List<Vendedor> buscarPorNome(String nome) {
        List<Vendedor> vendedores = new ArrayList<>();
        String sql = "SELECT id, nome, salario FROM vendedor WHERE nome LIKE ?";
        
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, "%" + nome + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Vendedor vendedor = new Vendedor();
                    vendedor.setId(rs.getInt("id"));
                    vendedor.setNome(rs.getString("nome"));
                    vendedor.setSalario(rs.getBigDecimal("salario"));
                    vendedores.add(vendedor);
                }
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar vendedores por nome: " + e.getMessage(), e);
        }
        
        return vendedores;
    }
    
    /**
     * Busca vendedores com salário maior ou igual ao valor especificado
     * @param salarioMinimo Salário mínimo
     * @return Lista de vendedores com salário >= salarioMinimo
     */
    public List<Vendedor> buscarPorSalarioMinimo(BigDecimal salarioMinimo) {
        List<Vendedor> vendedores = new ArrayList<>();
        String sql = "SELECT id, nome, salario FROM vendedor WHERE salario >= ?";
        
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setBigDecimal(1, salarioMinimo);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Vendedor vendedor = new Vendedor();
                    vendedor.setId(rs.getInt("id"));
                    vendedor.setNome(rs.getString("nome"));
                    vendedor.setSalario(rs.getBigDecimal("salario"));
                    vendedores.add(vendedor);
                }
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar vendedores por salário mínimo: " + e.getMessage(), e);
        }
        
        return vendedores;
    }
    
    /**
     * Fecha a conexão com o banco de dados
     */
    public void close() {
        try {
            if (conexao != null && !conexao.isClosed()) {
                conexao.close();
            }
        } catch (SQLException e) {
            System.err.println("Erro ao fechar conexão: " + e.getMessage());
        }
    }
}