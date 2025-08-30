package albumroyal;

import personajes.personaje;
import data.RepositorioPersonajes;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class AlbumRoyal extends JFrame {

    public AlbumRoyal() {
        setTitle("Álbum Clash Royale");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Pestañas por categoría (mejor organización)
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Todas", crearPanelCategoria(RepositorioPersonajes.obtenerTodos()));
        tabs.addTab("Comunes", crearPanelCategoria(filtrar("Comunes")));
        tabs.addTab("Especiales", crearPanelCategoria(filtrar("Especiales")));
        tabs.addTab("Epicas", crearPanelCategoria(filtrar("Epicas")));
        tabs.addTab("Legendarias", crearPanelCategoria(filtrar("Legendarias")));
        tabs.addTab("Campeones", crearPanelCategoria(filtrar ("Campeones")));
        tabs.addTab("Evoluciones", crearPanelCategoria(filtrar ("Evoluciones")));

        
        setContentPane(tabs);
        setVisible(true);
    }

    private List<personaje> filtrar(String categoria) {
        return RepositorioPersonajes.obtenerTodos()
                .stream()
                .filter(p -> p.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }

    // Crea una “rejilla” de cartas (imagen + nombre + botón detalles)
    private JScrollPane crearPanelCategoria(List<personaje> personajes) {
        JPanel grid = new JPanel(new GridLayout(0, 3, 12, 12));
        grid.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        for (personaje p : personajes) {
            grid.add(crearCarta(p));
        }

        JScrollPane scroll = new JScrollPane(grid);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        return scroll;
    }

    private JPanel crearCarta(personaje p) {
        JPanel carta = new JPanel(new BorderLayout());
        carta.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
        carta.setBackground(Color.WHITE);

        // Imagen
        JLabel lblImg = new JLabel("", SwingConstants.CENTER);
        lblImg.setIcon(redimensionar(p.getRutaImagen(), 180, 180));
        lblImg.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));

        // Nombre
        JLabel lblNombre = new JLabel(p.getNombre(), SwingConstants.CENTER);
        lblNombre.setFont(new Font("Arial", Font.BOLD, 16));
        lblNombre.setBorder(BorderFactory.createEmptyBorder(6,6,0,6));

        // Botón detalles
        JButton btnDetalles = new JButton("Información");
        btnDetalles.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                this,
                p.mostrarInfo(),
                "Detalles — " + p.getNombre(),
                JOptionPane.INFORMATION_MESSAGE,
                redimensionar(p.getRutaImagen(), 70, 70)
            );
        });

        carta.add(lblNombre, BorderLayout.NORTH);
        carta.add(lblImg, BorderLayout.CENTER);
        carta.add(btnDetalles, BorderLayout.SOUTH);
        return carta;
    }

    // Redimensiona y carga recursos desde /src/imagenes
    private ImageIcon redimensionar(String ruta, int w, int h) {
        java.net.URL url = getClass().getResource(ruta);
        if (url == null) return null;
        Image img = new ImageIcon(url).getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    public static void main(String[] args) {
        // Opcional: Look & Feel Nimbus
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels())
                if ("Nimbus".equals(info.getName())) UIManager.setLookAndFeel(info.getClassName());
        } catch (Exception ignored) { }

        SwingUtilities.invokeLater(AlbumRoyal::new);
    }
}
