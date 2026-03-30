package com.example.lr_2_1;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    ArrayList<Recipe> recipes = new ArrayList<Recipe>();
    private Spinner cuisineSpinner, typeSpinner;
    private MediaPlayer mPlayer;
    RecipeAdapter.OnRecipeClickListener recipeClickListener = new RecipeAdapter.OnRecipeClickListener() {
        @Override
        public void onRecipeClick(Recipe recipe, int position) {
            Intent intent = new Intent(MainActivity.this, RecipeActivity.class);
            intent.putExtra("recipe_obj", recipe);
            startActivity(intent);
        }
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setInitialData();

        RecyclerView recyclerView = findViewById(R.id.list);
        RecipeAdapter adapter = new RecipeAdapter(this,recipes, recipeClickListener);
        recyclerView.setAdapter(adapter);

        cuisineSpinner = findViewById(R.id.cuisineSpinner);
        typeSpinner = findViewById(R.id.typeSpinner);

        mPlayer = MediaPlayer.create(this, R.raw.avril);
        if (mPlayer != null) {
            mPlayer.start();

            mPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    stopAndRelease();
                }
            });
        }

        String[] cuisineDisplayNames = getResources().getStringArray(R.array.cuisine_display_names);
        String[] typeDisplayNames = getResources().getStringArray(R.array.type_display_names);
        String[] technicalKeys = getResources().getStringArray(R.array.cuisine_keys);

        ArrayAdapter<String> typeSpinnerAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, typeDisplayNames);
        typeSpinner.setAdapter(typeSpinnerAdapter);

        ArrayAdapter<String> cuisineSpinnerAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, cuisineDisplayNames);
        cuisineSpinner.setAdapter(cuisineSpinnerAdapter);

        cuisineSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedKey = new String();
                if (position == 0) {
                    selectedKey = "All";
                } else {
                    selectedKey = cuisineDisplayNames[position];
                }
                adapter.setCuisineFilter(selectedKey);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
        typeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedKey = new String();
                if (position == 0) {
                    selectedKey = "All";
                } else {
                    selectedKey = typeDisplayNames[position];
                }
                adapter.setTypeFilter(selectedKey);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setInitialData(){

        this.recipes.add(new Recipe (getString(R.string.pasta), getString(R.string.italy), getString(R.string.supper),
                Arrays.asList("Лапша", "Томаты", "Соль"),
                new ArrayList<>(Arrays.asList(getString(R.string.pasta_rep_1), getString(R.string.pasta_rep_2), getString(R.string.pasta_rep_3))),
                R.drawable.pasta, R.raw.pasta));
        this.recipes.add(new Recipe (getString(R.string.pizza), getString(R.string.italy), getString(R.string.dinner),
                Arrays.asList("Тесто", "Томаты", "Соль"),
                new ArrayList<>(Arrays.asList(getString(R.string.pizza_rep_1), getString(R.string.pizza_rep_2), getString(R.string.pizza_rep_3))),
                R.drawable.pizza, R.raw.pochk));
        this.recipes.add(new Recipe (getString(R.string.lazaniya), getString(R.string.italy), getString(R.string.breakfast),
                Arrays.asList(getString(R.string.lazaniya_rep_1), getString(R.string.lazaniya_rep_2), getString(R.string.lazaniya_rep_3)),
                new ArrayList<>(Arrays.asList(getString(R.string.lazaniya_rep_1), getString(R.string.lazaniya_rep_2), getString(R.string.lazaniya_rep_3))),
                R.drawable.lazaniyz, R.raw.pochk));
        this.recipes.add(new Recipe (getString(R.string.salo), getString(R.string.russia), getString(R.string.breakfast),
                Arrays.asList("Лапша", "Томаты", "Соль"),
                new ArrayList<>(Arrays.asList(getString(R.string.salo_rep_1), getString(R.string.salo_rep_2), getString(R.string.salo_rep_3))),
                R.drawable.salo, R.raw.pochk));
        this.recipes.add(new Recipe (getString(R.string.chicken_kiev), getString(R.string.russia), getString(R.string.dinner),
                Arrays.asList("Лапша", "Томаты", "Соль"),
                new ArrayList<>(Arrays.asList(getString(R.string.chicken_kiev_rep_1), getString(R.string.chicken_kiev_rep_2), getString(R.string.chicken_kiev_rep_3))),
                R.drawable.kotleta, R.raw.pochk));
        this.recipes.add(new Recipe (getString(R.string.borsch), getString(R.string.russia), getString(R.string.supper),
                Arrays.asList("Лапша", "Томаты", "Соль"),
                new ArrayList<>(Arrays.asList(getString(R.string.borsch_rep_1), getString(R.string.borsch_rep_2), getString(R.string.borsch_rep_3))),
                R.drawable.borch, R.raw.pochk));
        this.recipes.add(new Recipe (getString(R.string.сhicken_tikka_masala), getString(R.string.india), getString(R.string.supper),
                Arrays.asList("Лапша", "Томаты", "Соль"),
                new ArrayList<>(Arrays.asList(getString(R.string.сhicken_tikka_masala_rep_1), getString(R.string.сhicken_tikka_masala_rep_2), getString(R.string.сhicken_tikka_masala_rep_3))),
                R.drawable.tikka, R.raw.pochk));
        this.recipes.add(new Recipe (getString(R.string.сhapati), getString(R.string.india), getString(R.string.breakfast),
                Arrays.asList("Лапша", "Томаты", "Соль"),
                new ArrayList<>(Arrays.asList(getString(R.string.сhapati_rep_1), getString(R.string.сhapati_rep_2), getString(R.string.сhapati_rep_3))),
                R.drawable.chapati, R.raw.pochk));
        this.recipes.add(new Recipe (getString(R.string.сurry), getString(R.string.india), getString(R.string.dinner),
                Arrays.asList("Лапша", "Томаты", "Соль"),
                new ArrayList<>(Arrays.asList(getString(R.string.сurry_rep_1), getString(R.string.сurry_rep_2), getString(R.string.сurry_rep_3))),
                R.drawable.kari, R.raw.pochk));

    }

    public void onClickSettings(View view){
        Intent intent = new Intent(this, SettingsActivity.class);
        startActivity(intent);
    }
    private void stopAndRelease() {
        if (mPlayer != null) {
            mPlayer.release();
            mPlayer = null;
        }
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopAndRelease();
    }
}