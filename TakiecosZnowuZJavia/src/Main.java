import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater( () -> {
            List <Product> lista = new ArrayList<>();
                lista.add(new Product("Chleb", 5,100));
                lista.add(new Product("Majonez", 500,1));
                lista.add(new Product("Ser", 0.01,100000));

                ProductTableModel model = new ProductTableModel(lista);

                JTable table = new JTable(model);
                JScrollPane scroll = new JScrollPane(table);
                JFrame frame = new JFrame("Produkty");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(1111, 1890);
                frame.add(scroll);
                frame.setLocationRelativeTo(null);
                frame.setVisible(true); });


    }
}
