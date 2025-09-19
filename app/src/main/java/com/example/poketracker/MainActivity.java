package com.example.poketracker;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;

import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {


    private EditText NatNum;
    private EditText Name;
    private EditText Species;
    private EditText Height;
    private EditText Weight;
    private EditText Health;
    private EditText Attack;
    private EditText Defense;

    private ArrayList<TextView> Labels;

    private RadioGroup genderSelector;

    private Spinner lvlSpinner;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.constraint);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        NatNum = findViewById(R.id.editNatNum);
        Name = findViewById(R.id.editName);
        Species = findViewById(R.id.editSpecies);
        Height = findViewById(R.id.editHeight);
        Weight = findViewById(R.id.editWeight);
        Health = findViewById(R.id.editHP);
        Attack = findViewById(R.id.editATK);
        Defense = findViewById(R.id.editDEF);
        Labels = new ArrayList<>();

        Labels.add(findViewById(R.id.NatNumLabel));
        Labels.add(findViewById(R.id.NameLabel));
        Labels.add(findViewById(R.id.speciesLabel));
        Labels.add(findViewById(R.id.genderLabel));
        Labels.add(findViewById(R.id.HeightLabel));
        Labels.add(findViewById(R.id.WeightLabel));
        Labels.add(findViewById(R.id.HPLabel));
        Labels.add(findViewById(R.id.ATKLabel));
        Labels.add(findViewById(R.id.DefLabel));

        genderSelector = findViewById(R.id.GenderSelector);


        lvlSpinner = findViewById(R.id.LvL);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.lvl_array, // Your string array resource
                android.R.layout.simple_spinner_item // Default spinner item layout
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); // Layout for dropdown items
        lvlSpinner.setAdapter(adapter);



        Button save = findViewById(R.id.Save);
        Button reset = findViewById(R.id.Reset);




        save.setOnClickListener(v -> {
            if (validateInput())
            {
                Toast.makeText(this, "Pokemon saved Successfully!", Toast.LENGTH_SHORT).show();
            }else
                Toast.makeText(this, "Fix highlighted errors", Toast.LENGTH_SHORT).show();

        });
        reset.setOnClickListener(v -> {
            resetValues();
        });



    }

    private boolean validateInput()
    {
        boolean isValid = true;
        for (TextView l: Labels)
        {
            l.setTextColor(getResources().getColor(android.R.color.black));
        }

        //for National Number
        String num = NatNum.getText().toString();

        if (num.isEmpty())
        {
            Labels.get(0).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            isValid = false;
        }

        int NatNum = Integer.valueOf(num);
        //check that National Num value is within range
        if(NatNum < 0 || NatNum > 1010)
        {
            Labels.get(0).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            isValid = false;
        }

        //for Name
        String name = Name.getText().toString();

        if (name.isEmpty())
        {

            Labels.get(1).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            isValid = false;
        }
        //check name length
        if(name.length() < 3 || name.length() > 12) {
            Labels.get(1).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            isValid = false;
        }
        //check for valid name characters.
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (!Character.isLetter(c) && c != '.' && c != ' ') {
                Labels.get(1).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                isValid = false;
            }
        }
        //check that all words in Name have a capital first letter
        String[] nameWords = name.split(" ");
        for (String word : nameWords)
        {

            if (!word.isEmpty() && !Character.isUpperCase(word.charAt(0)))
            {
                Labels.get(1).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                isValid = false;
            }
        }

        //For Species
        String species = Species.getText().toString();

        if (species.isEmpty())
        {

            Labels.get(2).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            isValid = false;
        }

        //check for valid species characters.
        for (int i = 0; i < species.length(); i++) {
            char c = species.charAt(i);
            if (!Character.isLetter(c) && c != ' ') {
                Labels.get(2).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                isValid = false;
            }
        }
        //check that all words in Species have a capital first letter
        String[] SpeciesWords = species.split(" ");
        for (String word : SpeciesWords)
        {

            if (!word.isEmpty() && !Character.isUpperCase(word.charAt(0)))
            {
                Labels.get(2).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                isValid = false;
            }
        }

        //For Gender
        int selectedId = genderSelector.getCheckedRadioButtonId();

        if (selectedId == -1 || selectedId == R.id.UnkButton)
        {
            Labels.get(3).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            isValid = false;
        }

        //For Height
        String hVal = Height.getText().toString();
        if (hVal.isEmpty())
        {
            Labels.get(4).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            isValid = false;
        }
        double height = Double.valueOf(hVal);
        if (height < 0.2 || height > 169.99)
        {
            Labels.get(4).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            isValid = false;
        }

        //For Weight
        String wVal = Weight.getText().toString();
        if (wVal.isEmpty())
        {
            Labels.get(5).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            isValid = false;
        }
        double weight = Double.valueOf(wVal);
        if (weight < 0.1 || weight > 992.7)
        {
            Labels.get(5).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            isValid = false;
        }

        //For HP
        String hpVal = Health.getText().toString();
        if (hpVal.isEmpty())
        {
            Labels.get(6).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            isValid = false;
        }
        int health = Integer.valueOf(hpVal);
        if (health < 1 || health >362)
        {
            Labels.get(6).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            isValid = false;
        }

        //For Attack
        String atkVal = Attack.getText().toString();
        if (atkVal.isEmpty())
        {
            Labels.get(7).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            isValid = false;
        }
        int attack = Integer.valueOf(atkVal);
        if (attack < 0 || attack >526)
        {
            Labels.get(7).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            isValid = false;
        }

        //for Defense
        String defVal = Defense.getText().toString();
        if (defVal.isEmpty())
        {
            Labels.get(8).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            isValid = false;
        }
        int defense = Integer.valueOf(defVal);
        if (defense < 10 || defense > 614)
        {
            Labels.get(8).setTextColor(getResources().getColor(android.R.color.holo_red_dark));
            isValid = false;
        }


        //No constraint errors
        return isValid;


    }


    public void resetValues()
    {
        for (TextView t: Labels)
        {
            t.setTextColor(getResources().getColor(R.color.black));
        }
        NatNum.setText("896");
        Name.setText("Glastrier");
        Species.setText("Wild Horse Pokemon");
        Height.setText("2.2");
        Weight.setText("800.0");
        Health.setText("0");
        Attack.setText("0");
        Defense.setText("0");
    }


}