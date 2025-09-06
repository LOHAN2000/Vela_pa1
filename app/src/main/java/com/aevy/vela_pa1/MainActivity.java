package com.aevy.vela_pa1;

import android.os.Bundle;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.aevy.vela_pa1.fragments.About;
import com.aevy.vela_pa1.fragments.Aleatorio;
import com.aevy.vela_pa1.fragments.Area;
import com.aevy.vela_pa1.fragments.BinarioDecimal;
import com.aevy.vela_pa1.fragments.HexaBinario;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (savedInstanceState == null) {
            replaceFragment(new About());
            navigationView.setCheckedItem(R.id.nav_about);
        }

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar , R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationView.setNavigationItemSelectedListener(item -> {
            Fragment fragment = null;

            int id = item.getItemId();

            if (id == R.id.nav_about) {
                fragment = new About();
            } else if (id == R.id.nav_aleatorio) {
                fragment = new Aleatorio();
            } else if (id == R.id.nav_area) {
                fragment = new Area();
            } else if (id == R.id.nav_hexa_binario) {
                fragment = new HexaBinario();
            } else if (id == R.id.nav_binario_decimal) {
                fragment = new BinarioDecimal();
            }

            if (fragment != null) {
                replaceFragment(fragment);
            }

            drawerLayout.closeDrawer(GravityCompat.START); // Cierra el menú
            return true;
        });
    }

    private void replaceFragment(Fragment fragment) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.fragment_container, fragment);
        ft.commit();
    }
}