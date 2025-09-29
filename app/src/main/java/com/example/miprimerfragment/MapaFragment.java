package com.example.miprimerfragment;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.miprimerfragment.databinding.FragmentMapaBinding;

public class MapaFragment extends Fragment {

   private FragmentMapaBinding binding;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }


    @SuppressLint("SetTextI18n")
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Bundle args = getArguments();
        String username = null;
        if (args != null) {
            username = args.getString("username");
        }

        TextView txtBienvenida = view.findViewById(R.id.txtBienvenida);
        if (username != null) {
            txtBienvenida.setText("Bienvenido, " + username);
        }else{
            txtBienvenida.setText("Bienvenido");
        }

        ImageView pinLocation = view.findViewById(R.id.pinLocation);
        pinLocation.setOnClickListener(v -> {
            NavController navController = Navigation.findNavController(view);
            navController.navigate(R.id.galeriaFragment);
        });
    }
}