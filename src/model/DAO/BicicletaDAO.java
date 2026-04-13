
package model.DAO;

import model.DTO.BicicletaDTO;
import java.sql.*;
import java.util.*;

public class BicicletaDAO {

    public void cadastrarBike(BicicletaDTO bike) {

        String sql = "INSERT INTO bicicleta (marca, modelo, tipo, preco) VALUES (?, ?, ?, ?)";

        try (Connection c = new Conexao().conectaBD();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, bike.getMarca());
            ps.setString(2, bike.getModelo());
            ps.setString(3, bike.getTipo());
            ps.setDouble(4, bike.getPreco());
            ps.execute();

            System.out.println("Sucesso: Bike cadastrada!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<BicicletaDTO> listarBikes() {

        List<BicicletaDTO> lista = new ArrayList<>();
        String sql = "SELECT * FROM bicicleta";

        try (Connection c = new Conexao().conectaBD();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                BicicletaDTO b = new BicicletaDTO();

                b.setId(rs.getInt("id"));
                b.setMarca(rs.getString("marca"));
                b.setModelo(rs.getString("modelo"));
                b.setTipo(rs.getString("tipo"));
                b.setPreco(rs.getDouble("preco"));

                lista.add(b);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void alterarBike(BicicletaDTO bike) {

        String sql = "UPDATE bicicleta SET marca=?, modelo=?, tipo=?, preco=? WHERE id=?";

        try (Connection c = new Conexao().conectaBD();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, bike.getMarca());
            ps.setString(2, bike.getModelo());
            ps.setString(3, bike.getTipo());
            ps.setDouble(4, bike.getPreco());
            ps.setInt(5, bike.getId());

            ps.execute();

            System.out.println("Sucesso: Bike atualizada!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void excluirBike(int id) {

        String sql = "DELETE FROM bicicleta WHERE id=?";

        try (Connection c = new Conexao().conectaBD();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.execute();

            System.out.println("Sucesso: Bike removida!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
