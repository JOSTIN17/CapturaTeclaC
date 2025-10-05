import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CapturaTeclaC extends JFrame {

    private JList<String> lista;
    private DefaultListModel<String> modeloLista;

    public CapturaTeclaC() {
        setTitle("Captura de tecla 'C'");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Modelo de la lista
        modeloLista = new DefaultListModel<>();
        modeloLista.addElement("Tarea 1");
        modeloLista.addElement("Tarea 2");
        modeloLista.addElement("Tarea 3");

        // Componentes
        lista = new JList<>(modeloLista);
        JButton boton = new JButton("Botón de ejemplo");

        // Panel principal
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(lista), BorderLayout.CENTER);
        panel.add(boton, BorderLayout.SOUTH);

        add(panel);

        // KeyListener para capturar la tecla 'C'
        lista.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyChar() == 'c' || e.getKeyChar() == 'C') {
                    int index = lista.getSelectedIndex();
                    if (index != -1) {
                        String elemento = modeloLista.getElementAt(index);
                        System.out.println("Tecla 'C' detectada. Elemento seleccionado: " + elemento);
                    } else {
                        System.out.println("Tecla 'C' detectada, pero no hay elemento seleccionado.");
                    }
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CapturaTeclaC().setVisible(true);
        });
    }
}
