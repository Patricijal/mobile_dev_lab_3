package com.example.lab_3;

import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    EditText editText;
    Button button;
    RatingBar ratingBar;
    AutoCompleteTextView autoCompleteTextView;
    TimePicker timePicker;
    DatePicker datePicker;
    Switch switch_jungiklis;
    Spinner spiner;
    String vardas_pavarde, pasirinktasMiestas, padalinys, laikasFormatuotas, dataFormatuota, bendrasRezultatas;
    String[] padaliniai;
    float sudetingumas;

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

        editText = findViewById(R.id.editText_pavad);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                vardas_pavarde = String.valueOf(editText.getText());
                Log.i("PL", "vardas_pavarde" + vardas_pavarde);

            }
        });

        padaliniai = getResources().getStringArray(R.array.padaliniai);

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,
                android.R.layout.simple_dropdown_item_1line, padaliniai);
        autoCompleteTextView = (AutoCompleteTextView)
                findViewById(R.id.autoComplete_padaliniai);
        autoCompleteTextView.setAdapter(adapter);

        autoCompleteTextView.setOnItemClickListener((adapterView, view, position, id) -> {
            Log.i("PL", padaliniai[position]);
            Log.i("PL", "pozicija "+ position);
            padalinys = (String) adapterView.getItemAtPosition(position);
            Log.i("PL", "Pasirinkta: " + padalinys);
        });

        ratingBar = findViewById(R.id.sudetingumas_ratingBar);
        ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {
            @Override
            public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {
                sudetingumas = ratingBar.getRating();
                Log.i("PL", "Pasirinktas sudetingumas: " + sudetingumas);
            }
        });

        spiner = findViewById(R.id.miestai_spineris);
        spiner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int position, long id) {
                pasirinktasMiestas = (String) adapterView.getItemAtPosition(position);
                Log.i("PL", "Pasirinktas miestas: " + pasirinktasMiestas);
                pasirinktasMiestas = spiner.getSelectedItem().toString();
                Log.i("PL", "Pasirinktas miestas: " + pasirinktasMiestas);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        timePicker = findViewById(R.id.timePicker_laikas);
        timePicker.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() {
            @Override
            public void onTimeChanged(TimePicker view, int hourOfDay, int minute) {
                int minutes = timePicker.getMinute();
                int hours = timePicker.getHour();
                if (minutes < 10) {
                    laikasFormatuotas = hours + ":0" + minutes;
                } else {
                    laikasFormatuotas = hours + ":" + minutes;
                }
                Log.i("PL", "Pasirinktas laikas: " + laikasFormatuotas);

//                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//                    DateTimeFormatter europeanTimepatern = DateTimeFormatter.ISO_DATE;
//                    laikasFormatuotas = Arrays.toString(new String[]{europeanTimepatern.format(LocalTime.of(hours, minutes))});
//                    Log.i("PL", "Pasirinktas laikas: " + laikasFormatuotas);
//                }
            }
        });

        datePicker = findViewById(R.id.datePicker_data);
        datePicker.setOnDateChangedListener(new DatePicker.OnDateChangedListener() {
            @Override
            public void onDateChanged(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                int day = datePicker.getDayOfMonth();
                int month = datePicker.getMonth();
                int year1 = datePicker.getYear();
                dataFormatuota = day + "." + month + "." + year1;
                Log.i("PL", "Pasirinkta data: " + dataFormatuota);
            }
        });

        button = findViewById(R.id.mygt);
        switch_jungiklis = findViewById(R.id.switch_reg);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (switch_jungiklis.isChecked()) {
                    bendrasRezultatas = "Vardas ir pavarde: " + vardas_pavarde +
                            "\n" + "Padalinys: " + padalinys + "\n" + "Sudetingumas: "
                            + sudetingumas + "\n" + "Miestas: " + pasirinktasMiestas +
                            "\n" + "Laikas: " + laikasFormatuotas + "\n" + "Data: " +
                            dataFormatuota;
                    Log.d("PL", "Pavadinimas:" + bendrasRezultatas);

                    Snackbar snackbar = Snackbar.make(v, bendrasRezultatas,Snackbar.LENGTH_LONG).setTextMaxLines(10);
                    View.OnClickListener irasyti = new Irasyti();
                    snackbar.setAction("Patvirtinu,\nInformacija teisinga", irasyti);
                    snackbar.show();
                }
            }
        });

    }

    public class Irasyti implements View.OnClickListener{
        @Override
        public void onClick(View v) {
            Log.d("PL", "Duomenys irasomi");
            String filename = "duomenys.txt";
            try {
                MainActivity.this.openFileOutput(filename, MODE_PRIVATE).write(bendrasRezultatas.getBytes());
                Toast.makeText(MainActivity.this, "Duomenys irasomi", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}