package com.habibah.gridviewcardview5;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.EditText;

public class ProfilPegawaiKirim extends AppCompatActivity {
    EditText edNamaPegawai, edAlamat, edUmur;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil_pegawai_kirim);
        edNamaPegawai = findViewById(R.id.edNamaPegawai);
        edAlamat = findViewById(R.id.edAlamat);
        edUmur = findViewById(R.id.edUmur);

        Intent x = getIntent();
        edNamaPegawai.setText(x.getStringExtra("nama"));
        edAlamat.setText(x.getStringExtra("alamat"));
        edUmur.setText("" + x.getFloatExtra("umur", 0));
    }
}
