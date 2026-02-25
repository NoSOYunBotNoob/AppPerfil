package com.example.button_navigation_java;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public class ConfiguracionesFragment extends Fragment {

    public ConfiguracionesFragment() {
        // Required empty public constructor
    }

    public static ConfiguracionesFragment newInstance(String param1, String param2) {
        ConfiguracionesFragment fragment = new ConfiguracionesFragment();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_configuraciones, container, false);
    }
}