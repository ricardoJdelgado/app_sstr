package com.example.app_sstr.main.aplicacion_sstr.trabajador.presentation;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.app_sstr.main.aplicacion_sstr.trabajador.data.TrabajadorRepository;
import com.example.app_sstr.main.aplicacion_sstr.trabajador.domain.entidadTrabajador;

import java.util.List;

public class TrabajadorViewModel extends AndroidViewModel {
    private final TrabajadorRepository repository;
    private final LiveData<List<entidadTrabajador>> trabajadores;

    public TrabajadorViewModel(@NonNull Application application) {
        super(application);
        repository = new TrabajadorRepository(application);
        trabajadores = repository.getTodosLosTrabajadores();
    }

    public LiveData<List<entidadTrabajador>> getTrabajadores() {
        return trabajadores;
    }

    public void insert(entidadTrabajador trabajador) {
        repository.insert(trabajador);
    }

    public void update(entidadTrabajador trabajador) {
        repository.update(trabajador);
    }

    public void insertTrabajador(entidadTrabajador trabajador) {
        repository.insertTrabajador(trabajador);
    }
}
