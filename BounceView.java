package com.example.pelotarebotando;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.view.View;
import java.util.Random;

// Paso 1: Preparación del Lienzo (Custom View)
// Creamos una clase personalizada que hereda de View
public class BounceView extends View {

    // Paso 2: Variables de Estado y Movimiento Continuo
    private float x = 100;
    private float y = 100;
    private float radio = 50;
    private float velocidadX = 15;
    private float velocidadY = 15;

    private Paint paint;
    private SoundPool soundPool;
    private int bounceSoundId;
    private Random random = new Random();

    public BounceView(Context context) {
        super(context);

        // Paso 1 (Continuación): Inicializamos el objeto Paint
        paint = new Paint();
        paint.setColor(Color.BLUE);
        paint.setAntiAlias(true);

        // Paso 5: Emisión de Sonido (SoundPool)
        // Inicializamos SoundPool utilizando SoundPool.Builder para versiones recientes
        AudioAttributes audioAttributes = new AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build();

        soundPool = new SoundPool.Builder()
                .setMaxStreams(1)
                .setAudioAttributes(audioAttributes)
                .build();

        // Cargamos el archivo de audio (asumimos que existe R.raw.bounce)
        bounceSoundId = soundPool.load(context, R.raw.bounce, 1);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        // Paso 2 (Continuación): Actualizamos la posición para crear movimiento constante
        x = x + velocidadX;
        y = y + velocidadY;

        // Paso 3: Detección de Límites y Rebote
        // Obtenemos dimensiones dinámicas con getWidth() y getHeight()
        int screenWidth = getWidth();
        int screenHeight = getHeight();

        boolean collision = false;

        // Rebote horizontal
        if (x - radio <= 0 || x + radio >= screenWidth) {
            velocidadX *= -1;
            collision = true;
        }

        // Rebote vertical
        if (y - radio <= 0 || y + radio >= screenHeight) {
            velocidadY *= -1;
            collision = true;
        }

        // Si hubo colisión, ejecutamos acciones adicionales
        if (collision) {
            // Paso 4: Cambio de Color Dinámico
            // Generamos un color aleatorio
            int r = random.nextInt(256);
            int g = random.nextInt(256);
            int b = random.nextInt(256);
            paint.setColor(Color.rgb(r, g, b));

            // Paso 5 (Continuación): Emitimos el sonido de impacto
            soundPool.play(bounceSoundId, 1, 1, 0, 0, 1);
        }

        // Paso 1 (Continuación): Dibujamos la pelota en la posición actual
        canvas.drawCircle(x, y, radio, paint);

        // Paso 6: Bucle Infinito de Animación
        // invalidate() le dice al sistema que redibuje la vista, creando el bucle a ~60 fps
        invalidate();
    }
}
