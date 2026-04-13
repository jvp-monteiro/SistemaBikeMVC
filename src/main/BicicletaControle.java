package main;

import model.DAO.BicicletaDAO;
import model.DTO.BicicletaDTO;
import java.util.List;

public class BicicletaControle {

    BicicletaDAO dao = new BicicletaDAO();

    public void cadastrar(BicicletaDTO bike) {
        dao.cadastrarBike(bike);
    }

    public List<BicicletaDTO> listar() {
        return dao.listarBikes();
    }

    public void alterar(BicicletaDTO bike) {
        dao.alterarBike(bike);
    }

    public void excluir(int id) {
        dao.excluirBike(id);
    }
}
