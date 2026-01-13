
import jaco.mp3.player.MP3Player;
import java.awt.Image;
import java.awt.Toolkit;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import vo.Artista;
import vo.Cancion;
import vo.Estilo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
/**
 * @author fjavier
 */
public class Ventana extends javax.swing.JFrame {

    String rutaPlay = "file:/D:/Workspace/Netbeans/NetBeansProjects/SpotifyProject/build/classes/images/play.png";
    String rutaStop = "file:/D:/Workspace/Netbeans/NetBeansProjects/SpotifyProject/build/classes/images/pausa.png";
    private Conexion con = new Conexion();
    private MP3Player _player;
    private boolean _isPlaying = false;

    private Cancion cancionReproducida = new Cancion();

    private Conexion conexion;

    /**
     * Esta clase la usamos para mostrar los diferentes elementos de nuestra aplicación
     */
    public Ventana() {

        initComponents();
        // Evitamos que se pueda cambiar el tamaño de la aplicación
        this.setResizable(false);
        // Cambiamos el fondo de los botones que no cambian
        cambiarFondoBoton(bPlay_Stop);
        cambiarFondoBoton(bShuffle);
        cambiarFondoBoton(bRepeat);
        cambiarFondoBoton(bNext);
        cambiarFondoBoton(bBefore);
        cambiarFondoBoton(bVolver);

        // Ponemos un icono para la aplicación
        Image icono = Toolkit.getDefaultToolkit().getImage(getClass().getResource("images/spotify.png"));
        setIconImage(icono);

        // Establecemos conexión con la BBDD
        conexionConBBDD();
        
        // Ponemos una imagen de fondo para el panel de fondoApp
        escalarImagenLabel("javify.png",lFondoApp);

    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        pReproductor = new javax.swing.JPanel();
        bShuffle = new javax.swing.JButton();
        bBefore = new javax.swing.JButton();
        bPlay_Stop = new javax.swing.JButton();
        bNext = new javax.swing.JButton();
        bRepeat = new javax.swing.JButton();
        pEstilos = new javax.swing.JPanel();
        bRockEstilo = new javax.swing.JButton();
        bHeavyEstilo = new javax.swing.JButton();
        bPopEstilo = new javax.swing.JButton();
        bReggaetonEstilo = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        pFondoApp = new javax.swing.JPanel();
        lFondoApp = new javax.swing.JLabel();
        pEstiloHeavy = new javax.swing.JPanel();
        bMetallica = new javax.swing.JButton();
        bIronMaiden = new javax.swing.JButton();
        lDescripcionHeavy = new javax.swing.JLabel();
        lFondoHeavy = new javax.swing.JLabel();
        pEstiloRock = new javax.swing.JPanel();
        bACDC = new javax.swing.JButton();
        bGuns = new javax.swing.JButton();
        lDescripcionRock = new javax.swing.JLabel();
        lFondoRock = new javax.swing.JLabel();
        pEstiloPop = new javax.swing.JPanel();
        bAlejandroSanz = new javax.swing.JButton();
        bJarabeDePalo = new javax.swing.JButton();
        lDescripcionPop = new javax.swing.JLabel();
        lFondoPop = new javax.swing.JLabel();
        pEstiloReggaeton = new javax.swing.JPanel();
        bFonsi = new javax.swing.JButton();
        bDonOmar = new javax.swing.JButton();
        lDescripcionReggaeton = new javax.swing.JLabel();
        lFondoReggaeton = new javax.swing.JLabel();
        pCancion = new javax.swing.JPanel();
        lTituloGrupo = new javax.swing.JLabel();
        lDescripcionCancion = new javax.swing.JLabel();
        lTituloCancion = new javax.swing.JLabel();
        bVolver = new javax.swing.JButton();
        lFondoCancion = new javax.swing.JLabel();

        jLabel1.setText("jLabel1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Javify");
        setIconImages(null);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pReproductor.setBackground(new java.awt.Color(0, 0, 0));
        pReproductor.setLayout(new java.awt.GridLayout(1, 0));

        bShuffle.setBackground(new java.awt.Color(0, 0, 0));
        bShuffle.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/barajar.png"))); // NOI18N
        bShuffle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bShuffleActionPerformed(evt);
            }
        });
        pReproductor.add(bShuffle);

        bBefore.setBackground(new java.awt.Color(0, 0, 0));
        bBefore.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/atras.png"))); // NOI18N
        pReproductor.add(bBefore);

        bPlay_Stop.setBackground(new java.awt.Color(0, 0, 0));
        bPlay_Stop.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/play.png"))); // NOI18N
        bPlay_Stop.setBorder(null);
        bPlay_Stop.setBorderPainted(false);
        bPlay_Stop.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bPlay_StopActionPerformed(evt);
            }
        });
        pReproductor.add(bPlay_Stop);

        bNext.setBackground(new java.awt.Color(0, 0, 0));
        bNext.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/siguiente.png"))); // NOI18N
        bNext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bNextActionPerformed(evt);
            }
        });
        pReproductor.add(bNext);

        bRepeat.setBackground(new java.awt.Color(0, 0, 0));
        bRepeat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/repetir.png"))); // NOI18N
        bRepeat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bRepeatActionPerformed(evt);
            }
        });
        pReproductor.add(bRepeat);

        jPanel1.add(pReproductor, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 566, 770, 50));

        pEstilos.setBackground(new java.awt.Color(26, 26, 26));
        pEstilos.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        bRockEstilo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bRockEstiloActionPerformed(evt);
            }
        });
        pEstilos.add(bRockEstilo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 300, 150, 100));

        bHeavyEstilo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bHeavyEstiloActionPerformed(evt);
            }
        });
        pEstilos.add(bHeavyEstilo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, 150, 100));

        bPopEstilo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bPopEstiloActionPerformed(evt);
            }
        });
        pEstilos.add(bPopEstilo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 420, 150, 100));

        bReggaetonEstilo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bReggaetonEstiloActionPerformed(evt);
            }
        });
        pEstilos.add(bReggaetonEstilo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, 150, 100));

        jLabel2.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("ESTILOS");
        jLabel2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        pEstilos.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, 120, 30));

        jPanel1.add(pEstilos, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 210, 560));

        pFondoApp.setBackground(new java.awt.Color(51, 51, 51));
        pFondoApp.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lFondoApp.setToolTipText("");
        pFondoApp.add(lFondoApp, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 770, 560));

        jPanel1.add(pFondoApp, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 0, 770, 560));

        pEstiloHeavy.setBackground(new java.awt.Color(51, 51, 51));
        pEstiloHeavy.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        bMetallica.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bMetallicaActionPerformed(evt);
            }
        });
        pEstiloHeavy.add(bMetallica, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 310, 340, 210));

        bIronMaiden.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bIronMaidenActionPerformed(evt);
            }
        });
        pEstiloHeavy.add(bIronMaiden, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, 340, 210));

        lDescripcionHeavy.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        lDescripcionHeavy.setForeground(new java.awt.Color(255, 255, 255));
        pEstiloHeavy.add(lDescripcionHeavy, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, 700, 100));

        lFondoHeavy.setToolTipText("");
        pEstiloHeavy.add(lFondoHeavy, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 770, 560));

        jPanel1.add(pEstiloHeavy, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 0, 770, 560));

        pEstiloRock.setBackground(new java.awt.Color(51, 51, 51));
        pEstiloRock.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        bACDC.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bACDCActionPerformed(evt);
            }
        });
        pEstiloRock.add(bACDC, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 310, 340, 210));

        bGuns.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bGunsActionPerformed(evt);
            }
        });
        pEstiloRock.add(bGuns, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, 340, 210));

        lDescripcionRock.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        lDescripcionRock.setForeground(new java.awt.Color(255, 255, 255));
        pEstiloRock.add(lDescripcionRock, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, 700, 100));

        lFondoRock.setToolTipText("");
        pEstiloRock.add(lFondoRock, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 770, 560));

        jPanel1.add(pEstiloRock, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 0, 770, 560));

        pEstiloPop.setBackground(new java.awt.Color(51, 51, 51));
        pEstiloPop.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        bAlejandroSanz.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bAlejandroSanzActionPerformed(evt);
            }
        });
        pEstiloPop.add(bAlejandroSanz, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 310, 340, 210));

        bJarabeDePalo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bJarabeDePaloActionPerformed(evt);
            }
        });
        pEstiloPop.add(bJarabeDePalo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, 340, 210));

        lDescripcionPop.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        lDescripcionPop.setForeground(new java.awt.Color(255, 255, 255));
        pEstiloPop.add(lDescripcionPop, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, 700, 100));

        lFondoPop.setToolTipText("");
        pEstiloPop.add(lFondoPop, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 770, 560));

        jPanel1.add(pEstiloPop, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 0, 770, 560));

        pEstiloReggaeton.setBackground(new java.awt.Color(51, 51, 51));
        pEstiloReggaeton.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        bFonsi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bFonsiActionPerformed(evt);
            }
        });
        pEstiloReggaeton.add(bFonsi, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 310, 340, 210));

        bDonOmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bDonOmarActionPerformed(evt);
            }
        });
        pEstiloReggaeton.add(bDonOmar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, 340, 210));

        lDescripcionReggaeton.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        lDescripcionReggaeton.setForeground(new java.awt.Color(255, 255, 255));
        pEstiloReggaeton.add(lDescripcionReggaeton, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, 700, 100));

        lFondoReggaeton.setToolTipText("");
        pEstiloReggaeton.add(lFondoReggaeton, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 770, 560));

        jPanel1.add(pEstiloReggaeton, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 0, 770, 560));

        pCancion.setBackground(new java.awt.Color(51, 51, 51));
        pCancion.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lTituloGrupo.setFont(new java.awt.Font("Arial", 1, 36)); // NOI18N
        lTituloGrupo.setForeground(new java.awt.Color(255, 255, 255));
        lTituloGrupo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pCancion.add(lTituloGrupo, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, 690, 100));

        lDescripcionCancion.setFont(new java.awt.Font("Caladea", 1, 24)); // NOI18N
        lDescripcionCancion.setForeground(new java.awt.Color(255, 255, 255));
        pCancion.add(lDescripcionCancion, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 190, 680, 180));

        lTituloCancion.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lTituloCancion.setForeground(new java.awt.Color(255, 255, 255));
        pCancion.add(lTituloCancion, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 380, 680, 80));

        bVolver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/volver.png"))); // NOI18N
        bVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bVolverActionPerformed(evt);
            }
        });
        pCancion.add(bVolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 110, 50));

        lFondoCancion.setToolTipText("");
        pCancion.add(lFondoCancion, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 770, 560));

        jPanel1.add(pCancion, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 0, 770, 560));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 619, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * Este método lo uso para cuando la canción se esté reproduciendo que se ponga
     * el icono de pausa y si no se ponga el de play
     * @param evt 
     */
    private void bPlay_StopActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bPlay_StopActionPerformed
        if (_isPlaying == false) {
            _player.play();
            _isPlaying = true;
        } else {
            _player.pause();
            _isPlaying = false;
        }
        if (bPlay_Stop.getIcon().toString().equals(rutaPlay)) {
            bPlay_Stop.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/pausa.png")));
        } else if (bPlay_Stop.getIcon().toString().equals(rutaStop)) {
            bPlay_Stop.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/play.png")));
        }
    }//GEN-LAST:event_bPlay_StopActionPerformed

    /**
     * Esté método se usa para que se pueda repetir en bucle
     * @param evt 
     */
    private void bRepeatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bRepeatActionPerformed
        _player.setRepeat(true);
    }//GEN-LAST:event_bRepeatActionPerformed

    /**
     * Este método se usa para que reproduzca la música de forma aleatoria
     * @param evt 
     */
    private void bShuffleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bShuffleActionPerformed
        _player.setShuffle(true);
    }//GEN-LAST:event_bShuffleActionPerformed

    private void bNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bNextActionPerformed

    }//GEN-LAST:event_bNextActionPerformed

    /**
     * En este método lo que hacemos es devolver los artistas por nombre para 
     * mostrarlos en sus correspondientes botones de forma escalada al tamañó 
     * del botón
     * @param evt 
     */
    private void bPopEstiloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bPopEstiloActionPerformed
        Artista sanz = con.devolverArtistaPorNombre("Alejandro Sanz");
        Artista jarabe = con.devolverArtistaPorNombre("Jarabe de Palo");
        escalarImagenLabelUrl(sanz.getImagenFondo(), lFondoPop);
        lDescripcionPop.setText("<html>" + sanz.getEstilo().getDescripcion() + "</html>");
        pEstiloRock.setVisible(false);
        pFondoApp.setVisible(false);
        pEstiloHeavy.setVisible(false);
        pEstiloPop.setVisible(true);
        pEstiloReggaeton.setVisible(false);
        escalarImagenBotonUrl(sanz.getImagen(), bAlejandroSanz);
        escalarImagenBotonUrl(jarabe.getImagen(), bJarabeDePalo);
    }//GEN-LAST:event_bPopEstiloActionPerformed

    /**
     * En este método lo que hacemos es devolver los artistas por nombre para 
     * mostrarlos en sus correspondientes botones de forma escalada al tamañó 
     * del botón
     * @param evt 
     */
    private void bRockEstiloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bRockEstiloActionPerformed
        Artista acdc = con.devolverArtistaPorNombre("AC/DC");
        Artista guns = con.devolverArtistaPorNombre("Guns N Roses");

        escalarImagenLabelUrl(acdc.getImagenFondo(), lFondoRock);
        lDescripcionRock.setText("<html>" + acdc.getEstilo().getDescripcion() + "</html>");
        pEstiloRock.setVisible(true);
        pFondoApp.setVisible(false);
        pEstiloHeavy.setVisible(false);
        pEstiloPop.setVisible(false);
        pEstiloReggaeton.setVisible(false);
        escalarImagenBotonUrl(acdc.getImagen(), bACDC);
        escalarImagenBotonUrl(guns.getImagen(), bGuns);
    }//GEN-LAST:event_bRockEstiloActionPerformed

    /**
     * En este método lo que hacemos es devolver los artistas por nombre para 
     * mostrarlos en sus correspondientes botones de forma escalada al tamañó 
     * del botón
     * @param evt 
     */
    private void bReggaetonEstiloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bReggaetonEstiloActionPerformed
        Artista fonsi = con.devolverArtistaPorNombre("Luis Fonsi");
        Artista donOmar = con.devolverArtistaPorNombre("Don Omar");
        escalarImagenLabelUrl(fonsi.getImagenFondo(), lFondoReggaeton);
        lDescripcionReggaeton.setText("<html>" + fonsi.getEstilo().getDescripcion() + "</html>");
        pEstiloHeavy.setVisible(false);
        pFondoApp.setVisible(false);
        pEstiloRock.setVisible(false);
        pEstiloPop.setVisible(false);
        pEstiloReggaeton.setVisible(true);
        escalarImagenBotonUrl(fonsi.getImagen(), bFonsi);
        escalarImagenBotonUrl(donOmar.getImagen(), bDonOmar);
    }//GEN-LAST:event_bReggaetonEstiloActionPerformed

    /**
     * En este método lo que hacemos es devolver los artistas por nombre para 
     * mostrarlos en sus correspondientes botones de forma escalada al tamañó 
     * del botón
     * @param evt 
     */
    private void bHeavyEstiloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bHeavyEstiloActionPerformed
        Artista metallica = con.devolverArtistaPorNombre("Metallica");
        Artista ironMaiden = con.devolverArtistaPorNombre("Iron Maiden");

        escalarImagenLabelUrl(metallica.getImagenFondo(), lFondoHeavy);
        lDescripcionHeavy.setText("<html>" + metallica.getEstilo().getDescripcion() + "</html>");
        pEstiloHeavy.setVisible(true);
        pEstiloRock.setVisible(false);
        pFondoApp.setVisible(false);
        pEstiloPop.setVisible(false);
        pEstiloReggaeton.setVisible(false);
        escalarImagenBotonUrl(metallica.getImagen(), bMetallica);
        escalarImagenBotonUrl(ironMaiden.getImagen(), bIronMaiden);
    }//GEN-LAST:event_bHeavyEstiloActionPerformed

    /**
     * En este boton obtenemos la canción del cantante específico y mostramos el panel cancion
     * @param evt 
     */
    private void bMetallicaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bMetallicaActionPerformed
        Cancion cancion = con.obtenerCancion("Metallica");
        pCancion.setVisible(true);
        pEstiloHeavy.setVisible(false);
        personalizarPanelCancion(cancion);
    }//GEN-LAST:event_bMetallicaActionPerformed

    /**
     * En este boton obtenemos la canción del cantante específico y mostramos el panel cancion
     * @param evt 
     */
    private void bIronMaidenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bIronMaidenActionPerformed
        Cancion cancion = con.obtenerCancion("Iron Maiden");
        pCancion.setVisible(true);
        pEstiloHeavy.setVisible(false);
        personalizarPanelCancion(cancion);
    }//GEN-LAST:event_bIronMaidenActionPerformed

    /**
     * En este boton obtenemos la canción del cantante específico y mostramos el panel cancion
     * @param evt 
     */
    private void bACDCActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bACDCActionPerformed
        Cancion cancion = con.obtenerCancion("AC/DC");
        pCancion.setVisible(true);
        pEstiloRock.setVisible(false);
        personalizarPanelCancion(cancion);
    }//GEN-LAST:event_bACDCActionPerformed

    /**
     * En este boton obtenemos la canción del cantante específico y mostramos el panel cancion
     * @param evt 
     */
    private void bGunsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bGunsActionPerformed
        Cancion cancion = con.obtenerCancion("Guns N Roses");
        pCancion.setVisible(true);
        pEstiloRock.setVisible(false);
        personalizarPanelCancion(cancion);
    }//GEN-LAST:event_bGunsActionPerformed

    /**
     * En este boton obtenemos la canción del cantante específico y mostramos el panel cancion
     * @param evt 
     */
    private void bAlejandroSanzActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bAlejandroSanzActionPerformed
        Cancion cancion = con.obtenerCancion("Alejandro Sanz");
        pCancion.setVisible(true);
        pEstiloPop.setVisible(false);
        personalizarPanelCancion(cancion);
    }//GEN-LAST:event_bAlejandroSanzActionPerformed

    /**
     * En este boton obtenemos la canción del cantante específico y mostramos el panel cancion
     * @param evt 
     */
    private void bJarabeDePaloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bJarabeDePaloActionPerformed
        Cancion cancion = con.obtenerCancion("Jarabe de Palo");
        pCancion.setVisible(true);
        pEstiloPop.setVisible(false);
        personalizarPanelCancion(cancion);
    }//GEN-LAST:event_bJarabeDePaloActionPerformed

    /**
     * En este boton obtenemos la canción del cantante específico y mostramos el panel cancion
     * @param evt 
     */
    private void bFonsiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bFonsiActionPerformed
        Cancion cancion = con.obtenerCancion("Luis Fonsi");
        pCancion.setVisible(true);
        pEstiloReggaeton.setVisible(false);
        personalizarPanelCancion(cancion);
    }//GEN-LAST:event_bFonsiActionPerformed

    /**
     * En este boton obtenemos la canción del cantante específico y mostramos el panel cancion
     * @param evt 
     */
    private void bDonOmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bDonOmarActionPerformed
        Cancion cancion = con.obtenerCancion("Don Omar");
        pCancion.setVisible(true);
        pEstiloReggaeton.setVisible(false);
        personalizarPanelCancion(cancion);
    }//GEN-LAST:event_bDonOmarActionPerformed

    /**
     * Dependiendo de la canción que se esté reproduciendo iremos a un panel u otro
     * @param evt 
     */
    private void bVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bVolverActionPerformed
        
        switch (cancionReproducida.getArtista().getEstilo().getIdentificador()) {
            case 1 -> {
                pCancion.setVisible(false);
                pEstiloHeavy.setVisible(true);
            }
            case 2 -> {
                pCancion.setVisible(false);
                pEstiloRock.setVisible(true);
            }
            case 3 -> {
                pCancion.setVisible(false);
                pEstiloReggaeton.setVisible(true);
            }
            case 4 -> {
                pCancion.setVisible(false);
                pEstiloPop.setVisible(true);
            }
        }
    }//GEN-LAST:event_bVolverActionPerformed

    
    /**
     * Le cambiamos diferentes parámetros al botón para que no tenga fondo
     * @param boton 
     */
    private void cambiarFondoBoton(JButton boton) {
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setContentAreaFilled(false);
        boton.setOpaque(false);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Ventana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Ventana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Ventana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Ventana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Ventana().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bACDC;
    private javax.swing.JButton bAlejandroSanz;
    private javax.swing.JButton bBefore;
    private javax.swing.JButton bDonOmar;
    private javax.swing.JButton bFonsi;
    private javax.swing.JButton bGuns;
    private javax.swing.JButton bHeavyEstilo;
    private javax.swing.JButton bIronMaiden;
    private javax.swing.JButton bJarabeDePalo;
    private javax.swing.JButton bMetallica;
    private javax.swing.JButton bNext;
    private javax.swing.JButton bPlay_Stop;
    private javax.swing.JButton bPopEstilo;
    private javax.swing.JButton bReggaetonEstilo;
    private javax.swing.JButton bRepeat;
    private javax.swing.JButton bRockEstilo;
    private javax.swing.JButton bShuffle;
    private javax.swing.JButton bVolver;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lDescripcionCancion;
    private javax.swing.JLabel lDescripcionHeavy;
    private javax.swing.JLabel lDescripcionPop;
    private javax.swing.JLabel lDescripcionReggaeton;
    private javax.swing.JLabel lDescripcionRock;
    private javax.swing.JLabel lFondoApp;
    private javax.swing.JLabel lFondoCancion;
    private javax.swing.JLabel lFondoHeavy;
    private javax.swing.JLabel lFondoPop;
    private javax.swing.JLabel lFondoReggaeton;
    private javax.swing.JLabel lFondoRock;
    private javax.swing.JLabel lTituloCancion;
    private javax.swing.JLabel lTituloGrupo;
    private javax.swing.JPanel pCancion;
    private javax.swing.JPanel pEstiloHeavy;
    private javax.swing.JPanel pEstiloPop;
    private javax.swing.JPanel pEstiloReggaeton;
    private javax.swing.JPanel pEstiloRock;
    private javax.swing.JPanel pEstilos;
    private javax.swing.JPanel pFondoApp;
    private javax.swing.JPanel pReproductor;
    // End of variables declaration//GEN-END:variables

    /**
     * Este método lo utilizo para escalar una imagen al tamaño del botón
     * @param imagenText
     * @param elemento 
     */
    private void escalarImagenBoton(String imagenText, JButton elemento) {
        try {
            InputStream imgStream = getClass().getResourceAsStream(imagenText);

            Image image = ImageIO.read(imgStream);

            if (image != null) {
                // Redimensionar (igual que antes)
                int anchoLabel = elemento.getWidth();
                int altoLabel = elemento.getHeight();
                if (anchoLabel == 0) {
                    anchoLabel = 200;
                }
                if (altoLabel == 0) {
                    altoLabel = 200;
                }

                Image imagenEscalada = image.getScaledInstance(anchoLabel, altoLabel, Image.SCALE_SMOOTH);
                elemento.setIcon(new ImageIcon(imagenEscalada));
            } else {
                System.out.println("La imagen no se pudo leer (formato no soportado o null).");
            }
        } catch (IOException ex) {
            Logger.getLogger(Ventana.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Este método lo utilizo para escalar una imagen al tamaño del botón, además 
     * de descargar la imágen, cambiamos la extensión
     * @param imagenText
     * @param elemento 
     */
    private void escalarImagenBotonUrl(String imagenUrl, JButton elemento) {
        try {
            // Si es de Google Drive, convertirla
            if (imagenUrl.contains("drive.google.com")) {
                // Extraer el ID del archivo
                String[] partes = imagenUrl.split("/d/");
                if (partes.length > 1) {
                    String fileId = partes[1].split("/")[0];
                    // Convertir a URL de descarga directa
                    imagenUrl = "https://drive.google.com/uc?export=download&id=" + fileId;
                }
            }

            // Descargar la imagen
            URL url = new URL(imagenUrl);
            Image image = ImageIO.read(url);

            if (image != null) {
                // Tamaño del botón o por defecto
                int ancho = elemento.getWidth();
                int alto = elemento.getHeight();
                if (ancho == 0) {
                    ancho = 200;
                }
                if (alto == 0) {
                    alto = 200;
                }

                // Escalar
                Image escalada = image.getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
                elemento.setIcon(new ImageIcon(escalada));
            }

        } catch (IOException e) {
            System.err.println("Error con imagen: " + e.getMessage());
            // Poner texto si falla
            elemento.setText("Imagen");
        }
    }

    /**
     * En este método escalamos la imagen a un label teniendo en cuenta el tamaño 
     * de dicho label
     * @param imagenText
     * @param lFondo 
     */
    private void escalarImagenLabel(String imagenText, JLabel lFondo) {
        try {
            String rutaImagen = "images/" + imagenText;
            InputStream imgStream = getClass().getResourceAsStream(rutaImagen);

            Image image = ImageIO.read(imgStream);

            if (image != null) {
                // Redimensionar (igual que antes)
                int anchoLabel = lFondo.getWidth();
                int altoLabel = lFondo.getHeight();
                if (anchoLabel == 0) {
                    anchoLabel = 200;
                }
                if (altoLabel == 0) {
                    altoLabel = 200;
                }

                Image imagenEscalada = image.getScaledInstance(anchoLabel, altoLabel, Image.SCALE_SMOOTH);
                lFondo.setIcon(new ImageIcon(imagenEscalada));
                // botonDestino.setText("");
            } else {
                System.out.println("La imagen no se pudo leer (formato no soportado o null).");
            }
        } catch (IOException ex) {
            Logger.getLogger(Ventana.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * En este método escalamos la imagen a un label teniendo en cuenta el tamaño 
     * de dicho label, además de descargar la imágen, cambiamos la extensión
     * @param imagenText
     * @param lFondo 
     */
    private void escalarImagenLabelUrl(String imagenUrl, JLabel lFondo) {
        try {
            // Si es de Google Drive, convertirla
            if (imagenUrl.contains("drive.google.com")) {
                // Extraer el ID del archivo
                String[] partes = imagenUrl.split("/d/");
                if (partes.length > 1) {
                    String fileId = partes[1].split("/")[0];
                    // Convertir a URL de descarga directa
                    imagenUrl = "https://drive.google.com/uc?export=download&id=" + fileId;
                }
            }

            // Descargar la imagen
            URL url = new URL(imagenUrl);
            Image image = ImageIO.read(url);

            if (image != null) {
                // Tamaño del botón o por defecto
                int ancho = lFondo.getWidth();
                int alto = lFondo.getHeight();
                if (ancho == 0) {
                    ancho = 200;
                }
                if (alto == 0) {
                    alto = 200;
                }

                // Escalar
                Image escalada = image.getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
                lFondo.setIcon(new ImageIcon(escalada));
            }

        } catch (IOException e) {
            System.err.println("Error con imagen: " + e.getMessage());
            // Poner texto si falla
            lFondo.setText("Imagen");
        }
    }

    /**
     * En esté método lo que hacemos es crear la conexión y poner los objetos de
     * cada uno de los estilos en los que se los pasaremos a otro método para
     * que ponga las imágenes de manera escalada
     */
    private void conexionConBBDD() {
        this.conexion = new Conexion();
        Estilo estiloHeavy = conexion.devolverEstilo("Heavy Metal");
        Estilo estiloRock = conexion.devolverEstilo("Rock");
        Estilo estiloReggaeton = conexion.devolverEstilo("Reggaeton");
        Estilo estiloPop = conexion.devolverEstilo("Pop");

        escalarImagenBotonUrl(estiloHeavy.getImagen(), bHeavyEstilo);
        escalarImagenBotonUrl(estiloRock.getImagen(), bRockEstilo);
        escalarImagenBotonUrl(estiloReggaeton.getImagen(), bReggaetonEstilo);
        escalarImagenBotonUrl(estiloPop.getImagen(), bPopEstilo);
    }

    /**
     * Este método lo utilizamos para ir cambiando la reproducción de las canciones
     * @param linkCancion 
     */
    private void cambiarCancion(String linkCancion) {

        try {
            // Creamos un objeto MP3Player
            _player = new MP3Player(new URL(linkCancion));
        } catch (MalformedURLException ex) {
            Logger.getLogger(Ventana.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    /**
     * En esté método lo que hacemos es modificar el panel de canción adaptandolo
     * para cada artista y su canción
     * @param cancion 
     */
    private void personalizarPanelCancion(Cancion cancion) {
        cambiarCancion(cancion.getLinkCancion());
        escalarImagenLabelUrl(cancion.getImagen(), lFondoCancion);
        System.out.println(cancion.getArtista().getNombre());
        System.out.println(cancion.getNombre());
        lDescripcionCancion.setText("<html>" + cancion.getArtista().getDescripcion() + "</html>");
        lTituloGrupo.setText(cancion.getArtista().getNombre());
        lTituloCancion.setText("Canción: " + cancion.getNombre());

        cancionReproducida = cancion;
    }

}
