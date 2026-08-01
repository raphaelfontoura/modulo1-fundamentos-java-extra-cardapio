package mx.florinda.cardapio;


import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        ConnectionFactory conn = new ConnectionFactory("jdbc:mysql://localhost:3306/cardapio", "root", "senha123");
        ItemCardapioDAO dao = new JdbcItemCardapioDAO(conn);
        Database database = new SQLDatabase(dao);

        List<ItemCardapio> listaItensCardapio = database.listaItensCardapio();
        listaItensCardapio.forEach(System.out::println);

        int total = database.totalItensCardapio();
        System.out.println(total);

        var novoItemCardapio = new ItemCardapio(10L, "Tacos de Carnitas", "Incríveis tacos recheados com carne tenra", ItemCardapio.CategoriaCardapio.PRATOS_PRINCIPAIS, new BigDecimal("25.9"), null);
        database.adicionaItemCardapio(novoItemCardapio);

        var itemCardapioById = database.itemCardapioPorId(5L).orElseThrow(() -> new RuntimeException("Item cardapio nao encontrado."));
        System.out.println(itemCardapioById);

        Long itemToDelete = 10L;
        System.out.printf("Item %d removido: %s ", itemToDelete, database.removeItemCardapio(10L));
        System.out.println();

        if (database.alteraPrecoItemCardapio(1L, new BigDecimal("3.99"))) {
            System.out.println("Valor ajustado. ");
            System.out.println(database.itemCardapioPorId(1L));
        } else {
            System.out.println("Nao foi ajustado o valor.");
        }
    }

}
