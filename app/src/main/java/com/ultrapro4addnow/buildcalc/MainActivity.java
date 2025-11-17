package com.ultrapro4addnow.buildcalc;


import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import android.view.MenuItem;

public class MainActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // default fragment
        getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer, new MaterialFragment()).commit();

        bottomNav.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment selected = null;
                int id = item.getItemId();
                if (id == R.id.nav_material) selected = new MaterialFragment();
                else if (id == R.id.nav_tile) selected = new TileFragment();
                else if (id == R.id.nav_paint) selected = new PaintFragment();
                else if (id == R.id.nav_interior) selected = new InteriorFragment();

                if (selected != null) {
                    getSupportFragmentManager().beginTransaction().replace(R.id.fragmentContainer, selected).commit();
                    return true;
                }
                return false;
            }
        });
    }
}
