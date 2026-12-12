package com.adriana.holamundofirebase;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TextView tvSaludo = findViewById(R.id.tvSaludo);
        Button btnSaludar = findViewById(R.id.btnSaludar);
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        Map<String, Object> registro = new HashMap<>();
        registro.put("mensaje", "Hola Mundo conectado");
        registro.put("timestamp", FieldValue.serverTimestamp());

        db.collection("mensajes")
                .add(registro);
        btnSaludar.setOnClickListener(v ->
                tvSaludo.setText("¡Hola Mundo desde Java!")
        );
    }
}
