package com.example.pelotarebotando;

import android.app.Activity;
import android.os.Bundle;

/**
 * 7. MainActivity
 * Esta es la actividad principal que sirve como punto de entrada de la aplicación.
 */
public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Instanciamos la vista personalizada PelotaView
        PelotaView pelotaView = new PelotaView(this);

        // Establecemos PelotaView como el contenido principal de la actividad
        // Esto hará que la animación ocupe toda la pantalla.
        setContentView(pelotaView);
    }
}
