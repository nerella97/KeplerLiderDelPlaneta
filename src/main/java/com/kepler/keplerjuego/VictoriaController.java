package com.kepler.keplerjuego;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class VictoriaController {

    @FXML private Button btnVolver;
    @FXML private Label lblResumen;

    /** Resultado final: dinero, salud, defensa y errores con los que se terminó el juego. */
    @FXML
    private void initialize() {
        lblResumen.setText("Dinero " + PrincipalController.planeta.getDinero()
                + "   ·   Salud " + PrincipalController.planeta.getSalud()
                + "   ·   Defensa " + PrincipalController.planeta.getDefensa()
                + "   ·   Errores " + PrincipalController.erroresTotales);
    }

    @FXML
    private void volverAJugar() {
        PrincipalController.irA(btnVolver, "pantalla_bienvenida.fxml");
    }
}
