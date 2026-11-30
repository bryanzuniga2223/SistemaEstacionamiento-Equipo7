package vista;

import estructuras.ArbolBST;
import estructuras.ColaPrioridad;
import estructuras.Grafo;
import estructuras.ListaCircularOrdenada;
import estructuras.Pila;
import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.swing.JOptionPane;
import modelo.BoletoEstacionamiento;
import modelo.BoletoPorHora;
import modelo.CobroSalida;
import modelo.Conductor;
import modelo.ConsultaTarifaSaldo;
import modelo.MovimientoEstacionamiento;
import modelo.Operador;
import modelo.PensionMensual;
import modelo.RegistroEntradaAbono;
import modelo.TransferenciaCajonSaldo;
import persistencia.GestorArchivos;

public class VentanaPrincipal extends javax.swing.JFrame {

    public VentanaPrincipal() {
        initComponents();
        inicializarBackend();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabPrincipal = new javax.swing.JTabbedPane();
        panelOperadores = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtRFC = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtApellidos = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtSalario = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        cmbTurno = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        txtCasetaAsignada = new javax.swing.JTextField();
        btnInsertarOperador = new javax.swing.JButton();
        btnBuscarOperador = new javax.swing.JButton();
        btnModificarOperador = new javax.swing.JButton();
        btnEliminarOperador = new javax.swing.JButton();
        btnRecorrerOperador = new javax.swing.JButton();
        btnSiguienteOperador = new javax.swing.JButton();
        btnAnteriorOperador = new javax.swing.JButton();
        btnLimpiarOperador = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtAreaOperadores = new javax.swing.JTextArea();
        panelConductores = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        txtCURP = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtNombreConductor = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtApellidosConductor = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtTelefonoConductor = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        txtCorreoConductor = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txtLicencia = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txtFechaRegistro = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        cmbTipoCliente = new javax.swing.JComboBox<>();
        btnModificarConductor = new javax.swing.JButton();
        btnEliminarConductor = new javax.swing.JButton();
        btnRecorrerConductor = new javax.swing.JButton();
        btnSiguienteConductor = new javax.swing.JButton();
        btnAnteriorConductor = new javax.swing.JButton();
        btnLimpiarConductor = new javax.swing.JButton();
        btnInsertarConductor = new javax.swing.JButton();
        btnBuscarConductor = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtAreaConductores = new javax.swing.JTextArea();
        panelBoletos = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        cmbModalidad = new javax.swing.JComboBox<>();
        jLabel18 = new javax.swing.JLabel();
        txtFolio = new javax.swing.JTextField();
        btnGenerarFolio = new javax.swing.JButton();
        jLabel19 = new javax.swing.JLabel();
        cmbCURPConductor = new javax.swing.JComboBox<>();
        jLabel20 = new javax.swing.JLabel();
        RFCoperador = new javax.swing.JComboBox<>();
        jLabel21 = new javax.swing.JLabel();
        txtPlacas = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        txtMarcaModelo = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        txtNivelCajon = new javax.swing.JTextField();
        jLabel24 = new javax.swing.JLabel();
        txtSaldoAbonado = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        cmbEstado = new javax.swing.JComboBox<>();
        pnlHora = new javax.swing.JPanel();
        jLabel26 = new javax.swing.JLabel();
        txtHoraEntrada = new javax.swing.JTextField();
        jLabel27 = new javax.swing.JLabel();
        txtTarifaHora = new javax.swing.JTextField();
        pnlPension = new javax.swing.JPanel();
        jLabel28 = new javax.swing.JLabel();
        txtFechaVencimiento = new javax.swing.JTextField();
        jLabel29 = new javax.swing.JLabel();
        txtCuotaMensual = new javax.swing.JTextField();
        btnInsertarBoleto = new javax.swing.JButton();
        btnBuscarBoleto = new javax.swing.JButton();
        btnModificarBoleto = new javax.swing.JButton();
        btnRecorrerBoletos = new javax.swing.JButton();
        btnAnteriorBoleto = new javax.swing.JButton();
        btnSiguienteBoleto = new javax.swing.JButton();
        btnEliminarBoleto = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtAreaBoletos = new javax.swing.JTextArea();
        jLabel30 = new javax.swing.JLabel();
        cmbCURPArbol = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        btnInorder = new javax.swing.JButton();
        btnPreorden = new javax.swing.JButton();
        btnPostorden = new javax.swing.JButton();
        panelArbol = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        txtAreaRecorridos = new javax.swing.JTextArea();
        panelCaseta = new javax.swing.JPanel();
        jLabel31 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel32 = new javax.swing.JLabel();
        lblEnEspera = new javax.swing.JLabel();
        btnEncolar = new javax.swing.JButton();
        btnPeek = new javax.swing.JButton();
        btnDesencolar = new javax.swing.JButton();
        btnContar = new javax.swing.JButton();
        btnLimpiarCaseta = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        txtAreaCola = new javax.swing.JTextArea();
        panelMovimientos = new javax.swing.JPanel();
        jLabel33 = new javax.swing.JLabel();
        cmbTipoMovimiento = new javax.swing.JComboBox<>();
        jLabel34 = new javax.swing.JLabel();
        txtIdMovimiento = new javax.swing.JTextField();
        jLabel35 = new javax.swing.JLabel();
        txtFechaHora = new javax.swing.JTextField();
        jLabel36 = new javax.swing.JLabel();
        txtMonto = new javax.swing.JTextField();
        jLabel37 = new javax.swing.JLabel();
        txtFolioOrigen = new javax.swing.JTextField();
        jLabel38 = new javax.swing.JLabel();
        txtFolioDestino = new javax.swing.JTextField();
        jLabel39 = new javax.swing.JLabel();
        lblTamPila = new javax.swing.JLabel();
        btnRegistrarMovimiento = new javax.swing.JButton();
        btnRevertirUltimo = new javax.swing.JButton();
        btnPeekPila = new javax.swing.JButton();
        btnBuscarMovimiento = new javax.swing.JButton();
        btnRecorrerMovimientos = new javax.swing.JButton();
        btnEliminarMovimiento = new javax.swing.JButton();
        btnAnteriorMovimiento = new javax.swing.JButton();
        btnSiguienteMovimiento = new javax.swing.JButton();
        jScrollPane6 = new javax.swing.JScrollPane();
        txtAreaMovimientos = new javax.swing.JTextArea();
        jScrollPane7 = new javax.swing.JScrollPane();
        txtAreaPila = new javax.swing.JTextArea();
        jLabel40 = new javax.swing.JLabel();
        cmbFolioInicio = new javax.swing.JComboBox<>();
        btnBFS = new javax.swing.JButton();
        btnDFS = new javax.swing.JButton();
        panelGrafo = new javax.swing.JPanel();
        jScrollPane8 = new javax.swing.JScrollPane();
        txtAreaRecorridoGrafo = new javax.swing.JTextArea();
        lblEstado = new javax.swing.JLabel();
        btnGuardarDatos = new javax.swing.JButton();
        btnCargarDatos = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema 7 - Estacionamiento");
        setSize(new java.awt.Dimension(1100, 750));

        jLabel1.setText("RFC:");

        jLabel2.setText("Nombre:");

        jLabel3.setText("Apellidos:");

        jLabel4.setText("Telefono:");

        jLabel5.setText("Correo:");

        jLabel6.setText("Salario:");

        jLabel7.setText("Turno:");

        cmbTurno.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Matutino", "Vespertino", "Nocturno" }));

        jLabel8.setText("Caseta Asignada:");

        btnInsertarOperador.setText("Insertar");

        btnBuscarOperador.setText("Buscar por RFC");

        btnModificarOperador.setText("Modificar");

        btnEliminarOperador.setText("Eliminar");

        btnRecorrerOperador.setText("Recorrer Ciclo");

        btnSiguienteOperador.setText("Siguiente >");

        btnAnteriorOperador.setText("< Anterior");

        btnLimpiarOperador.setText("Limpiar");

        txtAreaOperadores.setEditable(false);
        txtAreaOperadores.setColumns(20);
        txtAreaOperadores.setRows(5);
        jScrollPane1.setViewportView(txtAreaOperadores);

        javax.swing.GroupLayout panelOperadoresLayout = new javax.swing.GroupLayout(panelOperadores);
        panelOperadores.setLayout(panelOperadoresLayout);
        panelOperadoresLayout.setHorizontalGroup(
            panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelOperadoresLayout.createSequentialGroup()
                .addGroup(panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelOperadoresLayout.createSequentialGroup()
                        .addGroup(panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(panelOperadoresLayout.createSequentialGroup()
                                .addComponent(btnInsertarOperador, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnBuscarOperador, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(panelOperadoresLayout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtRFC)
                                    .addComponent(txtNombre)
                                    .addComponent(txtApellidos)
                                    .addComponent(txtTelefono)
                                    .addComponent(txtCorreo)
                                    .addComponent(txtSalario)
                                    .addComponent(cmbTurno, 0, 150, Short.MAX_VALUE)
                                    .addComponent(txtCasetaAsignada)))
                            .addGroup(panelOperadoresLayout.createSequentialGroup()
                                .addComponent(btnModificarOperador, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnEliminarOperador, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(panelOperadoresLayout.createSequentialGroup()
                                .addComponent(btnAnteriorOperador, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnSiguienteOperador, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelOperadoresLayout.createSequentialGroup()
                                .addGap(66, 66, 66)
                                .addComponent(btnRecorrerOperador, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 481, Short.MAX_VALUE))
                    .addGroup(panelOperadoresLayout.createSequentialGroup()
                        .addGap(62, 62, 62)
                        .addComponent(btnLimpiarOperador, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        panelOperadoresLayout.setVerticalGroup(
            panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelOperadoresLayout.createSequentialGroup()
                .addGroup(panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelOperadoresLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(txtRFC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtApellidos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtSalario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(cmbTurno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txtCasetaAsignada, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(panelOperadoresLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnInsertarOperador)
                    .addComponent(btnBuscarOperador))
                .addGap(12, 12, 12)
                .addGroup(panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnEliminarOperador)
                    .addComponent(btnModificarOperador, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnRecorrerOperador)
                .addGap(12, 12, 12)
                .addGroup(panelOperadoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAnteriorOperador)
                    .addComponent(btnSiguienteOperador))
                .addGap(18, 18, 18)
                .addComponent(btnLimpiarOperador)
                .addContainerGap(151, Short.MAX_VALUE))
        );

        tabPrincipal.addTab("Operadores", panelOperadores);

        jLabel9.setText("CURP:");

        txtCURP.addActionListener(this::txtCURPActionPerformed);

        jLabel10.setText("Nombre:");

        jLabel11.setText("Apellidos:");

        jLabel12.setText("Telefono:");

        jLabel13.setText("Correo:");

        jLabel14.setText("Licencia:");

        jLabel15.setText("Fecha Registro:");

        jLabel16.setText("Tipo Cliente:");

        cmbTipoCliente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Discapacidad / Adulto Mayor", "Pensión / Abonado Preferente", "Visitante General" }));

        btnModificarConductor.setText("Modificar");

        btnEliminarConductor.setText("Eliminar");

        btnRecorrerConductor.setText("Recorrer Ciclo");

        btnSiguienteConductor.setText("Siguiente >");

        btnAnteriorConductor.setText("< Anterior");

        btnLimpiarConductor.setText("Limpiar");

        btnInsertarConductor.setText("Insertar");

        btnBuscarConductor.setText("Buscar por CURP");

        txtAreaConductores.setEditable(false);
        txtAreaConductores.setColumns(20);
        txtAreaConductores.setRows(5);
        jScrollPane2.setViewportView(txtAreaConductores);

        javax.swing.GroupLayout panelConductoresLayout = new javax.swing.GroupLayout(panelConductores);
        panelConductores.setLayout(panelConductoresLayout);
        panelConductoresLayout.setHorizontalGroup(
            panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelConductoresLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(panelConductoresLayout.createSequentialGroup()
                            .addComponent(btnInsertarConductor, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(btnBuscarConductor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(panelConductoresLayout.createSequentialGroup()
                            .addComponent(btnModificarConductor, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(btnEliminarConductor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(panelConductoresLayout.createSequentialGroup()
                            .addComponent(btnAnteriorConductor, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(btnSiguienteConductor, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(panelConductoresLayout.createSequentialGroup()
                            .addGap(66, 66, 66)
                            .addComponent(btnRecorrerConductor, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(panelConductoresLayout.createSequentialGroup()
                        .addGap(62, 62, 62)
                        .addComponent(btnLimpiarConductor, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelConductoresLayout.createSequentialGroup()
                        .addGroup(panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtLicencia, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtCorreoConductor, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTelefonoConductor, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtApellidosConductor, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNombreConductor, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbTipoCliente, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCURP, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtFechaRegistro))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 448, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panelConductoresLayout.setVerticalGroup(
            panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelConductoresLayout.createSequentialGroup()
                .addGroup(panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelConductoresLayout.createSequentialGroup()
                        .addGroup(panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(txtCURP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10)
                            .addComponent(txtNombreConductor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(txtApellidosConductor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(14, 14, 14)
                        .addGroup(panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel12)
                            .addComponent(txtTelefonoConductor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel13)
                            .addComponent(txtCorreoConductor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel14)
                            .addComponent(txtLicencia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel15)
                            .addComponent(txtFechaRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel16)
                            .addComponent(cmbTipoCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnInsertarConductor)
                    .addComponent(btnBuscarConductor))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnEliminarConductor)
                    .addComponent(btnModificarConductor, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnRecorrerConductor)
                .addGap(12, 12, 12)
                .addGroup(panelConductoresLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAnteriorConductor)
                    .addComponent(btnSiguienteConductor))
                .addGap(18, 18, 18)
                .addComponent(btnLimpiarConductor)
                .addContainerGap(141, Short.MAX_VALUE))
        );

        tabPrincipal.addTab("Conductores", panelConductores);

        jLabel17.setText("Modalidad:");

        cmbModalidad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "BoletoPorHora", "PensionMensual" }));
        cmbModalidad.addActionListener(this::cmbModalidadActionPerformed);

        jLabel18.setText("Folio:");

        txtFolio.setEditable(false);

        btnGenerarFolio.setText("Generar Folio");

        jLabel19.setText("CURP Conductor:");

        cmbCURPConductor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "(Sin Conductores)" }));

        jLabel20.setText("RFC Operador:");

        RFCoperador.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "(Sin Operadores)" }));

        jLabel21.setText("Placas:");

        jLabel22.setText("Marca/Modelo:");

        jLabel23.setText("Nivel y Cajon");

        jLabel24.setText("Saldo Abonado:");

        jLabel25.setText("Estado:");

        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Activo", "Pagado", "Cancelado", "Vencido" }));

        jLabel26.setText("Hora Entrada:");

        jLabel27.setText("Tarifa por Hora:");

        javax.swing.GroupLayout pnlHoraLayout = new javax.swing.GroupLayout(pnlHora);
        pnlHora.setLayout(pnlHoraLayout);
        pnlHoraLayout.setHorizontalGroup(
            pnlHoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHoraLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlHoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlHoraLayout.createSequentialGroup()
                        .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtTarifaHora))
                    .addGroup(pnlHoraLayout.createSequentialGroup()
                        .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                        .addComponent(txtHoraEntrada, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        pnlHoraLayout.setVerticalGroup(
            pnlHoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHoraLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlHoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtHoraEntrada, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel26))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlHoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel27)
                    .addComponent(txtTarifaHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel28.setText("Fecha Vencimiento:");

        jLabel29.setText("Cuota Mensual:");

        javax.swing.GroupLayout pnlPensionLayout = new javax.swing.GroupLayout(pnlPension);
        pnlPension.setLayout(pnlPensionLayout);
        pnlPensionLayout.setHorizontalGroup(
            pnlPensionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPensionLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlPensionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jLabel29, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel28, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlPensionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtFechaVencimiento, javax.swing.GroupLayout.DEFAULT_SIZE, 146, Short.MAX_VALUE)
                    .addComponent(txtCuotaMensual)))
        );
        pnlPensionLayout.setVerticalGroup(
            pnlPensionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPensionLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlPensionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel28)
                    .addComponent(txtFechaVencimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlPensionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel29)
                    .addComponent(txtCuotaMensual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        btnInsertarBoleto.setText("Insertar");

        btnBuscarBoleto.setText("Buscar por Folio");

        btnModificarBoleto.setText("Modificar");

        btnRecorrerBoletos.setText("Recorrer Ciclo");

        btnAnteriorBoleto.setText("< Anterior");

        btnSiguienteBoleto.setText("Siguiente >");

        btnEliminarBoleto.setText("Eliminar");

        txtAreaBoletos.setEditable(false);
        txtAreaBoletos.setColumns(20);
        txtAreaBoletos.setRows(5);
        jScrollPane3.setViewportView(txtAreaBoletos);

        jLabel30.setText("CURP para el arbol:");

        cmbCURPArbol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "(Selecciona CURP)" }));

        jButton1.setText("Generar Arbol");

        btnInorder.setText("Inorden");

        btnPreorden.setText("Preorden");

        btnPostorden.setText("Postorden");

        javax.swing.GroupLayout panelArbolLayout = new javax.swing.GroupLayout(panelArbol);
        panelArbol.setLayout(panelArbolLayout);
        panelArbolLayout.setHorizontalGroup(
            panelArbolLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        panelArbolLayout.setVerticalGroup(
            panelArbolLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 154, Short.MAX_VALUE)
        );

        txtAreaRecorridos.setEditable(false);
        txtAreaRecorridos.setColumns(20);
        txtAreaRecorridos.setRows(5);
        jScrollPane5.setViewportView(txtAreaRecorridos);

        javax.swing.GroupLayout panelBoletosLayout = new javax.swing.GroupLayout(panelBoletos);
        panelBoletos.setLayout(panelBoletosLayout);
        panelBoletosLayout.setHorizontalGroup(
            panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBoletosLayout.createSequentialGroup()
                .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBoletosLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelBoletosLayout.createSequentialGroup()
                                .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel25, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel24, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel23, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel22, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel21, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel20, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(RFCoperador, 0, 145, Short.MAX_VALUE)
                                    .addComponent(txtPlacas)
                                    .addComponent(txtMarcaModelo)
                                    .addComponent(txtNivelCajon)
                                    .addComponent(txtSaldoAbonado)
                                    .addComponent(cmbEstado, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(panelBoletosLayout.createSequentialGroup()
                                .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, 80, Short.MAX_VALUE))
                                    .addComponent(jLabel19))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelBoletosLayout.createSequentialGroup()
                                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(txtFolio)
                                            .addComponent(cmbCURPConductor, 0, 145, Short.MAX_VALUE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnGenerarFolio))
                                    .addComponent(cmbModalidad, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(panelBoletosLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnInsertarBoleto, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnModificarBoleto, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAnteriorBoleto, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(33, 33, 33)
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnBuscarBoleto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnRecorrerBoletos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnSiguienteBoleto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(panelBoletosLayout.createSequentialGroup()
                        .addGap(76, 76, 76)
                        .addComponent(btnEliminarBoleto, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBoletosLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnlHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBoletosLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnlPension, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelArbol, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelBoletosLayout.createSequentialGroup()
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelBoletosLayout.createSequentialGroup()
                                .addComponent(btnInorder, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnPreorden, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnPostorden, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelBoletosLayout.createSequentialGroup()
                                .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbCURPArbol, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton1)))
                        .addGap(0, 15, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panelBoletosLayout.setVerticalGroup(
            panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBoletosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelBoletosLayout.createSequentialGroup()
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel17)
                            .addComponent(cmbModalidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel18)
                            .addComponent(txtFolio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnGenerarFolio))
                        .addGap(6, 6, 6)
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel19)
                            .addComponent(cmbCURPConductor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(RFCoperador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel20))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel21)
                            .addComponent(txtPlacas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel22)
                            .addComponent(txtMarcaModelo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel23)
                            .addComponent(txtNivelCajon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel24)
                            .addComponent(txtSaldoAbonado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel25)
                            .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnlHora, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnlPension, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBoletosLayout.createSequentialGroup()
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(panelArbol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBoletosLayout.createSequentialGroup()
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnInsertarBoleto)
                            .addComponent(btnBuscarBoleto))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnModificarBoleto)
                            .addComponent(btnRecorrerBoletos))
                        .addGap(9, 9, 9)
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAnteriorBoleto)
                            .addComponent(btnSiguienteBoleto))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEliminarBoleto))
                    .addGroup(panelBoletosLayout.createSequentialGroup()
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnInorder)
                            .addComponent(btnPreorden)
                            .addComponent(btnPostorden))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelBoletosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel30)
                            .addComponent(cmbCURPArbol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton1))))
                .addContainerGap(53, Short.MAX_VALUE))
        );

        tabPrincipal.addTab("Boletos", panelBoletos);

        jLabel31.setText("CURP Conductor:");

        jLabel32.setText("En Espera:");

        lblEnEspera.setText("0");

        btnEncolar.setText("Encolar");

        btnPeek.setText("Ver Siguiente");

        btnDesencolar.setText("Desencolar");

        btnContar.setText("Contar en espera");

        btnLimpiarCaseta.setText("Limpiar");

        txtAreaCola.setEditable(false);
        txtAreaCola.setColumns(20);
        txtAreaCola.setRows(5);
        txtAreaCola.setText("P1 Discapacidad / Adulto Mayor, P2 Pensión / Abonado Preferente, P3 Visitante General.");
        jScrollPane4.setViewportView(txtAreaCola);

        javax.swing.GroupLayout panelCasetaLayout = new javax.swing.GroupLayout(panelCaseta);
        panelCaseta.setLayout(panelCasetaLayout);
        panelCasetaLayout.setHorizontalGroup(
            panelCasetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCasetaLayout.createSequentialGroup()
                .addGroup(panelCasetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelCasetaLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(panelCasetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelCasetaLayout.createSequentialGroup()
                                .addGroup(panelCasetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(panelCasetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jTextField1, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)
                                    .addComponent(lblEnEspera, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(panelCasetaLayout.createSequentialGroup()
                                .addGroup(panelCasetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(btnDesencolar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 115, Short.MAX_VALUE)
                                    .addComponent(btnEncolar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(panelCasetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(btnPeek, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnContar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                    .addGroup(panelCasetaLayout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addComponent(btnLimpiarCaseta, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 444, Short.MAX_VALUE))
        );
        panelCasetaLayout.setVerticalGroup(
            panelCasetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCasetaLayout.createSequentialGroup()
                .addGroup(panelCasetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelCasetaLayout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(panelCasetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel31)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelCasetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel32)
                            .addComponent(lblEnEspera))
                        .addGap(18, 18, 18)
                        .addGroup(panelCasetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnEncolar)
                            .addComponent(btnPeek))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelCasetaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnDesencolar)
                            .addComponent(btnContar))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnLimpiarCaseta))
                    .addGroup(panelCasetaLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 309, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(256, Short.MAX_VALUE))
        );

        tabPrincipal.addTab("Caseta", panelCaseta);

        jLabel33.setText("Tipo Movimiento:");

        cmbTipoMovimiento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "RegistroEntradaAbono", "ConsultaTarifaSaldo", "CobroSalida", "TransferenciaCajonSaldo" }));

        jLabel34.setText("ID Movimiento:");

        jLabel35.setText("Fecha y Hora:");

        jLabel36.setText("Monto:");

        jLabel37.setText("Folio Origen:");

        jLabel38.setText("Folio Destino:");

        jLabel39.setText("Tam. Pila:");

        lblTamPila.setText("0 / 10");

        btnRegistrarMovimiento.setText("Registrar Mov");

        btnRevertirUltimo.setText("Revertir ult");

        btnPeekPila.setText("Ver Tope");

        btnBuscarMovimiento.setText("Buscar Folio");

        btnRecorrerMovimientos.setText("Recorrer ciclo");

        btnEliminarMovimiento.setText("Eliminar");

        btnAnteriorMovimiento.setText("< Anterior");

        btnSiguienteMovimiento.setText("Siguiente >");

        txtAreaMovimientos.setEditable(false);
        txtAreaMovimientos.setColumns(20);
        txtAreaMovimientos.setRows(5);
        jScrollPane6.setViewportView(txtAreaMovimientos);

        txtAreaPila.setEditable(false);
        txtAreaPila.setColumns(20);
        txtAreaPila.setRows(5);
        txtAreaPila.setText("Pila de deserción - últimos 10.");
        jScrollPane7.setViewportView(txtAreaPila);

        jLabel40.setText("Folio inicio:");

        cmbFolioInicio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "(Selecciona Folio)" }));

        btnBFS.setText("BFS");

        btnDFS.setText("DFS");

        javax.swing.GroupLayout panelGrafoLayout = new javax.swing.GroupLayout(panelGrafo);
        panelGrafo.setLayout(panelGrafoLayout);
        panelGrafoLayout.setHorizontalGroup(
            panelGrafoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        panelGrafoLayout.setVerticalGroup(
            panelGrafoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        txtAreaRecorridoGrafo.setEditable(false);
        txtAreaRecorridoGrafo.setColumns(20);
        txtAreaRecorridoGrafo.setRows(5);
        jScrollPane8.setViewportView(txtAreaRecorridoGrafo);

        javax.swing.GroupLayout panelMovimientosLayout = new javax.swing.GroupLayout(panelMovimientos);
        panelMovimientos.setLayout(panelMovimientosLayout);
        panelMovimientosLayout.setHorizontalGroup(
            panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMovimientosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelMovimientosLayout.createSequentialGroup()
                        .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(btnAnteriorMovimiento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnRecorrerMovimientos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnPeekPila, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnRegistrarMovimiento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel39, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel38, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel37, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel36, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel35, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel34, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel33, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(cmbTipoMovimiento, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtIdMovimiento)
                                .addComponent(txtFechaHora)
                                .addComponent(txtMonto)
                                .addComponent(txtFolioOrigen)
                                .addComponent(txtFolioDestino)
                                .addComponent(lblTamPila, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(btnSiguienteMovimiento, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnEliminarMovimiento, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnBuscarMovimiento, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnRevertirUltimo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addComponent(jScrollPane8, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(18, 18, 18)
                .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelMovimientosLayout.createSequentialGroup()
                        .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane7))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelMovimientosLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbFolioInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnBFS, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnDFS, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(panelGrafo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        panelMovimientosLayout.setVerticalGroup(
            panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMovimientosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelMovimientosLayout.createSequentialGroup()
                        .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel33)
                            .addComponent(cmbTipoMovimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel34)
                            .addComponent(txtIdMovimiento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel35)
                            .addComponent(txtFechaHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel36)
                            .addComponent(txtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel37)
                            .addComponent(txtFolioOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel38)
                            .addComponent(txtFolioDestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel39)
                            .addComponent(lblTamPila))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnRegistrarMovimiento)
                            .addComponent(btnRevertirUltimo))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnPeekPila)
                            .addComponent(btnBuscarMovimiento))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnRecorrerMovimientos)
                            .addComponent(btnEliminarMovimiento))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAnteriorMovimiento)
                            .addComponent(btnSiguienteMovimiento)))
                    .addComponent(jScrollPane6)
                    .addComponent(jScrollPane7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel40)
                    .addComponent(cmbFolioInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBFS)
                    .addComponent(btnDFS))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelMovimientosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane8, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                    .addComponent(panelGrafo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(34, Short.MAX_VALUE))
        );

        tabPrincipal.addTab("Movimientos", panelMovimientos);

        lblEstado.setText("Listo");

        btnGuardarDatos.setText("Guardar Datos");

        btnCargarDatos.setText("Cargar Datos");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabPrincipal)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 735, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnGuardarDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnCargarDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(tabPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 606, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardarDatos)
                    .addComponent(btnCargarDatos))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private static final String INTEGRANTES = "Equipo 7 - Gonzalez Nuñez Isai, Zuñiga De Leon Bryan";

    private ListaCircularOrdenada<Operador> listaOperadores = new ListaCircularOrdenada<Operador>();
    private ListaCircularOrdenada<Conductor> listaConductores = new ListaCircularOrdenada<Conductor>();
    private ListaCircularOrdenada<BoletoEstacionamiento> listaBoletos = new ListaCircularOrdenada<BoletoEstacionamiento>();
    private ListaCircularOrdenada<MovimientoEstacionamiento> listaMovimientos = new ListaCircularOrdenada<MovimientoEstacionamiento>();
    private Pila<MovimientoEstacionamiento> pilaDesercion = new Pila<MovimientoEstacionamiento>();
    private ColaPrioridad<Conductor> colaCaseta = new ColaPrioridad<Conductor>();
    private ArbolBST<BoletoEstacionamiento> arbolBoletos = new ArbolBST<BoletoEstacionamiento>();
    private Grafo<String> grafoTransferencias = new Grafo<String>();
    private PanelArbolCanvas canvasArbol;
    private PanelGrafoCanvas canvasGrafo;
    private String curpArbolActual = "";
    private int contadorMovimiento = 1;
    private javax.swing.Timer timerRecorrido;

    private void inicializarBackend() {

        setTitle("Sistema 7 - Estacionamiento | " + INTEGRANTES);
        txtFolio.setEditable(true);
        canvasArbol = new PanelArbolCanvas();
        panelArbol.setPreferredSize(panelArbol.getPreferredSize());
        panelArbol.setLayout(new BorderLayout());
        panelArbol.add(canvasArbol, BorderLayout.CENTER);
        canvasGrafo = new PanelGrafoCanvas();
        panelGrafo.setPreferredSize(panelGrafo.getPreferredSize());
        panelGrafo.setLayout(new BorderLayout());
        panelGrafo.add(canvasGrafo, BorderLayout.CENTER);
        arbolBoletos.setEtiqueta(b -> b.getFolio());
        canvasArbol.setArbol(arbolBoletos);
        canvasGrafo.setGrafo(grafoTransferencias);

        try {
            GestorArchivos.cargarTodo(listaOperadores, listaConductores, listaBoletos, listaMovimientos);
            reconstruirPilaYGrafo();
        } catch (Exception e) {
            lblEstado.setText("Sin datos previos, se empieza vacio.");
        }

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                guardarDatos();
                System.out.println("=== FIN: " + INTEGRANTES + " ===");
            }
        });
        configurarAreas();
        cablearBotones();
        aplicarModalidad();
        actualizarVistas();
    }

    private void configurarAreas() {
        javax.swing.JTextArea[] areas = {txtAreaOperadores, txtAreaConductores, txtAreaBoletos,
            txtAreaMovimientos, txtAreaPila, txtAreaCola, txtAreaRecorridos, txtAreaRecorridoGrafo};
        for (int i = 0; i < areas.length; i++) {
            areas[i].setLineWrap(true);
            areas[i].setWrapStyleWord(true);
            areas[i].getCaret().setSelectionVisible(true);
        }
    }

    private void mostrar(javax.swing.JTextArea area, String texto) {
        area.setText(texto);
        area.setCaretPosition(0);
    }

    private void resaltar(javax.swing.JTextArea area, int posicion) {
        if (posicion < 1) return;
        String t = area.getText();
        int inicio = 0;
        for (int i = 1; i < posicion; i++) {
            int salto = t.indexOf('\n', inicio);
            if (salto < 0) return;
            inicio = salto + 1;
        }
        int fin = t.indexOf('\n', inicio);
        if (fin < 0) fin = t.length();
        area.requestFocusInWindow();
        area.select(inicio, fin);
    }

    // Recorrido ciclico animado: revela un elemento a la vez (cada 160 ms) y
    // resalta el ultimo mostrado con el resaltar() que ya existia. Al terminar
    // deja exactamente el mismo texto que recorrer(). Solo codigo: no toca
    // el .form, no crea componentes nuevos ni cambia tamanos.
    private <T extends Comparable<T>> void animarRecorrido(ListaCircularOrdenada<T> lista, javax.swing.JTextArea area, Class<T> clase) {
        if (timerRecorrido != null) timerRecorrido.stop();
        lista.reiniciarCursor();
        if (lista.vacia()) {
            mostrar(area, lista.recorrer());
            ok("Ciclo: 0 (lista vacia)");
            return;
        }
        T[] arr = lista.toArreglo(clase);
        final int total = arr.length;
        final int[] paso = {0};
        area.setText("");
        lblEstado.setText("Recorriendo: 0 de " + total + "...");
        timerRecorrido = new javax.swing.Timer(160, e -> {
            paso[0]++;
            StringBuilder sb = new StringBuilder();
            sb.append("Recorrido ciclico: ").append(paso[0]).append(" de ").append(total).append("\n");
            for (int i = 0; i < paso[0]; i++) {
                sb.append(i + 1).append(". ").append(arr[i].toString()).append("\n");
            }
            if (paso[0] < total) {
                sb.append("...\n");
                area.setText(sb.toString());
                lblEstado.setText("Recorriendo: " + paso[0] + " de " + total + "...");
                resaltar(area, paso[0] + 1);
            } else {
                ((javax.swing.Timer) e.getSource()).stop();
                mostrar(area, lista.recorrer());
                ok("Ciclo: " + total);
            }
        });
        timerRecorrido.start();
    }

    private double redondear(double v) {
        return Math.round(v * 100.0) / 100.0;
    }

    private boolean vacio(String t) { return t == null || t.trim().isEmpty(); }

    private boolean esEntero(String t) {
        if (vacio(t)) return false;
        try { Integer.parseInt(t.trim()); return true; } catch (NumberFormatException e) { return false; }
    }

    private boolean esDecimal(String t) {
        if (vacio(t)) return false;
        try { Double.parseDouble(t.trim()); return true; } catch (NumberFormatException e) { return false; }
    }

    private boolean esRFC(String t) {
        return t != null && t.trim().toUpperCase().matches("[A-Z0-9]{10,13}");
    }

    private boolean esCURP(String t) {
        return t != null && t.trim().toUpperCase().matches("[A-Z0-9]{18}");
    }

    private boolean esFolio(String t) {
        return t != null && t.trim().matches("[0-9]{10}");
    }

    private boolean esFecha(String t) {
        if (vacio(t)) return false;
        try { LocalDate.parse(t.trim()); return true; } catch (DateTimeParseException e) { return false; }
    }

    private boolean esFechaHora(String t) {
        if (vacio(t)) return false;
        try { LocalDateTime.parse(t.trim(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")); return true; }
        catch (DateTimeParseException e) { return false; }
    }

    private String ahora() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    private void error(String mensaje) {
        try {
            JOptionPane.showMessageDialog(this, mensaje, "Validacion", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {

        }
        lblEstado.setText(mensaje);
    }

    private void info(String mensaje) {
        try {
            JOptionPane.showMessageDialog(this, mensaje);
        } catch (Exception e) {

        }
        lblEstado.setText(mensaje);
    }

    private void ok(String mensaje) {
        lblEstado.setText(mensaje);
    }

    private String texto(javax.swing.JComboBox<String> c) {
        Object o = c.getSelectedItem();
        return o == null ? "" : o.toString();
    }

    private void ponerCombo(javax.swing.JComboBox<String> c, String valor) {
        c.removeAllItems();
        c.addItem(valor);
        c.setSelectedItem(valor);
    }

    private void refrescarCombo(javax.swing.JComboBox<String> c, String[] valores, String placeholder) {
        Object sel = c.getSelectedItem();
        c.removeAllItems();
        if (valores.length == 0 || !placeholder.startsWith("(Sin")) c.addItem(placeholder);
        for (int i = 0; i < valores.length; i++) c.addItem(valores[i]);
        if (sel != null) c.setSelectedItem(sel.toString());
        if (c.getSelectedIndex() < 0 && c.getItemCount() > 0) c.setSelectedIndex(0);
    }

    private Operador buscarOperador(String rfc) {
        Operador[] arr = listaOperadores.toArreglo(Operador.class);
        for (int i = 0; i < arr.length; i++) if (arr[i].getRfc().equals(rfc)) return arr[i];
        return null;
    }

    private Conductor buscarConductor(String curp) {
        Conductor[] arr = listaConductores.toArreglo(Conductor.class);
        for (int i = 0; i < arr.length; i++) if (arr[i].getCurp().equals(curp)) return arr[i];
        return null;
    }

    private BoletoEstacionamiento buscarBoleto(String folio) {
        BoletoEstacionamiento[] arr = listaBoletos.toArreglo(BoletoEstacionamiento.class);
        for (int i = 0; i < arr.length; i++) if (arr[i].getFolio().equals(folio)) return arr[i];
        return null;
    }

    private MovimientoEstacionamiento buscarMovimiento(String id) {
        MovimientoEstacionamiento[] arr = listaMovimientos.toArreglo(MovimientoEstacionamiento.class);
        for (int i = 0; i < arr.length; i++) if (arr[i].getIdMovimiento().equals(id)) return arr[i];
        return null;
    }

    private String siguienteFolio() {
        long max = 1000000000L;
        BoletoEstacionamiento[] arr = listaBoletos.toArreglo(BoletoEstacionamiento.class);
        for (int i = 0; i < arr.length; i++) {
            try {
                long f = Long.parseLong(arr[i].getFolio());
                if (f > max) max = f;
            } catch (NumberFormatException e) {  }
        }
        return String.valueOf(max + 1);
    }

    private String siguienteIdMovimiento() {
        String id;
        do {
            id = "MOV-" + String.format("%03d", contadorMovimiento++);
        } while (buscarMovimiento(id) != null);
        return id;
    }

    private void reconstruirPilaYGrafo() {
        pilaDesercion.vaciar();
        grafoTransferencias.vaciar();
        MovimientoEstacionamiento[] arr = listaMovimientos.toArreglo(MovimientoEstacionamiento.class);

        for (int i = 0; i < arr.length; i++) {
            pilaDesercion.push(arr[i]);
            if (arr[i] instanceof TransferenciaCajonSaldo) {
                TransferenciaCajonSaldo t = (TransferenciaCajonSaldo) arr[i];
                grafoTransferencias.agregarArista(t.getFolioBoletoOrigen(), t.getFolioBoletoDestino(), t.getMonto());
            }
        }

    }

    private void regenerarGrafo() {
        grafoTransferencias.vaciar();
        MovimientoEstacionamiento[] arr = listaMovimientos.toArreglo(MovimientoEstacionamiento.class);
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] instanceof TransferenciaCajonSaldo) {
                TransferenciaCajonSaldo t = (TransferenciaCajonSaldo) arr[i];
                grafoTransferencias.agregarArista(t.getFolioBoletoOrigen(), t.getFolioBoletoDestino(), t.getMonto());
            }
        }
        canvasGrafo.setGrafo(grafoTransferencias);
    }

    private void actualizarVistas() {
        mostrar(txtAreaOperadores, listaOperadores.recorrer());
        mostrar(txtAreaConductores, listaConductores.recorrer());
        mostrar(txtAreaBoletos, listaBoletos.recorrer());
        mostrar(txtAreaMovimientos, listaMovimientos.recorrer());
        mostrar(txtAreaPila, "Pila de desercion - ultimos 10.\n" + pilaDesercion.listar());
        mostrar(txtAreaCola, "P1 Discapacidad / Adulto Mayor, P2 Pension / Abonado Preferente, P3 Visitante General.\n" + colaCaseta.listar());
        lblEnEspera.setText(String.valueOf(colaCaseta.tam()));
        lblTamPila.setText(pilaDesercion.tam() + " / 10");

        Conductor[] cons = listaConductores.toArreglo(Conductor.class);
        String[] curps = new String[cons.length];
        for (int i = 0; i < cons.length; i++) curps[i] = cons[i].getCurp();
        refrescarCombo(cmbCURPConductor, curps, "(Sin Conductores)");
        refrescarCombo(cmbCURPArbol, curps, "(Selecciona CURP)");
        Operador[] ops = listaOperadores.toArreglo(Operador.class);
        String[] rfcs = new String[ops.length];
        for (int i = 0; i < ops.length; i++) rfcs[i] = ops[i].getRfc();
        refrescarCombo(RFCoperador, rfcs, "(Sin Operadores)");
        BoletoEstacionamiento[] bols = listaBoletos.toArreglo(BoletoEstacionamiento.class);
        String[] folios = new String[bols.length];
        for (int i = 0; i < bols.length; i++) folios[i] = bols[i].getFolio();
        refrescarCombo(cmbFolioInicio, folios, "(Selecciona Folio)");
        canvasArbol.repaint();
        canvasGrafo.repaint();
    }

    private boolean guardarDatos() {
        try {
            GestorArchivos.guardarTodo(listaOperadores, listaConductores, listaBoletos, listaMovimientos);
            ok("Datos guardados en datos/.");
            return true;
        } catch (Exception e) {
            error("No se pudieron guardar los datos: " + e.getMessage());
            return false;
        }
    }

    private boolean cargarDatos() {
        try {
            listaOperadores.vaciar();
            listaConductores.vaciar();
            listaBoletos.vaciar();
            listaMovimientos.vaciar();
            colaCaseta.vaciar();
            GestorArchivos.cargarTodo(listaOperadores, listaConductores, listaBoletos, listaMovimientos);
            reconstruirPilaYGrafo();
            arbolBoletos.vaciar();
            canvasArbol.setArbol(arbolBoletos);
            curpArbolActual = "";
            mostrar(txtAreaRecorridos, "");
            mostrar(txtAreaRecorridoGrafo, "");
            actualizarVistas();
            ok("Datos cargados desde datos/.");
            return true;
        } catch (Exception e) {
            error("No se pudieron cargar los datos: " + e.getMessage());
            return false;
        }
    }

    private void aplicarModalidad() {
        String mod = texto(cmbModalidad);
        pnlHora.setVisible("BoletoPorHora".equals(mod));
        pnlPension.setVisible("PensionMensual".equals(mod));
        pnlHora.revalidate();
        pnlPension.revalidate();
    }

    private void cablearBotones() {

        btnInsertarOperador.addActionListener(e -> insertarOperador());
        btnBuscarOperador.addActionListener(e -> buscarOperadorForm());
        btnModificarOperador.addActionListener(e -> modificarOperador());
        btnEliminarOperador.addActionListener(e -> eliminarOperador());
        btnRecorrerOperador.addActionListener(e -> animarRecorrido(listaOperadores, txtAreaOperadores, Operador.class));
        btnAnteriorOperador.addActionListener(e -> navegarOperador(false));
        btnSiguienteOperador.addActionListener(e -> navegarOperador(true));
        btnLimpiarOperador.addActionListener(e -> limpiarOperador());

        btnInsertarConductor.addActionListener(e -> insertarConductor());
        btnBuscarConductor.addActionListener(e -> buscarConductorForm());
        btnModificarConductor.addActionListener(e -> modificarConductor());
        btnEliminarConductor.addActionListener(e -> eliminarConductor());
        btnRecorrerConductor.addActionListener(e -> animarRecorrido(listaConductores, txtAreaConductores, Conductor.class));
        btnAnteriorConductor.addActionListener(e -> navegarConductor(false));
        btnSiguienteConductor.addActionListener(e -> navegarConductor(true));
        btnLimpiarConductor.addActionListener(e -> limpiarConductor());

        btnGenerarFolio.addActionListener(e -> { txtFolio.setText(siguienteFolio()); ok("Folio generado: " + txtFolio.getText()); });
        btnInsertarBoleto.addActionListener(e -> insertarBoleto());
        btnBuscarBoleto.addActionListener(e -> buscarBoletoForm());
        btnModificarBoleto.addActionListener(e -> modificarBoleto());
        btnEliminarBoleto.addActionListener(e -> eliminarBoleto());
        btnRecorrerBoletos.addActionListener(e -> animarRecorrido(listaBoletos, txtAreaBoletos, BoletoEstacionamiento.class));
        btnAnteriorBoleto.addActionListener(e -> navegarBoleto(false));
        btnSiguienteBoleto.addActionListener(e -> navegarBoleto(true));
        cmbModalidad.addActionListener(e -> aplicarModalidad());

        jButton1.addActionListener(e -> generarArbol());
        btnInorder.addActionListener(e -> mostrarRecorrido("inorden"));
        btnPreorden.addActionListener(e -> mostrarRecorrido("preorden"));
        btnPostorden.addActionListener(e -> mostrarRecorrido("postorden"));

        btnEncolar.addActionListener(e -> encolar());
        btnDesencolar.addActionListener(e -> desencolar());
        btnPeek.addActionListener(e -> peekCola());
        btnContar.addActionListener(e -> { info("En espera: " + colaCaseta.tam() + " conductor(es)."); ok("En espera: " + colaCaseta.tam()); });
        btnLimpiarCaseta.addActionListener(e -> { jTextField1.setText(""); ok("Campo CURP limpio."); });

        btnRegistrarMovimiento.addActionListener(e -> registrarMovimiento());
        btnRevertirUltimo.addActionListener(e -> revertirUltimo());
        btnPeekPila.addActionListener(e -> peekPila());
        btnBuscarMovimiento.addActionListener(e -> buscarMovimientoForm());
        btnRecorrerMovimientos.addActionListener(e -> animarRecorrido(listaMovimientos, txtAreaMovimientos, MovimientoEstacionamiento.class));
        btnEliminarMovimiento.addActionListener(e -> eliminarMovimiento());
        btnAnteriorMovimiento.addActionListener(e -> navegarMovimiento(false));
        btnSiguienteMovimiento.addActionListener(e -> navegarMovimiento(true));
        btnBFS.addActionListener(e -> mostrarRecorridoGrafo("BFS"));
        btnDFS.addActionListener(e -> mostrarRecorridoGrafo("DFS"));

        btnGuardarDatos.addActionListener(e -> { if (guardarDatos()) info("Datos guardados en la carpeta datos/."); });
        btnCargarDatos.addActionListener(e -> { if (cargarDatos()) info("Datos cargados desde la carpeta datos/."); });
    }

    private void navegarOperador(boolean adelante) {
        Operador o = adelante ? listaOperadores.siguiente() : listaOperadores.anterior();
        if (o == null) { error("La lista de operadores esta vacia."); return; }
        mostrarOperador(o);
        mostrar(txtAreaOperadores, listaOperadores.recorrer());
        resaltar(txtAreaOperadores, listaOperadores.posicionActual());
        ok("Operador " + listaOperadores.posicionActual() + " de " + listaOperadores.tam());
    }

    private void navegarConductor(boolean adelante) {
        Conductor c = adelante ? listaConductores.siguiente() : listaConductores.anterior();
        if (c == null) { error("La lista de conductores esta vacia."); return; }
        mostrarConductor(c);
        mostrar(txtAreaConductores, listaConductores.recorrer());
        resaltar(txtAreaConductores, listaConductores.posicionActual());
        ok("Conductor " + listaConductores.posicionActual() + " de " + listaConductores.tam());
    }

    private void navegarBoleto(boolean adelante) {
        BoletoEstacionamiento b = adelante ? listaBoletos.siguiente() : listaBoletos.anterior();
        if (b == null) { error("La lista de boletos esta vacia."); return; }
        mostrarBoleto(b);
        mostrar(txtAreaBoletos, listaBoletos.recorrer());
        resaltar(txtAreaBoletos, listaBoletos.posicionActual());
        ok("Boleto " + listaBoletos.posicionActual() + " de " + listaBoletos.tam());
    }

    private void navegarMovimiento(boolean adelante) {
        MovimientoEstacionamiento m = adelante ? listaMovimientos.siguiente() : listaMovimientos.anterior();
        if (m == null) { error("La lista de movimientos esta vacia."); return; }
        mostrarMovimiento(m);
        mostrar(txtAreaMovimientos, listaMovimientos.recorrer());
        resaltar(txtAreaMovimientos, listaMovimientos.posicionActual());
        ok("Movimiento " + listaMovimientos.posicionActual() + " de " + listaMovimientos.tam());
    }

    private void insertarOperador() {
        String rfc = txtRFC.getText().trim().toUpperCase();
        if (vacio(rfc) || vacio(txtNombre.getText()) || vacio(txtApellidos.getText())
                || vacio(txtTelefono.getText()) || vacio(txtCorreo.getText())
                || vacio(txtCasetaAsignada.getText())) {
            error("Operador: llena todos los campos (RFC, nombre, apellidos, telefono, correo y caseta).");
            return;
        }
        if (!esRFC(rfc)) { error("RFC invalido: debe tener de 10 a 13 caracteres alfanumericos."); return; }
        if (!esDecimal(txtSalario.getText())) { error("Salario: escribe un numero (ej. 8500 o 8500.50)."); return; }
        double salario = Double.parseDouble(txtSalario.getText().trim());
        if (salario < 0) { error("Salario: no puede ser negativo."); return; }
        if (!txtCorreo.getText().contains("@")) { error("Correo: debe contener @."); return; }
        Operador o = new Operador(rfc, txtNombre.getText().trim(), txtApellidos.getText().trim(),
                txtTelefono.getText().trim(), txtCorreo.getText().trim(), texto(cmbTurno),
                txtCasetaAsignada.getText().trim(), salario);
        if (!listaOperadores.insertar(o)) { error("Ya existe un operador con ese RFC."); return; }
        actualizarVistas();
        ok("Operador insertado: " + rfc);
    }

    private void buscarOperadorForm() {
        String rfc = txtRFC.getText().trim().toUpperCase();
        if (vacio(rfc)) { error("Escribe el RFC a buscar."); return; }
        Operador o = buscarOperador(rfc);
        if (o == null) { error("No hay operador con RFC " + rfc + "."); return; }
        mostrarOperador(o);
        ok("Operador encontrado: " + rfc);
    }

    private void mostrarOperador(Operador o) {
        if (o == null) { error("La lista de operadores esta vacia."); return; }
        txtRFC.setText(o.getRfc());
        txtNombre.setText(o.getNombre());
        txtApellidos.setText(o.getApellidos());
        txtTelefono.setText(o.getTelefono());
        txtCorreo.setText(o.getCorreo());
        cmbTurno.setSelectedItem(o.getTurno());
        txtCasetaAsignada.setText(o.getCasetaAsignada());
        txtSalario.setText(String.valueOf(o.getSalario()));
    }

    private void modificarOperador() {
        String rfc = txtRFC.getText().trim().toUpperCase();
        Operador o = buscarOperador(rfc);
        if (o == null) { error("No hay operador con RFC " + rfc + " para modificar."); return; }
        if (vacio(txtNombre.getText()) || vacio(txtApellidos.getText()) || vacio(txtCasetaAsignada.getText())) {
            error("Operador: nombre, apellidos y caseta no pueden quedar vacios."); return;
        }
        if (vacio(txtTelefono.getText()) || vacio(txtCorreo.getText())) {
            error("Operador: telefono y correo no pueden quedar vacios."); return;
        }
        if (!txtCorreo.getText().contains("@")) { error("Correo: debe contener @."); return; }
        if (!esDecimal(txtSalario.getText())) { error("Salario: escribe un numero."); return; }
        double salario = Double.parseDouble(txtSalario.getText().trim());
        if (salario < 0) { error("Salario: no puede ser negativo."); return; }
        o.setNombre(txtNombre.getText().trim());
        o.setApellidos(txtApellidos.getText().trim());
        o.setTelefono(txtTelefono.getText().trim());
        o.setCorreo(txtCorreo.getText().trim());
        o.setTurno(texto(cmbTurno));
        o.setCasetaAsignada(txtCasetaAsignada.getText().trim());
        o.setSalario(salario);
        actualizarVistas();
        ok("Operador modificado: " + rfc);
    }

    private void eliminarOperador() {
        String rfc = txtRFC.getText().trim().toUpperCase();
        Operador o = buscarOperador(rfc);
        if (o == null) { error("No hay operador con RFC " + rfc + " para eliminar."); return; }
        listaOperadores.eliminar(o);
        limpiarOperador();
        actualizarVistas();
        ok("Operador eliminado: " + rfc);
    }

    private void limpiarOperador() {
        txtRFC.setText("");
        txtNombre.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtSalario.setText("");
        txtCasetaAsignada.setText("");
    }

    private void insertarConductor() {
        String curp = txtCURP.getText().trim().toUpperCase();
        if (vacio(curp) || vacio(txtNombreConductor.getText()) || vacio(txtApellidosConductor.getText())
                || vacio(txtTelefonoConductor.getText()) || vacio(txtCorreoConductor.getText())
                || vacio(txtLicencia.getText()) || vacio(txtFechaRegistro.getText())) {
            error("Conductor: llena todos los campos.");
            return;
        }
        if (!esCURP(curp)) { error("CURP invalida: debe tener 18 caracteres alfanumericos."); return; }
        if (!esFecha(txtFechaRegistro.getText())) { error("Fecha de registro: usa el formato yyyy-MM-dd (ej. 2026-11-22)."); return; }
        if (!txtCorreoConductor.getText().contains("@")) { error("Correo: debe contener @."); return; }
        Conductor c = new Conductor(curp, txtNombreConductor.getText().trim(), txtApellidosConductor.getText().trim(),
                txtTelefonoConductor.getText().trim(), txtCorreoConductor.getText().trim(),
                texto(cmbTipoCliente), txtLicencia.getText().trim(), txtFechaRegistro.getText().trim());
        if (!listaConductores.insertar(c)) { error("Ya existe un conductor con esa CURP."); return; }
        actualizarVistas();
        ok("Conductor insertado: " + curp);
    }

    private void buscarConductorForm() {
        String curp = txtCURP.getText().trim().toUpperCase();
        if (vacio(curp)) { error("Escribe la CURP a buscar."); return; }
        Conductor c = buscarConductor(curp);
        if (c == null) { error("No hay conductor con CURP " + curp + "."); return; }
        mostrarConductor(c);
        ok("Conductor encontrado: " + curp);
    }

    private void mostrarConductor(Conductor c) {
        if (c == null) { error("La lista de conductores esta vacia."); return; }
        txtCURP.setText(c.getCurp());
        txtNombreConductor.setText(c.getNombre());
        txtApellidosConductor.setText(c.getApellidos());
        txtTelefonoConductor.setText(c.getTelefono());
        txtCorreoConductor.setText(c.getCorreo());
        cmbTipoCliente.setSelectedItem(c.getTipoCliente());
        txtLicencia.setText(c.getLicencia());
        txtFechaRegistro.setText(c.getFechaRegistro());
    }

    private void modificarConductor() {
        String curp = txtCURP.getText().trim().toUpperCase();
        Conductor c = buscarConductor(curp);
        if (c == null) { error("No hay conductor con CURP " + curp + " para modificar."); return; }
        if (vacio(txtNombreConductor.getText()) || vacio(txtApellidosConductor.getText())
                || vacio(txtLicencia.getText()) || vacio(txtFechaRegistro.getText())) {
            error("Conductor: ningun campo puede quedar vacio."); return;
        }
        if (vacio(txtTelefonoConductor.getText()) || vacio(txtCorreoConductor.getText())) {
            error("Conductor: telefono y correo no pueden quedar vacios."); return;
        }
        if (!txtCorreoConductor.getText().contains("@")) { error("Correo: debe contener @."); return; }
        if (!esFecha(txtFechaRegistro.getText())) { error("Fecha de registro: usa el formato yyyy-MM-dd."); return; }
        c.setNombre(txtNombreConductor.getText().trim());
        c.setApellidos(txtApellidosConductor.getText().trim());
        c.setTelefono(txtTelefonoConductor.getText().trim());
        c.setCorreo(txtCorreoConductor.getText().trim());
        c.setTipoCliente(texto(cmbTipoCliente));
        c.setLicencia(txtLicencia.getText().trim());
        c.setFechaRegistro(txtFechaRegistro.getText().trim());
        actualizarVistas();
        ok("Conductor modificado: " + curp);
    }

    private void eliminarConductor() {
        String curp = txtCURP.getText().trim().toUpperCase();
        Conductor c = buscarConductor(curp);
        if (c == null) { error("No hay conductor con CURP " + curp + " para eliminar."); return; }

        BoletoEstacionamiento[] bols = listaBoletos.toArreglo(BoletoEstacionamiento.class);
        for (int i = 0; i < bols.length; i++) {
            if (bols[i].getCurpConductor().equals(curp) && "Activo".equals(bols[i].getEstado())) {
                error("No se puede eliminar: el conductor tiene activo el boleto " + bols[i].getFolio() + ".");
                return;
            }
        }
        if (colaCaseta.contiene(c)) {
            error("No se puede eliminar: el conductor tiene un turno pendiente en la caseta.");
            return;
        }
        listaConductores.eliminar(c);
        if (curp.equals(curpArbolActual)) {
            arbolBoletos.vaciar();
            canvasArbol.setArbol(arbolBoletos);
            curpArbolActual = "";
            mostrar(txtAreaRecorridos, "");
        }
        limpiarConductor();
        actualizarVistas();
        ok("Conductor eliminado: " + curp);
    }

    private void limpiarConductor() {
        txtCURP.setText("");
        txtNombreConductor.setText("");
        txtApellidosConductor.setText("");
        txtTelefonoConductor.setText("");
        txtCorreoConductor.setText("");
        txtLicencia.setText("");
        txtFechaRegistro.setText("");
    }

    private void insertarBoleto() {
        String modalidad = texto(cmbModalidad);
        String folio = txtFolio.getText().trim();
        if (vacio(folio)) {
            folio = siguienteFolio();
            txtFolio.setText(folio);
        }
        if (!esFolio(folio)) { error("Folio invalido: debe tener exactamente 10 digitos."); return; }
        String curp = texto(cmbCURPConductor);
        String rfc = texto(RFCoperador);
        if (curp.startsWith("(Sin") || vacio(curp)) { error("Elige un conductor (CURP) existente."); return; }
        if (rfc.startsWith("(Sin") || vacio(rfc)) { error("Elige un operador (RFC) existente."); return; }
        if (buscarConductor(curp) == null) { error("Esa CURP no corresponde a un conductor registrado."); return; }
        if (buscarOperador(rfc) == null) { error("Ese RFC no corresponde a un operador registrado."); return; }
        if (vacio(txtPlacas.getText()) || vacio(txtMarcaModelo.getText())) {
            error("Boleto: placas y marca/modelo no pueden quedar vacios."); return;
        }
        if (!esEntero(txtNivelCajon.getText())) { error("Nivel/cajon: escribe un numero entero (ej. 2)."); return; }
        int nivel = Integer.parseInt(txtNivelCajon.getText().trim());
        if (nivel < 0) { error("Nivel/cajon: no puede ser negativo."); return; }
        if (!esDecimal(txtSaldoAbonado.getText())) { error("Saldo abonado: escribe un numero (ej. 0 o 150.50)."); return; }
        double saldo = redondear(Double.parseDouble(txtSaldoAbonado.getText().trim()));
        if (saldo < 0) { error("Saldo abonado: no puede ser negativo."); return; }
        BoletoEstacionamiento b;
        if ("BoletoPorHora".equals(modalidad)) {
            if (vacio(txtHoraEntrada.getText())) { error("Boleto por hora: escribe la hora de entrada."); return; }
            if (!esDecimal(txtTarifaHora.getText())) { error("Tarifa por hora: escribe un numero."); return; }
            double tarifa = Double.parseDouble(txtTarifaHora.getText().trim());
            if (tarifa <= 0) { error("Tarifa por hora: debe ser mayor que 0."); return; }
            b = new BoletoPorHora(folio, curp, rfc, txtPlacas.getText().trim(), txtMarcaModelo.getText().trim(),
                    nivel, saldo, texto(cmbEstado), txtHoraEntrada.getText().trim(), tarifa);
        } else if ("PensionMensual".equals(modalidad)) {
            if (vacio(txtFechaVencimiento.getText()) || !esFecha(txtFechaVencimiento.getText())) {
                error("Pension: escribe la fecha de vencimiento en formato yyyy-MM-dd."); return;
            }
            if (!esDecimal(txtCuotaMensual.getText())) { error("Cuota mensual: escribe un numero."); return; }
            double cuota = Double.parseDouble(txtCuotaMensual.getText().trim());
            if (cuota <= 0) { error("Cuota mensual: debe ser mayor que 0."); return; }
            b = new PensionMensual(folio, curp, rfc, txtPlacas.getText().trim(), txtMarcaModelo.getText().trim(),
                    nivel, saldo, texto(cmbEstado), txtFechaVencimiento.getText().trim(), cuota);
        } else {
            error("Elige la modalidad: BoletoPorHora o PensionMensual.");
            return;
        }
        if (!listaBoletos.insertar(b)) { error("Ya existe un boleto con el folio " + folio + "."); return; }
        if (curpArbolActual.equals(b.getCurpConductor())) regenerarArbol();
        actualizarVistas();
        ok("Boleto insertado: folio " + folio);
    }

    private void buscarBoletoForm() {
        String folio = txtFolio.getText().trim();
        if (vacio(folio)) { error("Escribe el folio a buscar."); return; }
        BoletoEstacionamiento b = buscarBoleto(folio);
        if (b == null) { error("No hay boleto con folio " + folio + "."); return; }
        mostrarBoleto(b);
        ok("Boleto encontrado: " + folio);
    }

    private void mostrarBoleto(BoletoEstacionamiento b) {
        if (b == null) { error("La lista de boletos esta vacia."); return; }
        cmbModalidad.setSelectedItem(b.getModalidad());
        aplicarModalidad();
        txtFolio.setText(b.getFolio());
        cmbCURPConductor.setSelectedItem(b.getCurpConductor());
        RFCoperador.setSelectedItem(b.getRfcOperador());
        txtPlacas.setText(b.getPlacasVehiculo());
        txtMarcaModelo.setText(b.getMarcaModelo());
        txtNivelCajon.setText(String.valueOf(b.getNivelCajon()));
        txtSaldoAbonado.setText(String.valueOf(b.getSaldoAbonado()));
        cmbEstado.setSelectedItem(b.getEstado());
        if (b instanceof BoletoPorHora) {
            BoletoPorHora h = (BoletoPorHora) b;
            txtHoraEntrada.setText(h.getHoraEntrada());
            txtTarifaHora.setText(String.valueOf(h.getTarifaHora()));
        } else if (b instanceof PensionMensual) {
            PensionMensual pm = (PensionMensual) b;
            txtFechaVencimiento.setText(pm.getFechaVencimiento());
            txtCuotaMensual.setText(String.valueOf(pm.getCuotaMensual()));
        }
    }

    private void modificarBoleto() {
        String folio = txtFolio.getText().trim();
        BoletoEstacionamiento b = buscarBoleto(folio);
        if (b == null) { error("No hay boleto con folio " + folio + " para modificar."); return; }
        if (vacio(txtPlacas.getText()) || vacio(txtMarcaModelo.getText())) {
            error("Boleto: placas y marca/modelo no pueden quedar vacios."); return;
        }
        if (!esEntero(txtNivelCajon.getText())) { error("Nivel/cajon: escribe un numero entero."); return; }
        int nivel = Integer.parseInt(txtNivelCajon.getText().trim());
        if (nivel < 0) { error("Nivel/cajon: no puede ser negativo."); return; }
        if (!esDecimal(txtSaldoAbonado.getText())) { error("Saldo abonado: escribe un numero."); return; }
        double saldo = redondear(Double.parseDouble(txtSaldoAbonado.getText().trim()));
        if (saldo < 0) { error("Saldo abonado: no puede ser negativo."); return; }
        if (b instanceof BoletoPorHora) {
            if (vacio(txtHoraEntrada.getText())) { error("Boleto por hora: escribe la hora de entrada."); return; }
            if (!esDecimal(txtTarifaHora.getText()) || Double.parseDouble(txtTarifaHora.getText().trim()) <= 0) {
                error("Tarifa por hora: debe ser un numero mayor que 0."); return;
            }
            BoletoPorHora h = (BoletoPorHora) b;
            h.setHoraEntrada(txtHoraEntrada.getText().trim());
            h.setTarifaHora(Double.parseDouble(txtTarifaHora.getText().trim()));
        } else if (b instanceof PensionMensual) {
            if (!esFecha(txtFechaVencimiento.getText())) {
                error("Pension: escribe la fecha de vencimiento en formato yyyy-MM-dd."); return;
            }
            if (!esDecimal(txtCuotaMensual.getText()) || Double.parseDouble(txtCuotaMensual.getText().trim()) <= 0) {
                error("Cuota mensual: debe ser un numero mayor que 0."); return;
            }
            PensionMensual pm = (PensionMensual) b;
            pm.setFechaVencimiento(txtFechaVencimiento.getText().trim());
            pm.setCuotaMensual(Double.parseDouble(txtCuotaMensual.getText().trim()));
        }
        b.setPlacasVehiculo(txtPlacas.getText().trim());
        b.setMarcaModelo(txtMarcaModelo.getText().trim());
        b.setNivelCajon(nivel);
        b.setSaldoAbonado(saldo);
        b.setEstado(texto(cmbEstado));
        if (curpArbolActual.equals(b.getCurpConductor())) regenerarArbol();
        actualizarVistas();
        ok("Boleto modificado: folio " + folio);
    }

    private void eliminarBoleto() {
        String folio = txtFolio.getText().trim();
        BoletoEstacionamiento b = buscarBoleto(folio);
        if (b == null) { error("No hay boleto con folio " + folio + " para eliminar."); return; }
        if ("Activo".equals(b.getEstado())) {
            error("No se puede eliminar: el boleto esta Activo. Cambia su estado primero.");
            return;
        }
        if (b.getSaldoAbonado() != 0) {
            error("No se puede eliminar: el saldo debe ser $0.00 (ahora es $" + b.getSaldoAbonado() + ").");
            return;
        }
        listaBoletos.eliminar(b);
        if (curpArbolActual.equals(b.getCurpConductor())) regenerarArbol();
        actualizarVistas();
        ok("Boleto eliminado: folio " + folio);
    }

    private void generarArbol() {
        String curp = texto(cmbCURPArbol);
        if (curp.startsWith("(Selecciona") || vacio(curp)) {
            error("Elige una CURP para generar el arbol.");
            return;
        }
        curpArbolActual = curp;
        regenerarArbol();
        if (arbolBoletos.vacio()) {
            ok("Arbol vacio: el conductor no tiene boletos.");
        } else {
            ok("Arbol generado con " + arbolBoletos.tam() + " boleto(s) del conductor " + curp + ".");
        }
        actualizarVistas();
    }

    private void regenerarArbol() {
        if (vacio(curpArbolActual)) return;
        BoletoEstacionamiento[] bols = listaBoletos.toArreglo(BoletoEstacionamiento.class);
        int n = 0;
        for (int i = 0; i < bols.length; i++) {
            if (bols[i].getCurpConductor().equals(curpArbolActual)) n++;
        }
        BoletoEstacionamiento[] delConductor = new BoletoEstacionamiento[n];
        int k = 0;
        for (int i = 0; i < bols.length; i++) {
            if (bols[i].getCurpConductor().equals(curpArbolActual)) delConductor[k++] = bols[i];
        }
        arbolBoletos.construirBalanceado(delConductor);
        canvasArbol.setArbol(arbolBoletos);
        if (n == 0) {
            mostrar(txtAreaRecorridos, "Ese conductor no tiene boletos.");
        } else {
            mostrar(txtAreaRecorridos, "Inorden: " + arbolBoletos.inorden());
        }
    }

    private void mostrarRecorrido(String tipo) {
        if (arbolBoletos.vacio()) {
            error("Primero genera el arbol con una CURP.");
            return;
        }
        if ("inorden".equals(tipo)) mostrar(txtAreaRecorridos, "Inorden: " + arbolBoletos.inorden());
        else if ("preorden".equals(tipo)) mostrar(txtAreaRecorridos, "Preorden: " + arbolBoletos.preorden());
        else mostrar(txtAreaRecorridos, "Postorden: " + arbolBoletos.postorden());
        ok("Recorrido " + tipo + " mostrado.");
    }

    private void encolar() {
        String curp = jTextField1.getText().trim().toUpperCase();
        if (vacio(curp)) { error("Escribe la CURP del conductor que pide acceso."); return; }
        Conductor c = buscarConductor(curp);
        if (c == null) { error("Esa CURP no corresponde a un conductor registrado."); return; }
        if (!colaCaseta.encolar(c, c.getPrioridad())) {
            error("Ese conductor ya tiene un turno en espera.");
            return;
        }
        actualizarVistas();
        ok("En espera: " + c.nombreCompleto() + " (P" + c.getPrioridad() + "). En total: " + colaCaseta.tam());
    }

    private void desencolar() {
        Conductor c = colaCaseta.desencolar();
        if (c == null) { error("La cola esta vacia: nadie en espera."); return; }
        actualizarVistas();
        info("Acceso autorizado a:\n" + c.nombreCompleto() + "\nCURP: " + c.getCurp() + "\nTipo: " + c.getTipoCliente());
        ok("Acceso dado a " + c.getCurp() + ". En espera: " + colaCaseta.tam());
    }

    private void peekCola() {
        Conductor c = colaCaseta.peek();
        if (c == null) { error("La cola esta vacia: nadie en espera."); return; }
        info("Siguiente en la cola:\n" + c.nombreCompleto() + "\nCURP: " + c.getCurp() + "\nTipo: " + c.getTipoCliente() + " (P" + c.getPrioridad() + ")");
        ok("Siguiente: " + c.getCurp());
    }

    private MovimientoEstacionamiento crearMovimiento(String id, String fechaHora, double monto, String origen, String destino) {
        String tipo = texto(cmbTipoMovimiento);
        if ("RegistroEntradaAbono".equals(tipo)) return new RegistroEntradaAbono(id, fechaHora, monto, origen);
        if ("ConsultaTarifaSaldo".equals(tipo)) return new ConsultaTarifaSaldo(id, fechaHora, monto, origen);
        if ("CobroSalida".equals(tipo)) return new CobroSalida(id, fechaHora, monto, origen);
        return new TransferenciaCajonSaldo(id, fechaHora, monto, origen, destino);
    }

    private String aplicarMovimiento(MovimientoEstacionamiento m) {
        BoletoEstacionamiento origen = buscarBoleto(m.getFolioBoletoOrigen());
        if (origen == null) return "El folio de origen no existe.";
        if (m instanceof RegistroEntradaAbono) {
            origen.setSaldoAbonado(redondear(origen.getSaldoAbonado() + m.getMonto()));
        } else if (m instanceof CobroSalida) {
            String vig = problemaVigencia(origen, m.getFechaHora());
            if (vig != null) return vig;
            if (m.getMonto() > origen.getSaldoAbonado()) return "Cobro mayor que el saldo del boleto ($" + origen.getSaldoAbonado() + ").";
            origen.setSaldoAbonado(redondear(origen.getSaldoAbonado() - m.getMonto()));
            if (origen.getSaldoAbonado() == 0) origen.setEstado("Pagado");
        } else if (m instanceof TransferenciaCajonSaldo) {
            TransferenciaCajonSaldo t = (TransferenciaCajonSaldo) m;
            BoletoEstacionamiento destino = buscarBoleto(t.getFolioBoletoDestino());
            if (destino == null) return "El folio de destino no existe.";
            String vig = problemaVigencia(origen, m.getFechaHora());
            if (vig != null) return vig;
            if (m.getMonto() > origen.getSaldoAbonado()) return "Transferencia mayor que el saldo del boleto origen ($" + origen.getSaldoAbonado() + ").";
            origen.setSaldoAbonado(redondear(origen.getSaldoAbonado() - m.getMonto()));
            destino.setSaldoAbonado(redondear(destino.getSaldoAbonado() + m.getMonto()));
        }
        return null;
    }

    private String problemaVigencia(BoletoEstacionamiento b, String fechaHora) {
        if (!"Activo".equals(b.getEstado())) {
            return "El boleto " + b.getFolio() + " no esta vigente (estado: " + b.getEstado() + ").";
        }
        if (b instanceof PensionMensual) {
            String venc = ((PensionMensual) b).getFechaVencimiento();
            if (fechaHora.substring(0, 10).compareTo(venc) > 0) {
                return "La pension " + b.getFolio() + " vencio el " + venc + ".";
            }
        }
        return null;
    }

    private void revertirMovimiento(MovimientoEstacionamiento m) {
        BoletoEstacionamiento origen = buscarBoleto(m.getFolioBoletoOrigen());
        if (origen == null) return;
        if (m instanceof RegistroEntradaAbono) {
            origen.setSaldoAbonado(redondear(origen.getSaldoAbonado() - m.getMonto()));
        } else if (m instanceof CobroSalida) {
            origen.setSaldoAbonado(redondear(origen.getSaldoAbonado() + m.getMonto()));
            if ("Pagado".equals(origen.getEstado()) && origen.getSaldoAbonado() != 0) origen.setEstado("Activo");
        } else if (m instanceof TransferenciaCajonSaldo) {
            TransferenciaCajonSaldo t = (TransferenciaCajonSaldo) m;
            BoletoEstacionamiento destino = buscarBoleto(t.getFolioBoletoDestino());
            if (destino != null) destino.setSaldoAbonado(redondear(destino.getSaldoAbonado() - m.getMonto()));
            origen.setSaldoAbonado(redondear(origen.getSaldoAbonado() + m.getMonto()));
        }
    }

    private String problemaAlRevertir(MovimientoEstacionamiento m) {
        BoletoEstacionamiento origen = buscarBoleto(m.getFolioBoletoOrigen());
        if (origen == null) return null;
        if (m instanceof RegistroEntradaAbono && origen.getSaldoAbonado() < m.getMonto()) {
            return "No se puede revertir: el boleto " + origen.getFolio() + " ya no tiene saldo suficiente para quitar el abono.";
        }
        if (m instanceof TransferenciaCajonSaldo) {
            BoletoEstacionamiento destino = buscarBoleto(((TransferenciaCajonSaldo) m).getFolioBoletoDestino());
            if (destino != null && destino.getSaldoAbonado() < m.getMonto()) {
                return "No se puede revertir: el boleto destino " + destino.getFolio() + " ya no tiene saldo suficiente.";
            }
        }
        return null;
    }

    private void registrarMovimiento() {
        String tipo = texto(cmbTipoMovimiento);
        String id = txtIdMovimiento.getText().trim();
        if (vacio(id)) {
            id = siguienteIdMovimiento();
            txtIdMovimiento.setText(id);
        }
        String fechaHora = txtFechaHora.getText().trim();
        if (vacio(fechaHora)) {
            fechaHora = ahora();
            txtFechaHora.setText(fechaHora);
        }
        if (!esFechaHora(fechaHora)) {
            error("Fecha y hora: usa el formato yyyy-MM-dd HH:mm (ej. 2026-11-22 18:30).");
            return;
        }
        if (!esDecimal(txtMonto.getText())) { error("Monto: escribe un numero (ej. 0 o 150.50)."); return; }
        double monto = redondear(Double.parseDouble(txtMonto.getText().trim()));
        if (monto <= 0) { error("Monto: debe ser un numero positivo (mayor que 0)."); return; }
        String origen = txtFolioOrigen.getText().trim();
        String destino = txtFolioDestino.getText().trim();
        if (vacio(origen) || !esFolio(origen)) { error("Folio origen: escribe un folio de 10 digitos."); return; }
        if (buscarBoleto(origen) == null) { error("El folio de origen no existe en boletos."); return; }
        if ("TransferenciaCajonSaldo".equals(tipo)) {
            if (vacio(destino) || !esFolio(destino)) { error("Transferencia: escribe el folio destino (10 digitos)."); return; }
            if (destino.equals(origen)) { error("Transferencia: el folio destino debe ser distinto al origen."); return; }
            if (buscarBoleto(destino) == null) { error("El folio de destino no existe en boletos."); return; }
        }
        if (buscarMovimiento(id) != null) { error("Ya existe un movimiento con el ID " + id + "."); return; }
        MovimientoEstacionamiento m = crearMovimiento(id, fechaHora, monto, origen, destino);
        String problema = aplicarMovimiento(m);
        if (problema != null) { error(problema); return; }
        listaMovimientos.insertar(m);
        pilaDesercion.push(m);
        regenerarGrafo();
        actualizarVistas();
        txtIdMovimiento.setText("");
        ok("Movimiento registrado: " + id + " (" + tipo + "). Pila: " + pilaDesercion.tam() + " / 10");
    }

    private void revertirUltimo() {
        MovimientoEstacionamiento m = pilaDesercion.peek();
        if (m == null) { error("La pila esta vacia: no hay movimientos que revertir."); return; }
        String problema = problemaAlRevertir(m);
        if (problema != null) { error(problema); return; }
        pilaDesercion.pop();
        revertirMovimiento(m);
        listaMovimientos.eliminar(m);
        regenerarGrafo();
        actualizarVistas();
        info("Movimiento revertido:\n" + m.toString() + "\nSe quito de la lista y se regenero el grafo.");
        ok("Revertido: " + m.getIdMovimiento() + ". Pila: " + pilaDesercion.tam() + " / 10");
    }

    private void peekPila() {
        MovimientoEstacionamiento m = pilaDesercion.peek();
        if (m == null) { error("La pila esta vacia."); return; }
        info("Tope de la pila (ultimo movimiento):\n" + m.toString());
        ok("Tope: " + m.getIdMovimiento());
    }

    private void buscarMovimientoForm() {
        String id = txtIdMovimiento.getText().trim();
        String folio = txtFolioOrigen.getText().trim();
        if (!vacio(id)) {
            MovimientoEstacionamiento m = buscarMovimiento(id);
            if (m == null) { error("No hay movimiento con ID " + id + "."); return; }
            mostrarMovimiento(m);
            ok("Movimiento encontrado: " + id);
            return;
        }
        if (!vacio(folio)) {
            MovimientoEstacionamiento[] arr = listaMovimientos.toArreglo(MovimientoEstacionamiento.class);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < arr.length; i++) {
                boolean coincide = arr[i].getFolioBoletoOrigen().equals(folio);
                if (arr[i] instanceof TransferenciaCajonSaldo
                        && ((TransferenciaCajonSaldo) arr[i]).getFolioBoletoDestino().equals(folio)) coincide = true;
                if (coincide) sb.append(arr[i].toString()).append("\n");
            }
            if (sb.length() == 0) { error("No hay movimientos con el folio " + folio + "."); return; }
            mostrar(txtAreaMovimientos, sb.toString());
            ok("Movimientos del folio " + folio + " mostrados.");
            return;
        }
        error("Escribe el ID del movimiento o el folio de origen para buscar.");
    }

    private void mostrarMovimiento(MovimientoEstacionamiento m) {
        if (m == null) { error("La lista de movimientos esta vacia."); return; }
        cmbTipoMovimiento.setSelectedItem(m.getTipo());
        txtIdMovimiento.setText(m.getIdMovimiento());
        txtFechaHora.setText(m.getFechaHora());
        txtMonto.setText(String.valueOf(m.getMonto()));
        txtFolioOrigen.setText(m.getFolioBoletoOrigen());
        if (m instanceof TransferenciaCajonSaldo) {
            txtFolioDestino.setText(((TransferenciaCajonSaldo) m).getFolioBoletoDestino());
        } else {
            txtFolioDestino.setText("");
        }
    }

    private void eliminarMovimiento() {
        String id = txtIdMovimiento.getText().trim();
        MovimientoEstacionamiento m = buscarMovimiento(id);
        if (m == null) { error("Escribe el ID del movimiento a eliminar."); return; }
        String problema = problemaAlRevertir(m);
        if (problema != null) { error(problema); return; }
        revertirMovimiento(m);
        listaMovimientos.eliminar(m);
        pilaDesercion.eliminar(m);
        regenerarGrafo();
        actualizarVistas();
        ok("Movimiento eliminado y revertido: " + id);
    }

    private void mostrarRecorridoGrafo(String tipo) {
        String inicio = texto(cmbFolioInicio);
        if (inicio.startsWith("(Selecciona") || vacio(inicio)) {
            error("Elige el folio inicial para el recorrido del grafo.");
            return;
        }
        String recorrido = "BFS".equals(tipo) ? grafoTransferencias.bfs(inicio) : grafoTransferencias.dfs(inicio);
        mostrar(txtAreaRecorridoGrafo, tipo + " desde " + inicio + ":\n" + recorrido);
        ok(tipo + " desde " + inicio + " mostrado.");
    }

    private void txtCURPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCURPActionPerformed
    }//GEN-LAST:event_txtCURPActionPerformed

    private void cmbModalidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbModalidadActionPerformed
    }//GEN-LAST:event_cmbModalidadActionPerformed

    public static void main(String args[]) {
        System.out.println("=== INICIO: " + INTEGRANTES + " ===");

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            ex.printStackTrace();
        }

        java.awt.EventQueue.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> RFCoperador;
    private javax.swing.JButton btnAnteriorBoleto;
    private javax.swing.JButton btnAnteriorConductor;
    private javax.swing.JButton btnAnteriorMovimiento;
    private javax.swing.JButton btnAnteriorOperador;
    private javax.swing.JButton btnBFS;
    private javax.swing.JButton btnBuscarBoleto;
    private javax.swing.JButton btnBuscarConductor;
    private javax.swing.JButton btnBuscarMovimiento;
    private javax.swing.JButton btnBuscarOperador;
    private javax.swing.JButton btnCargarDatos;
    private javax.swing.JButton btnContar;
    private javax.swing.JButton btnDFS;
    private javax.swing.JButton btnDesencolar;
    private javax.swing.JButton btnEliminarBoleto;
    private javax.swing.JButton btnEliminarConductor;
    private javax.swing.JButton btnEliminarMovimiento;
    private javax.swing.JButton btnEliminarOperador;
    private javax.swing.JButton btnEncolar;
    private javax.swing.JButton btnGenerarFolio;
    private javax.swing.JButton btnGuardarDatos;
    private javax.swing.JButton btnInorder;
    private javax.swing.JButton btnInsertarBoleto;
    private javax.swing.JButton btnInsertarConductor;
    private javax.swing.JButton btnInsertarOperador;
    private javax.swing.JButton btnLimpiarCaseta;
    private javax.swing.JButton btnLimpiarConductor;
    private javax.swing.JButton btnLimpiarOperador;
    private javax.swing.JButton btnModificarBoleto;
    private javax.swing.JButton btnModificarConductor;
    private javax.swing.JButton btnModificarOperador;
    private javax.swing.JButton btnPeek;
    private javax.swing.JButton btnPeekPila;
    private javax.swing.JButton btnPostorden;
    private javax.swing.JButton btnPreorden;
    private javax.swing.JButton btnRecorrerBoletos;
    private javax.swing.JButton btnRecorrerConductor;
    private javax.swing.JButton btnRecorrerMovimientos;
    private javax.swing.JButton btnRecorrerOperador;
    private javax.swing.JButton btnRegistrarMovimiento;
    private javax.swing.JButton btnRevertirUltimo;
    private javax.swing.JButton btnSiguienteBoleto;
    private javax.swing.JButton btnSiguienteConductor;
    private javax.swing.JButton btnSiguienteMovimiento;
    private javax.swing.JButton btnSiguienteOperador;
    private javax.swing.JComboBox<String> cmbCURPArbol;
    private javax.swing.JComboBox<String> cmbCURPConductor;
    private javax.swing.JComboBox<String> cmbEstado;
    private javax.swing.JComboBox<String> cmbFolioInicio;
    private javax.swing.JComboBox<String> cmbModalidad;
    private javax.swing.JComboBox<String> cmbTipoCliente;
    private javax.swing.JComboBox<String> cmbTipoMovimiento;
    private javax.swing.JComboBox<String> cmbTurno;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel lblEnEspera;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblTamPila;
    private javax.swing.JPanel panelArbol;
    private javax.swing.JPanel panelBoletos;
    private javax.swing.JPanel panelCaseta;
    private javax.swing.JPanel panelConductores;
    private javax.swing.JPanel panelGrafo;
    private javax.swing.JPanel panelMovimientos;
    private javax.swing.JPanel panelOperadores;
    private javax.swing.JPanel pnlHora;
    private javax.swing.JPanel pnlPension;
    private javax.swing.JTabbedPane tabPrincipal;
    private javax.swing.JTextField txtApellidos;
    private javax.swing.JTextField txtApellidosConductor;
    private javax.swing.JTextArea txtAreaBoletos;
    private javax.swing.JTextArea txtAreaCola;
    private javax.swing.JTextArea txtAreaConductores;
    private javax.swing.JTextArea txtAreaMovimientos;
    private javax.swing.JTextArea txtAreaOperadores;
    private javax.swing.JTextArea txtAreaPila;
    private javax.swing.JTextArea txtAreaRecorridoGrafo;
    private javax.swing.JTextArea txtAreaRecorridos;
    private javax.swing.JTextField txtCURP;
    private javax.swing.JTextField txtCasetaAsignada;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtCorreoConductor;
    private javax.swing.JTextField txtCuotaMensual;
    private javax.swing.JTextField txtFechaHora;
    private javax.swing.JTextField txtFechaRegistro;
    private javax.swing.JTextField txtFechaVencimiento;
    private javax.swing.JTextField txtFolio;
    private javax.swing.JTextField txtFolioDestino;
    private javax.swing.JTextField txtFolioOrigen;
    private javax.swing.JTextField txtHoraEntrada;
    private javax.swing.JTextField txtIdMovimiento;
    private javax.swing.JTextField txtLicencia;
    private javax.swing.JTextField txtMarcaModelo;
    private javax.swing.JTextField txtMonto;
    private javax.swing.JTextField txtNivelCajon;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtNombreConductor;
    private javax.swing.JTextField txtPlacas;
    private javax.swing.JTextField txtRFC;
    private javax.swing.JTextField txtSalario;
    private javax.swing.JTextField txtSaldoAbonado;
    private javax.swing.JTextField txtTarifaHora;
    private javax.swing.JTextField txtTelefono;
    private javax.swing.JTextField txtTelefonoConductor;
    // End of variables declaration//GEN-END:variables
}
