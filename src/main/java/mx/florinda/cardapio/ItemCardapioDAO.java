package mx.florinda.cardapio;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ItemCardapioDAO {

    List<ItemCardapio> findAll();

    Optional<ItemCardapio> findById(Long id);

    int count();

    void save(ItemCardapio item);

    boolean deleteById(Long id);

    boolean updatePrice(Long id, BigDecimal newPrice);
}
