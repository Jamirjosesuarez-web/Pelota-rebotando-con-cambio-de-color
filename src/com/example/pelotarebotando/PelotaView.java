package com.example.pelotarebotando;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.view.View;
import java.util.Random;

/**
 * PelotaView es una vista personalizada que implementa una animación procedural
 * de una pelota rebotando contra los bordes de la pantalla.
 */
public class PelotaView extends View {

    // 2. Variables de Estado y Movimiento
    private float x; // Posición actual en el eje X
    private float y; // Posición actual en el eje Y
    private float radio = 50; // Radio de la pelota
    private float velocidadX = 15; // Velocidad horizontal
    private float velocidadY = 15; // Velocidad vertical

    private Paint paint; // Objeto Paint para manejar el estilo y color
    private Random random; // Generador de números aleatorios para el color
    private SoundPool soundPool; // Objeto para reproducir sonidos de forma eficiente
    private int soundId; // Identificador del sonido de rebote
    private boolean soundLoaded = false;

    private boolean initialized = false; // Flag para inicializar la posición una sola vez

    public PelotaView(Context context) {
        super(context);

        // 1. Preparación del Lienzo
        // Inicializamos el objeto Paint
        paint = new Paint();
        paint.setAntiAlias(true); // Suaviza los bordes de la pelota

        random = new Random();
        // Color inicial aleatorio
        cambiarColorAleatorio();

        // 5. Emisión de Sonido (SoundPool)
        // Configuramos los atributos de audio para el SoundPool
        AudioAttributes audioAttributes = new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build();

        // Inicializamos el SoundPool utilizando el Builder (para versiones recientes)
        soundPool = new SoundPool.Builder()
                .setMaxStreams(1)
                .setAudioAttributes(audioAttributes)
                .build();

        // Cargamos el archivo de audio desde res/raw/bounce.xml (asumido)
        soundId = soundPool.load(context, R.raw.bounce, 1);

        soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() {
            @Override
            public void onLoadComplete(SoundPool soundPool, int sampleId, int status) {
                soundLoaded = true;
            }
        });

        // Establecemos un fondo plano como se solicita en las restricciones
        setBackgroundColor(Color.parseColor("#0b0f19")); // Azul marino oscuro
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // 3. Obtención de dimensiones dinámicas
        int ancho = getWidth();
        int alto = getHeight();

        // Inicializamos la posición en el centro en la primera ejecución
        if (!initialized) {
            x = ancho / 2f;
            y = alto / 2f;
            initialized = true;
        }

        // 2. Actualización de la posición (Movimiento Continuo)
        x += velocidadX;
        y += velocidadY;

        // 3. Detección de Límites y Rebote
        // Rebote en los bordes horizontales (Izquierda y Derecha)
        if (x + radio > ancho || x - radio < 0) {
            velocidadX *= -1; // Invertimos la dirección
            reaccionarColision();
            // Ajuste para evitar que se quede pegada al borde
            if (x + radio > ancho) x = ancho - radio;
            if (x - radio < 0) x = radio;
        }

        // Rebote en los bordes verticales (Arriba y Abajo)
        if (y + radio > alto || y - radio < 0) {
            velocidadY *= -1; // Invertimos la dirección
            reaccionarColision();
            // Ajuste para evitar que se quede pegada al borde
            if (y + radio > alto) y = alto - radio;
            if (y - radio < 0) y = radio;
        }

        // 1. Dibujar la pelota
        canvas.drawCircle(x, y, radio, paint);

        // 6. Bucle Infinito de Animación
        // invalidate() solicita al sistema redibujar la vista, logrando ~60 FPS
        invalidate();
    }

    /**
     * Método que agrupa las acciones al ocurrir una colisión: cambio de color y sonido.
     */
    private void reaccionarColision() {
        // 4. Cambio de Color Dinámico
        cambiarColorAleatorio();

        // 5. Reproducción de Sonido
        if (soundLoaded) {
            // Reproducimos el sonido sin congelar la interfaz
            soundPool.play(soundId, 1, 1, 0, 0, 1);
        }
    }

    /**
     * Genera un color aleatorio y lo asigna al objeto Paint.
     */
    private void cambiarColorAleatorio() {
        int r = random.nextInt(256);
        int g = random.nextInt(256);
        int b = random.nextInt(256);
        paint.setColor(Color.rgb(r, g, b));
    }
}
