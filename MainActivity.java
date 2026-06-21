package com.example.pelotarebotando;

import android.app.Activity;
import android.os.Bundle;

// Paso 7: MainActivity
// Clase breve donde se instancia la Vista Personalizada y se establece como el contenido principal
public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Instanciamos la vista personalizada
        BounceView bounceView = new BounceView(this);

        // La establecemos como el contenido principal de la actividad
        setContentView(bounceView);
    }
}
