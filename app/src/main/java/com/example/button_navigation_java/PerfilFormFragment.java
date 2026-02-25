package com.example.button_navigation_java;

import android.net.Uri;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import java.io.File;
import android.Manifest;
import android.content.pm.PackageManager;
import androidx.core.content.ContextCompat;
public class PerfilFormFragment extends Fragment {

    private ImageView imgPreview;
    private EditText etNombre;
    private Button btnTomarFoto, btnGuardar, btnCancelar;

    private Uri photoUri = null;

    private ActivityResultLauncher<Uri> takePictureLauncher;
    private ActivityResultLauncher<String> requestCameraPermissionLauncher;
    public PerfilFormFragment() {}

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        takePictureLauncher = registerForActivityResult(
                new ActivityResultContracts.TakePicture(),
                success -> {
                    if (success && photoUri != null) {
                        imgPreview.setImageURI(photoUri);
                    }
                }
        );
        requestCameraPermissionLauncher = registerForActivityResult(
                new ActivityResultContracts.RequestPermission(),
                isGranted -> {
                    if (isGranted) {
                        openCamera(); // ya con permiso, abre cámara
                    } else {
                        // aquí puedes mostrar un Toast si quieres
                        // Toast.makeText(requireContext(), "Permiso de cámara denegado", Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_perfil_form, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        imgPreview = view.findViewById(R.id.imgPreview);
        etNombre = view.findViewById(R.id.etNombre);
        btnTomarFoto = view.findViewById(R.id.btnTomarFoto);
        btnGuardar = view.findViewById(R.id.btnGuardar);
        btnCancelar = view.findViewById(R.id.btnCancelar);

        // precargar datos si ya existían
        String nombre = ProfileStorage.getNombre(requireContext());
        String foto = ProfileStorage.getFotoUri(requireContext());
        etNombre.setText(nombre);

        if (foto != null && !foto.isEmpty()) {
            photoUri = Uri.parse(foto);
            imgPreview.setImageURI(photoUri);
        }

        btnTomarFoto.setOnClickListener(v -> checkCameraPermissionAndOpen());

        btnCancelar.setOnClickListener(v -> NavHostFragment.findNavController(this).popBackStack());

        btnGuardar.setOnClickListener(v -> {
            String newNombre = etNombre.getText().toString().trim();
            String fotoUriString = (photoUri != null) ? photoUri.toString() : "";

            ProfileStorage.save(requireContext(), newNombre, fotoUriString);

            // Regresar a Perfil
            NavHostFragment.findNavController(this).popBackStack();
        });
    }

    private void openCamera() {
        try {
            File imagesDir = new File(requireContext().getCacheDir(), "images");
            if (!imagesDir.exists()) imagesDir.mkdirs();

            File imageFile = File.createTempFile("perfil_", ".jpg", imagesDir);

            photoUri = FileProvider.getUriForFile(
                    requireContext(),
                    requireContext().getPackageName() + ".fileprovider",
                    imageFile
            );

            takePictureLauncher.launch(photoUri);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void checkCameraPermissionAndOpen() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            openCamera();
        } else {
            requestCameraPermissionLauncher.launch(Manifest.permission.CAMERA);
        }
    }
}