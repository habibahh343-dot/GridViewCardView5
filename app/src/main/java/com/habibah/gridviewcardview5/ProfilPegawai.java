package com.habibah.gridviewcardview5;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.EditText;

public class ProfilPegawai extends AppCompatActivity {
    EditText edNamaPegawai, edAlamat, edUmur;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil_pegawai);
        edNamaPegawai = findViewById(R.id.edNamaPegawai);
        edAlamat = findViewById(R.id.edAlamat);
        edUmur = findViewById(R.id.edUmur);

        findViewById(R.id.btnKirim).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String umur = edUmur.getText().toString();
                Intent x = new Intent(ProfilPegawai.this, ProfilPegawaiKirim.class);
                x.putExtra("nama", edNamaPegawai.getText().toString());
                x.putExtra("alamat", edAlamat.getText().toString());
                x.putExtra("umur", umur.isEmpty() ? 0f : Float.parseFloat(umur));
                startActivity(x);
            }
        });
    }
}
