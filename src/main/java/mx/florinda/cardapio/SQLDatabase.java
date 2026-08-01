package mx.florinda.cardapio;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class SQLDatabase implements Database {

    private final ItemCardapioDAO itemCardapioDAO;

    public SQLDatabase(ItemCardapioDAO itemCardapioDAO) {
        this.itemCardapioDAO = itemCardapioDAO;
    }

    public SQLDatabase() {
        ConnectionFactory conn = new ConnectionFactory("jdbc:mysql://localhost:3306/cardapio", "root", "senha123");
        itemCardapioDAO = new JdbcItemCardapioDAO(conn);
    }

    @Override
    public List<ItemCardapio> listaItensCardapio() {
        return itemCardapioDAO.findAll();
    }

    @Override
    public int totalItensCardapio() {
        return itemCardapioDAO.count();
    }

    @Override
    public void adicionaItemCardapio(ItemCardapio item) {
        itemCardapioDAO.save(item);
    }

    @Override
    public Optional<ItemCardapio> itemCardapioPorId(Long id) {
        return itemCardapioDAO.findById(id);
    }

    @Override
    public boolean removeItemCardapio(Long id) {
        return itemCardapioDAO.deleteById(id);
    }

    @Override
    public boolean alteraPrecoItemCardapio(Long id, BigDecimal novoPreco) {
        return itemCardapioDAO.updatePrice(id, novoPreco);
    }

}
