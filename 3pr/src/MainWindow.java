import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class MainWindow extends JFrame {
    private JTabbedPane tabbedPane;
    private JTable tableTovar, tableYacheiki, tableOperacii;
    
    public MainWindow() {
        super("Система складского учета");
        
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        Database.testConnection();
        
        tabbedPane = new JTabbedPane();
        
        tableTovar = new JTable();
        tableYacheiki = new JTable();
        tableOperacii = new JTable();
        
        tabbedPane.addTab("Товары", createTablePanel(tableTovar, "Учет товаров"));
        tabbedPane.addTab("Складские ячейки", createTablePanel(tableYacheiki, "Складские ячейки"));
        tabbedPane.addTab("Операции", createTablePanel(tableOperacii, "Складские операции"));
        
        JPanel buttonPanel = new JPanel();
        JButton refreshButton = new JButton("Обновить данные");
        JButton exitButton = new JButton("Выход");
        
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadAllData();
            }
        });
        
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        
        buttonPanel.add(refreshButton);
        buttonPanel.add(exitButton);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        loadAllData();
    }
    
    private JPanel createTablePanel(JTable table, String title) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        
        return panel;
    }
    
    private void loadAllData() {
        loadTovar();
        loadYacheiki();
        loadOperacii();
    }
    
    private void loadTovar() {
        TovarDAO tovarDAO = new TovarDAO();
        List<Tovar> tovarList = tovarDAO.getAllTovar();
        
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Наименование");
        model.addColumn("Артикул");
        model.addColumn("Описание");
        model.addColumn("Ед. изм.");
        
        for (Tovar tovar : tovarList) {
            model.addRow(new Object[]{
                tovar.getIdTovar(),
                tovar.getNaimenovanie(),
                tovar.getArtikul(),
                tovar.getOpisanie(),
                tovar.getEdinicaIzmereniya()
            });
        }
        tableTovar.setModel(model);
    }
    
    private void loadYacheiki() {
        SkladYacheikaDAO yacheikaDAO = new SkladYacheikaDAO();
        List<SkladYacheika> yacheikiList = yacheikaDAO.getAllYacheiki();
        
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Код ячейки");
        model.addColumn("Зона хранения");
        model.addColumn("Тип ячейки");
        
        for (SkladYacheika yacheika : yacheikiList) {
            model.addRow(new Object[]{
                yacheika.getIdYacheiki(),
                yacheika.getKodYacheiki(),
                yacheika.getZonaHraneniya(),
                yacheika.getTipYacheiki()
            });
        }
        tableYacheiki.setModel(model);
    }
    
    private void loadOperacii() {
        TipOperaciiDAO operaciiDAO = new TipOperaciiDAO();
        List<TipOperacii> operaciiList = operaciiDAO.getAllOperacii();
        
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID операции");
        model.addColumn("Товар");
        model.addColumn("Ячейка");
        model.addColumn("Количество");
        model.addColumn("Тип операции");
        
        for (TipOperacii operaciya : operaciiList) {
            String tipOperacii = operaciya.isPrihod() ? "Приход" : "Расход";
            model.addRow(new Object[]{
                operaciya.getIdOperacii(),
                operaciya.getNaimenovanieTovar(),
                operaciya.getKodYacheiki(),
                operaciya.getKolichestvo(),
                tipOperacii
            });
        }
        tableOperacii.setModel(model);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();
            window.setVisible(true);
        });
    }
}