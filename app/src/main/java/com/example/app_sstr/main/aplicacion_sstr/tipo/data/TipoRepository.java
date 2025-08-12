package com.example.app_sstr.main.aplicacion_sstr.tipo.data;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.app_sstr.main.aplicacion_sstr.AppDatabase;
import com.example.app_sstr.main.aplicacion_sstr.tipo.domain.entidadTipo;

import java.util.List;
import java.util.concurrent.Executors;

public class TipoRepository {
    private final tipoDAO tipoDao;
    private final LiveData<List<entidadTipo>> todosLosTipos;


    public TipoRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        tipoDao = db.tipoDAO();
        todosLosTipos = tipoDao.getAllTipos();
    }

    public LiveData<List<entidadTipo>> getTodosLosTipos() {
        return todosLosTipos;
    }

    public void insert(entidadTipo tipo) {
        Executors.newSingleThreadExecutor().execute(() -> tipoDao.insertTipo(tipo));
    }

    public void insertAll(List<entidadTipo> tipos) {
        Executors.newSingleThreadExecutor().execute(() -> tipoDao.insertAllTipos(tipos));
    }

    public LiveData<entidadTipo> getTipoPorPrenda(String prenda) {
        return tipoDao.getTipoByPrenda(prenda);
    }
}
