package com.biblioteca;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JSplitPane;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.GridLayout;

public class BibliotecaUI extends JFrame implements Notificador {
    private final Biblioteca biblioteca;

    private final DefaultListModel<Usuario> usuarioModel = new DefaultListModel<>();
    private final DefaultListModel<Material> materialModel = new DefaultListModel<>();
    private final DefaultListModel<Prestamo> prestamoModel = new DefaultListModel<>();

    private final JList<Usuario> usuarioList = new JList<>(usuarioModel);
    private final JList<Material> materialList = new JList<>(materialModel);
    private final JList<Prestamo> prestamoList = new JList<>(prestamoModel);

    private final JTextArea logArea = new JTextArea(6, 40);

    private final JTextField usuarioIdField = new JTextField(10);
    private final JTextField usuarioNombreField = new JTextField(12);
    private final JTextField usuarioExtraField = new JTextField(10);
    private final JLabel usuarioExtraLabel = new JLabel("Matricula");
    private final JComboBox<String> usuarioTipoBox = new JComboBox<>(new String[]{"Estudiante", "Profesor"});

    private final JTextField materialIdField = new JTextField(10);
    private final JTextField materialTituloField = new JTextField(12);
    private final JTextField libroAutorField = new JTextField(10);
    private final JTextField libroIsbnField = new JTextField(10);
    private final JTextField revistaNumeroField = new JTextField(6);
    private final JComboBox<String> materialTipoBox = new JComboBox<>(new String[]{"Libro", "Revista"});

    private final JPanel materialExtrasPanel = new JPanel(new CardLayout());

    public BibliotecaUI() {
        super("Biblioteca - Sistema de Practica");
        this.biblioteca = new Biblioteca(this);

        configurarVentana();
        construirUI();
        cargarDatosIniciales();
        refrescarListas();
    }

    private void configurarVentana() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(980, 640));
        setLocationRelativeTo(null);
    }

    private void construirUI() {
        setLayout(new BorderLayout(10, 10));

        JPanel formularios = crearPanelFormularios();
        JPanel listas = crearPanelListas();
        JPanel inferior = crearPanelInferior();

        JSplitPane centro = new JSplitPane(JSplitPane.VERTICAL_SPLIT, listas, inferior);
        centro.setResizeWeight(0.6);
        centro.setOneTouchExpandable(true);
        centro.setDividerSize(8);

        JSplitPane principal = new JSplitPane(JSplitPane.VERTICAL_SPLIT, formularios, centro);
        principal.setResizeWeight(0.4);
        principal.setOneTouchExpandable(true);
        principal.setDividerSize(8);

        add(principal, BorderLayout.CENTER);
    }

    private JPanel crearPanelFormularios() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10));
        panel.add(crearPanelUsuario());
        panel.add(crearPanelMaterial());
        return panel;
    }

    private JPanel crearPanelUsuario() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder("Registrar usuario"));
        panel.setLayout(new GridLayout(5, 2, 6, 6));

        panel.add(new JLabel("ID"));
        panel.add(usuarioIdField);
        panel.add(new JLabel("Nombre"));
        panel.add(usuarioNombreField);
        panel.add(new JLabel("Tipo"));
        panel.add(usuarioTipoBox);
        panel.add(usuarioExtraLabel);
        panel.add(usuarioExtraField);

        JButton registrar = new JButton("Registrar usuario");
        registrar.addActionListener(event -> registrarUsuario());
        panel.add(new JLabel(""));
        panel.add(registrar);

        usuarioTipoBox.addActionListener(event -> ajustarUsuarioExtra());

        return panel;
    }

    private JPanel crearPanelMaterial() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder("Registrar material"));
        panel.setLayout(new GridLayout(6, 2, 6, 6));

        panel.add(new JLabel("ID"));
        panel.add(materialIdField);
        panel.add(new JLabel("Titulo"));
        panel.add(materialTituloField);
        panel.add(new JLabel("Tipo"));
        panel.add(materialTipoBox);

        materialExtrasPanel.add(crearPanelLibro(), "Libro");
        materialExtrasPanel.add(crearPanelRevista(), "Revista");

        panel.add(new JLabel("Detalles"));
        panel.add(materialExtrasPanel);

        JButton registrar = new JButton("Registrar material");
        registrar.addActionListener(event -> registrarMaterial());
        panel.add(new JLabel(""));
        panel.add(registrar);

        materialTipoBox.addActionListener(event -> ajustarMaterialExtra());

        return panel;
    }

    private JPanel crearPanelLibro() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 2, 4, 4));
        panel.add(new JLabel("Autor"));
        panel.add(libroAutorField);
        panel.add(new JLabel("ISBN"));
        panel.add(libroIsbnField);
        return panel;
    }

    private JPanel crearPanelRevista() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(1, 2, 4, 4));
        panel.add(new JLabel("Numero"));
        panel.add(revistaNumeroField);
        return panel;
    }

    private JPanel crearPanelListas() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 10, 5));

        panel.add(crearLista("Usuarios", usuarioList));
        panel.add(crearLista("Materiales", materialList));
        panel.add(crearLista("Prestamos", prestamoList));

        return panel;
    }

    private JPanel crearLista(String titulo, JList<?> lista) {
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(lista);
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(titulo));
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelInferior() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JPanel acciones = new JPanel();
        JButton prestar = new JButton("Prestar material");
        JButton devolver = new JButton("Devolver material");
        JButton limpiar = new JButton("Limpiar log");

        prestar.addActionListener(event -> prestarMaterial());
        devolver.addActionListener(event -> devolverMaterial());
        limpiar.addActionListener(event -> logArea.setText(""));

        acciones.add(prestar);
        acciones.add(devolver);
        acciones.add(limpiar);

        logArea.setEditable(false);
        JScrollPane logScroll = new JScrollPane(logArea);
        logScroll.setBorder(BorderFactory.createTitledBorder("Mensajes"));

        panel.add(acciones, BorderLayout.NORTH);
        panel.add(logScroll, BorderLayout.CENTER);

        return panel;
    }

    private void ajustarUsuarioExtra() {
        String tipo = (String) usuarioTipoBox.getSelectedItem();
        if ("Profesor".equals(tipo)) {
            usuarioExtraLabel.setText("Departamento");
        } else {
            usuarioExtraLabel.setText("Matricula");
        }
    }

    private void ajustarMaterialExtra() {
        CardLayout layout = (CardLayout) materialExtrasPanel.getLayout();
        String tipo = (String) materialTipoBox.getSelectedItem();
        layout.show(materialExtrasPanel, tipo);
    }

    private void registrarUsuario() {
        String id = usuarioIdField.getText().trim();
        String nombre = usuarioNombreField.getText().trim();
        String extra = usuarioExtraField.getText().trim();
        String tipo = (String) usuarioTipoBox.getSelectedItem();

        if (id.isEmpty() || nombre.isEmpty() || extra.isEmpty()) {
            mostrarError("Completa todos los datos del usuario");
            return;
        }

        Usuario usuario;
        if ("Profesor".equals(tipo)) {
            usuario = new Profesor(id, nombre, extra);
        } else {
            usuario = new Estudiante(id, nombre, extra);
        }

        biblioteca.registrarUsuario(usuario);
        limpiarCamposUsuario();
        refrescarListas();
    }

    private void registrarMaterial() {
        String id = materialIdField.getText().trim();
        String titulo = materialTituloField.getText().trim();
        String tipo = (String) materialTipoBox.getSelectedItem();

        if (id.isEmpty() || titulo.isEmpty()) {
            mostrarError("Completa los datos basicos del material");
            return;
        }

        Material material;
        if ("Libro".equals(tipo)) {
            String autor = libroAutorField.getText().trim();
            String isbn = libroIsbnField.getText().trim();
            if (autor.isEmpty() || isbn.isEmpty()) {
                mostrarError("Completa autor e ISBN");
                return;
            }
            material = new Libro(id, titulo, autor, isbn);
        } else {
            String numeroTexto = revistaNumeroField.getText().trim();
            if (numeroTexto.isEmpty()) {
                mostrarError("Completa el numero de revista");
                return;
            }
            int numero;
            try {
                numero = Integer.parseInt(numeroTexto);
            } catch (NumberFormatException ex) {
                mostrarError("Numero de revista invalido");
                return;
            }
            material = new Revista(id, titulo, numero);
        }

        biblioteca.registrarMaterial(material);
        limpiarCamposMaterial();
        refrescarListas();
    }

    private void prestarMaterial() {
        Usuario usuario = obtenerUsuarioSeleccionado();
        Material material = obtenerMaterialSeleccionado();

        if (usuario == null || material == null) {
            mostrarError("Selecciona un usuario y un material");
            return;
        }

        biblioteca.prestar(material.getId(), usuario.getId());
        refrescarListas();
    }

    private void devolverMaterial() {
        Material material = obtenerMaterialSeleccionado();
        if (material == null) {
            mostrarError("Selecciona el material a devolver");
            return;
        }
        biblioteca.devolver(material.getId());
        refrescarListas();
    }

    private Usuario obtenerUsuarioSeleccionado() {
        int index = usuarioList.getSelectedIndex();
        if (index < 0) {
            return null;
        }
        return usuarioModel.getElementAt(index);
    }

    private Material obtenerMaterialSeleccionado() {
        int index = materialList.getSelectedIndex();
        if (index < 0) {
            return null;
        }
        return materialModel.getElementAt(index);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    private void limpiarCamposUsuario() {
        usuarioIdField.setText("");
        usuarioNombreField.setText("");
        usuarioExtraField.setText("");
    }

    private void limpiarCamposMaterial() {
        materialIdField.setText("");
        materialTituloField.setText("");
        libroAutorField.setText("");
        libroIsbnField.setText("");
        revistaNumeroField.setText("");
    }

    private void refrescarListas() {
        usuarioModel.clear();
        materialModel.clear();
        prestamoModel.clear();

        for (Usuario usuario : biblioteca.getUsuarios()) {
            usuarioModel.addElement(usuario);
        }
        for (Material material : biblioteca.getMateriales()) {
            materialModel.addElement(material);
        }
        for (Prestamo prestamo : biblioteca.getPrestamos()) {
            prestamoModel.addElement(prestamo);
        }
    }

    private void cargarDatosIniciales() {
        biblioteca.registrarUsuario(new Estudiante("U-01", "Ana", "MAT-1001"));
        biblioteca.registrarUsuario(new Profesor("U-02", "Luis", "Historia"));
        biblioteca.registrarMaterial(new Libro("M-01", "El mapa", "S. Rivera", "978-000"));
        biblioteca.registrarMaterial(new Revista("M-02", "Ciencia Hoy", 42));
    }

    @Override
    public void enviarMensaje(String mensaje) {
        logArea.append(mensaje + "\n");
    }
}
