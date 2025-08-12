package com.example.app_sstr.main.aplicacion_sstr.tipo.presentation;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.app_sstr.main.aplicacion_sstr.tipo.domain.entidadTipo;
import com.example.app_sstr.main.aplicacion_sstr.tipo.data.TipoRepository;

import java.util.List;

public class TipoViewModel extends AndroidViewModel {
    private final TipoRepository repository;
    private final LiveData<List<entidadTipo>> tipos;

    public TipoViewModel(@NonNull Application application) {
        super(application);
        repository = new TipoRepository(application);
        tipos = repository.getTodosLosTipos();
    }

    public LiveData<List<entidadTipo>> getTipos() {
        return tipos;
    }

    public void insert(entidadTipo tipo) {
        repository.insert(tipo);
    }

    public void insertAll(List<entidadTipo> tipos) {
        repository.insertAll(tipos);
    }

    public LiveData<entidadTipo> getTipoPorPrenda(String prenda) {
        return repository.getTipoPorPrenda(prenda);
    }
}
