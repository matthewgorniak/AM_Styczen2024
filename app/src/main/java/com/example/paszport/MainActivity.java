package com.example.paszport;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ImageView czlowiek = findViewById(R.id.czlowiek);
        ImageView palec = findViewById(R.id.palec);

        EditText numer = findViewById(R.id.numer);
        EditText imie = findViewById(R.id.imie);
        EditText nazwisko = findViewById(R.id.nazwisko);

        RadioGroup oczy = findViewById(R.id.kolor);
        Button ok = findViewById(R.id.button2);

        ok.setOnClickListener(v -> {
            if (imie.getText().isEmpty())
            {
                Toast.makeText(this, "Wprowadź dane", Toast.LENGTH_SHORT).show();
                return;
            }
            if (numer.getText().isEmpty())
            {
                Toast.makeText(this, "Wprowadź dane", Toast.LENGTH_SHORT).show();
                return;
            }
            if(nazwisko.getText().isEmpty())
            {
                Toast.makeText(this, "Wprowadź dane", Toast.LENGTH_SHORT).show();
                return;
            }

            String kolor = ((RadioButton)findViewById(oczy.getCheckedRadioButtonId())).getText().toString();

            Toast.makeText(this, imie.getText().toString() + " " + nazwisko.getText().toString()  + " kolor oczu " + kolor, Toast.LENGTH_SHORT).show();

            int num = Integer.parseInt(numer.getText().toString());

            switch (num)
            {
                case 0:
                    czlowiek.setImageDrawable(getDrawable(R.drawable._00_zdjecie));
                    palec.setImageDrawable(getDrawable(R.drawable._00_odcisk));
                    break;
                case 11:
                    czlowiek.setImageDrawable(getDrawable(R.drawable._11_zdjecie));
                    palec.setImageDrawable(getDrawable(R.drawable._11_odcisk));
                    break;
                case 33:
                    czlowiek.setImageDrawable(getDrawable(R.drawable._33_zdjecie));
                    palec.setImageDrawable(getDrawable(R.drawable._33_odcisk));
                    break;
            }
        });



    }
}