package com.example.button_navigation_java;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class PerfilFragment extends Fragment {

    private ImageView imgPerfil;
    private TextView tvNombre;
    private Button btnEditar;

    public PerfilFragment() {}

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_perfil, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        imgPerfil = view.findViewById(R.id.imgPerfil);
        tvNombre = view.findViewById(R.id.tvNombre);
        btnEditar = view.findViewById(R.id.btnEditar);

        btnEditar.setOnClickListener(v ->
                Navigation.findNavController(v).navigate(R.id.page_profile_form)
        );
    }

    @Override
    public void onResume() {
        super.onResume();
        // Cada vez que vuelves a Perfil, recarga datos
        String nombre = ProfileStorage.getNombre(requireContext());
        String fotoUri = ProfileStorage.getFotoUri(requireContext());

        tvNombre.setText(nombre.isEmpty() ? "Sin perfil" : nombre);

        if (fotoUri != null && !fotoUri.isEmpty()) {
            imgPerfil.setImageURI(Uri.parse(fotoUri));
        } else {
            imgPerfil.setImageResource(R.mipmap.ic_launcher);
        }
    }
}