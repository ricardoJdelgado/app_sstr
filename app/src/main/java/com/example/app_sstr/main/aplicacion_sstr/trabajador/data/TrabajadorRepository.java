package com.example.app_sstr.main.aplicacion_sstr.trabajador.data;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.app_sstr.main.aplicacion_sstr.AppDatabase;
import com.example.app_sstr.main.aplicacion_sstr.trabajador.domain.entidadTrabajador;

import java.util.List;
import java.util.concurrent.Executors;

public class TrabajadorRepository {
    private final trabajadorDAO trabajadorDao;
    private final LiveData<List<entidadTrabajador>> todosLosTrabajadores;

    public TrabajadorRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        trabajadorDao = db.trabajadorDAO();
        todosLosTrabajadores = trabajadorDao.getAllTrabajadores();
    }

    public LiveData<List<entidadTrabajador>> getTodosLosTrabajadores() {
        return todosLosTrabajadores;
    }

    public void insert(entidadTrabajador trabajador) {
        Executors.newSingleThreadExecutor().execute(() -> trabajadorDao.insertTrabajador(trabajador));
    }

    public void update(entidadTrabajador trabajador) {
        Executors.newSingleThreadExecutor().execute(() -> trabajadorDao.updateTrabajador(trabajador));
    }

    public void insertTrabajador(entidadTrabajador trabajador) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            trabajadorDao.insertTrabajador(trabajador);
        });
    }
}
