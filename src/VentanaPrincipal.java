import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;


public class VentanaPrincipal extends Frame implements ActionListener {

    
    private ArrayList<Usuario>     usuarios     = new ArrayList<>();
    private ArrayList<Laboratorio> laboratorios = new ArrayList<>();
    private ArrayList<Reserva>     reservas     = new ArrayList<>();

    
    private CardLayout cards = new CardLayout();
    private Panel      panelCentral = new Panel(cards);

    
    private Button btnMenuUsuarios     = new Button("Usuarios");
    private Button btnMenuLaboratorios = new Button("Laboratorios");
    private Button btnMenuReservas     = new Button("Reservas");

    
    private TextField txtURut    = new TextField(15);
    private TextField txtUNombre = new TextField(25);
    private Choice    cboUTipo   = new Choice();
    private TextField txtUCorreo = new TextField(25);
    private Button    btnUAgregar  = new Button("Agregar");
    private Button    btnUEliminar = new Button("Eliminar");
    private java.awt.List lstUsuarios = new java.awt.List(10);
    private Label     lblUMensaje = new Label(" ");

    
    private TextField txtLCodigo  = new TextField(10);
    private TextField txtLNombre  = new TextField(25);
    private TextField txtLCap     = new TextField(5);
    private TextField txtLUbic    = new TextField(20);
    private TextField txtLEquip   = new TextField(25);
    private Button    btnLAgregar  = new Button("Agregar");
    private Button    btnLEliminar = new Button("Eliminar");
    private java.awt.List lstLaboratorios = new java.awt.List(10);
    private Label     lblLMensaje = new Label(" ");

    
    private TextField txtRRut    = new TextField(15);
    private TextField txtRLab    = new TextField(10);
    private TextField txtRFecha  = new TextField(12);
    private Choice    cboRBloque = new Choice();
    private TextField txtRMotivo = new TextField(30);
    private Button    btnRCrear    = new Button("Crear reserva");
    private Button    btnREliminar = new Button("Eliminar");
    private Button    btnRModificar = new Button("Modificar");
    private java.awt.List lstReservas = new java.awt.List(10);
    private Label     lblRMensaje = new Label(" ");
    private Choice    cboFiltroTipo  = new Choice();
    private TextField txtFiltroValor = new TextField(15);
    private Button    btnFiltrar     = new Button("Filtrar");
    private Button    btnVerTodas    = new Button("Ver todas");

   
    public VentanaPrincipal() {
        super("Sistema de Gestion de Laboratorios");
        setSize(700, 600);
        setLayout(new BorderLayout());

        
        usuarios     = Archivos.cargarUsuarios();
        laboratorios = Archivos.cargarLaboratorios();
        reservas     = Archivos.cargarReservas();

        construirMenu();
        construirPanelUsuarios();
        construirPanelLaboratorios();
        construirPanelReservas();

        add(panelCentral, BorderLayout.CENTER);
        cards.show(panelCentral, "usuarios");

        Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((pantalla.width - 700) / 2, (pantalla.height - 600) / 2);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                guardarTodo();
                dispose();
                System.exit(0);
            }
        });

        refrescarTodo();
        setVisible(true);
    }

    private void construirMenu() {
        Panel menu = new Panel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        menu.setBackground(new Color(50, 100, 160));

        btnMenuUsuarios.setBackground(new Color(80, 140, 200));
        btnMenuUsuarios.setForeground(Color.WHITE);
        btnMenuLaboratorios.setBackground(new Color(80, 140, 200));
        btnMenuLaboratorios.setForeground(Color.WHITE);
        btnMenuReservas.setBackground(new Color(80, 140, 200));
        btnMenuReservas.setForeground(Color.WHITE);

        btnMenuUsuarios.addActionListener(this);
        btnMenuLaboratorios.addActionListener(this);
        btnMenuReservas.addActionListener(this);

        menu.add(new Label("  "));
        menu.add(btnMenuUsuarios);
        menu.add(btnMenuLaboratorios);
        menu.add(btnMenuReservas);
        add(menu, BorderLayout.NORTH);
    }


    private void construirPanelUsuarios() {
        Panel panel = new Panel(new BorderLayout(5, 5));
        panel.setBackground(Color.WHITE);

        Label titulo = new Label("Gestion de Usuarios", Label.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(titulo, BorderLayout.NORTH);

        Panel form = new Panel(new GridLayout(6, 2, 5, 5));
        form.setBackground(new Color(240, 245, 255));
        cboUTipo.add("Estudiante");
        cboUTipo.add("Academico");
        cboUTipo.add("Funcionario");

        form.add(new Label("RUT:")); form.add(txtURut);
        form.add(new Label("Nombre:")); form.add(txtUNombre);
        form.add(new Label("Tipo:")); form.add(cboUTipo);
        form.add(new Label("Correo:")); form.add(txtUCorreo);
        form.add(btnUAgregar); form.add(btnUEliminar);
        form.add(lblUMensaje); form.add(new Label(""));

        btnUAgregar.addActionListener(this);
        btnUEliminar.addActionListener(this);

        panel.add(form, BorderLayout.WEST);
        panel.add(lstUsuarios, BorderLayout.CENTER);

        panelCentral.add(panel, "usuarios");
    }

    private void construirPanelLaboratorios() {
        Panel panel = new Panel(new BorderLayout(5, 5));
        panel.setBackground(Color.WHITE);

        Label titulo = new Label("Gestion de Laboratorios", Label.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(titulo, BorderLayout.NORTH);

        Panel form = new Panel(new GridLayout(7, 2, 5, 5));
        form.setBackground(new Color(240, 255, 240));
        form.add(new Label("Codigo (ej: LAB-101):")); form.add(txtLCodigo);
        form.add(new Label("Nombre:")); form.add(txtLNombre);
        form.add(new Label("Capacidad:")); form.add(txtLCap);
        form.add(new Label("Ubicacion:")); form.add(txtLUbic);
        form.add(new Label("Equipamiento:")); form.add(txtLEquip);
        form.add(btnLAgregar); form.add(btnLEliminar);
        form.add(lblLMensaje); form.add(new Label(""));

        btnLAgregar.addActionListener(this);
        btnLEliminar.addActionListener(this);

        panel.add(form, BorderLayout.WEST);
        panel.add(lstLaboratorios, BorderLayout.CENTER);

        panelCentral.add(panel, "laboratorios");
    }

    private void construirPanelReservas() {
        Panel panel = new Panel(new BorderLayout(5, 5));
        panel.setBackground(Color.WHITE);

        Label titulo = new Label("Gestion de Reservas", Label.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(titulo, BorderLayout.NORTH);

        Panel form = new Panel(new GridLayout(8, 2, 5, 5));
        form.setBackground(new Color(255, 248, 230));

        cboRBloque.add("08:00 - 09:30");
        cboRBloque.add("09:40 - 11:10");
        cboRBloque.add("11:20 - 12:50");
        cboRBloque.add("13:00 - 14:30");
        cboRBloque.add("14:40 - 16:10");
        cboRBloque.add("16:20 - 17:50");

        cboFiltroTipo.add("Por laboratorio");
        cboFiltroTipo.add("Por fecha");
        cboFiltroTipo.add("Por usuario");

        form.add(new Label("RUT usuario:")); form.add(txtRRut);
        form.add(new Label("Codigo lab:")); form.add(txtRLab);
        form.add(new Label("Fecha (dd/MM/yyyy):")); form.add(txtRFecha);
        form.add(new Label("Bloque:")); form.add(cboRBloque);
        form.add(new Label("Motivo:")); form.add(txtRMotivo);
        form.add(btnRCrear); form.add(btnREliminar);
        form.add(btnRModificar); form.add(new Label(""));
        form.add(lblRMensaje); form.add(new Label(""));

        btnRCrear.addActionListener(this);
        btnREliminar.addActionListener(this);
        btnRModificar.addActionListener(this);

        Panel pFiltro = new Panel(new FlowLayout(FlowLayout.LEFT, 5, 3));
        pFiltro.setBackground(new Color(230, 230, 230));
        pFiltro.add(new Label("Filtrar:"));
        pFiltro.add(cboFiltroTipo);
        pFiltro.add(txtFiltroValor);
        btnFiltrar.addActionListener(this);
        btnVerTodas.addActionListener(this);
        pFiltro.add(btnFiltrar);
        pFiltro.add(btnVerTodas);

        Panel derecha = new Panel(new BorderLayout());
        derecha.add(pFiltro, BorderLayout.NORTH);
        derecha.add(lstReservas, BorderLayout.CENTER);

        panel.add(form, BorderLayout.WEST);
        panel.add(derecha, BorderLayout.CENTER);

        panelCentral.add(panel, "reservas");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object fuente = e.getSource();

        if (fuente == btnMenuUsuarios)     { cards.show(panelCentral, "usuarios"); return; }
        if (fuente == btnMenuLaboratorios) { cards.show(panelCentral, "laboratorios"); return; }
        if (fuente == btnMenuReservas)     { cards.show(panelCentral, "reservas"); return; }

        if (fuente == btnUAgregar)  { agregarUsuario(); return; }
        if (fuente == btnUEliminar) { eliminarUsuario(); return; }

        if (fuente == btnLAgregar)  { agregarLaboratorio(); return; }
        if (fuente == btnLEliminar) { eliminarLaboratorio(); return; }

        if (fuente == btnRCrear)    { crearReserva(); return; }
        if (fuente == btnREliminar) { eliminarReserva(); return; }
        if (fuente == btnRModificar){ modificarReserva(); return; }
        if (fuente == btnFiltrar)   { filtrarReservas(); return; }
        if (fuente == btnVerTodas)  { refrescarListaReservas(reservas); return; }
    }

    
    private void agregarUsuario() {
        String rut    = txtURut.getText().trim();
        String nombre = txtUNombre.getText().trim();
        String tipo   = cboUTipo.getSelectedItem();
        String correo = txtUCorreo.getText().trim();

        if (rut.isEmpty() || nombre.isEmpty() || correo.isEmpty()) {
            lblUMensaje.setText("Complete todos los campos.");
            return;
        }

        for (Usuario u : usuarios) {
            if (u.getRut().equalsIgnoreCase(rut)) {
                lblUMensaje.setText("Ese RUT ya existe.");
                return;
            }
        }

        usuarios.add(new Usuario(rut, nombre, tipo, correo));
        Archivos.guardarUsuarios(usuarios);
        refrescarListaUsuarios();
        lblUMensaje.setText("Usuario agregado.");
        txtURut.setText(""); txtUNombre.setText(""); txtUCorreo.setText("");
    }

    private void eliminarUsuario() {
        int idx = lstUsuarios.getSelectedIndex();
        if (idx < 0) { lblUMensaje.setText("Seleccione un usuario."); return; }
        usuarios.remove(idx);
        Archivos.guardarUsuarios(usuarios);
        refrescarListaUsuarios();
        lblUMensaje.setText("Usuario eliminado.");
    }

    
    private void agregarLaboratorio() {
        String codigo = txtLCodigo.getText().trim().toUpperCase();
        String nombre = txtLNombre.getText().trim();
        String capStr = txtLCap.getText().trim();
        String ubic   = txtLUbic.getText().trim();
        String equip  = txtLEquip.getText().trim();

        if (codigo.isEmpty() || nombre.isEmpty() || capStr.isEmpty()) {
            lblLMensaje.setText("Complete los campos obligatorios.");
            return;
        }

        int capacidad;
        try {
            capacidad = Integer.parseInt(capStr);
        } catch (NumberFormatException e) {
            lblLMensaje.setText("Capacidad debe ser un numero.");
            return;
        }

        for (Laboratorio l : laboratorios) {
            if (l.getCodigo().equalsIgnoreCase(codigo)) {
                lblLMensaje.setText("Ese codigo ya existe.");
                return;
            }
        }

        laboratorios.add(new Laboratorio(codigo, nombre, capacidad, ubic, equip));
        Archivos.guardarLaboratorios(laboratorios);
        refrescarListaLaboratorios();
        lblLMensaje.setText("Laboratorio agregado.");
        txtLCodigo.setText(""); txtLNombre.setText(""); txtLCap.setText("");
        txtLUbic.setText(""); txtLEquip.setText("");
    }

    private void eliminarLaboratorio() {
        int idx = lstLaboratorios.getSelectedIndex();
        if (idx < 0) { lblLMensaje.setText("Seleccione un laboratorio."); return; }
        laboratorios.remove(idx);
        Archivos.guardarLaboratorios(laboratorios);
        refrescarListaLaboratorios();
        lblLMensaje.setText("Laboratorio eliminado.");
    }

    
    private void crearReserva() {
        String rut    = txtRRut.getText().trim();
        String lab    = txtRLab.getText().trim().toUpperCase();
        String fecha  = txtRFecha.getText().trim();
        String bloque = cboRBloque.getSelectedItem();
        String motivo = txtRMotivo.getText().trim();

        if (rut.isEmpty() || lab.isEmpty() || fecha.isEmpty() || motivo.isEmpty()) {
            lblRMensaje.setText("Complete todos los campos.");
            return;
        }

        if (!fecha.matches("\\d{2}/\\d{2}/\\d{4}")) {
            lblRMensaje.setText("Formato de fecha: dd/MM/yyyy");
            return;
        }

        boolean existeUsuario = false;
        for (Usuario u : usuarios) {
            if (u.getRut().equalsIgnoreCase(rut)) { existeUsuario = true; break; }
        }
        if (!existeUsuario) {
            lblRMensaje.setText("El usuario no existe.");
            return;
        }

        boolean existeLab = false;
        for (Laboratorio l : laboratorios) {
            if (l.getCodigo().equalsIgnoreCase(lab)) { existeLab = true; break; }
        }
        if (!existeLab) {
            lblRMensaje.setText("El laboratorio no existe.");
            return;
        }

        for (Reserva r : reservas) {
            if (r.getCodigoLab().equalsIgnoreCase(lab)
                    && r.getFecha().equals(fecha)
                    && r.getBloque().equals(bloque)) {
                lblRMensaje.setText("Conflicto: ese lab ya esta reservado.");
                return;
            }
        }

        reservas.add(new Reserva(rut, lab, fecha, bloque, motivo));
        Archivos.guardarReservas(reservas);
        refrescarListaReservas(reservas);
        lblRMensaje.setText("Reserva creada.");
        txtRRut.setText(""); txtRLab.setText(""); txtRFecha.setText(""); txtRMotivo.setText("");
    }

    private void eliminarReserva() {
        int idx = lstReservas.getSelectedIndex();
        if (idx < 0) { lblRMensaje.setText("Seleccione una reserva."); return; }
        String linea = lstReservas.getItem(idx);
        int id = extraerIdDeLinea(linea);
        for (int i = 0; i < reservas.size(); i++) {
            if (reservas.get(i).getId() == id) {
                reservas.remove(i);
                break;
            }
        }
        Archivos.guardarReservas(reservas);
        refrescarListaReservas(reservas);
        lblRMensaje.setText("Reserva eliminada.");
    }

    private void modificarReserva() {
        int idx = lstReservas.getSelectedIndex();
        if (idx < 0) { lblRMensaje.setText("Seleccione una reserva."); return; }

        String nuevaFecha  = txtRFecha.getText().trim();
        String nuevoBloque = cboRBloque.getSelectedItem();
        String nuevoMotivo = txtRMotivo.getText().trim();

        if (nuevaFecha.isEmpty() || nuevoMotivo.isEmpty()) {
            lblRMensaje.setText("Ingrese nueva fecha y motivo."); return;
        }
        if (!nuevaFecha.matches("\\d{2}/\\d{2}/\\d{4}")) {
            lblRMensaje.setText("Formato: dd/MM/yyyy"); return;
        }

        String linea = lstReservas.getItem(idx);
        int id = extraerIdDeLinea(linea);

        for (Reserva r : reservas) {
            if (r.getId() == id) {
                for (Reserva otra : reservas) {
                    if (otra.getId() != id
                            && otra.getCodigoLab().equalsIgnoreCase(r.getCodigoLab())
                            && otra.getFecha().equals(nuevaFecha)
                            && otra.getBloque().equals(nuevoBloque)) {
                        lblRMensaje.setText("Conflicto de horario.");
                        return;
                    }
                }
                r.setFecha(nuevaFecha);
                r.setBloque(nuevoBloque);
                r.setMotivo(nuevoMotivo);
                break;
            }
        }

        Archivos.guardarReservas(reservas);
        refrescarListaReservas(reservas);
        lblRMensaje.setText("Reserva modificada.");
    }

    private void filtrarReservas() {
        String valor = txtFiltroValor.getText().trim();
        if (valor.isEmpty()) { lblRMensaje.setText("Ingrese valor para filtrar."); return; }

        ArrayList<Reserva> resultado = new ArrayList<>();
        int tipoFiltro = cboFiltroTipo.getSelectedIndex();

        for (Reserva r : reservas) {
            if (tipoFiltro == 0 && r.getCodigoLab().equalsIgnoreCase(valor)) resultado.add(r);
            else if (tipoFiltro == 1 && r.getFecha().equals(valor)) resultado.add(r);
            else if (tipoFiltro == 2 && r.getRutUsuario().equalsIgnoreCase(valor)) resultado.add(r);
        }

        refrescarListaReservas(resultado);
        lblRMensaje.setText("Mostrando " + resultado.size() + " resultado(s).");
    }


    private void refrescarListaUsuarios() {
        lstUsuarios.removeAll();
        for (Usuario u : usuarios) lstUsuarios.add(u.toString());
    }

    private void refrescarListaLaboratorios() {
        lstLaboratorios.removeAll();
        for (Laboratorio l : laboratorios) lstLaboratorios.add(l.toString());
    }

    private void refrescarListaReservas(ArrayList<Reserva> lista) {
        lstReservas.removeAll();
        for (Reserva r : lista) lstReservas.add(r.toString());
    }

    private void refrescarTodo() {
        refrescarListaUsuarios();
        refrescarListaLaboratorios();
        refrescarListaReservas(reservas);
    }

    private int extraerIdDeLinea(String linea) {
        try {
            String sinHash = linea.substring(1); 
            String idStr = sinHash.split("\\|")[0].trim();
            return Integer.parseInt(idStr);
        } catch (Exception e) {
            return -1;
        }
    }

    private void guardarTodo() {
        Archivos.guardarUsuarios(usuarios);
        Archivos.guardarLaboratorios(laboratorios);
        Archivos.guardarReservas(reservas);
    }

    public static void main(String[] args) {
        new VentanaPrincipal();
    }
}
