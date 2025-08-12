package com.example.app_sstr.main.aplicacion_sstr.trabajo.data;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.app_sstr.main.aplicacion_sstr.AppDatabase;
import com.example.app_sstr.main.aplicacion_sstr.trabajo.domain.entidadTrabajo;
import com.example.app_sstr.main.aplicacion_sstr.POJOs.ReporteTrabajoConInfo;
import com.example.app_sstr.main.aplicacion_sstr.POJOs.trabajoCompleto;

import java.util.List;
import java.util.concurrent.Executors;

public class TrabajoRepository {
    private final trabajoDAO trabajoDao;

    public TrabajoRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        trabajoDao = db.trabajoDAO();
    }

    public void insert(entidadTrabajo trabajo) {
        Executors.newSingleThreadExecutor().execute(() -> trabajoDao.insertTrabajo(trabajo));
    }

    public LiveData<List<trabajoCompleto>> getTrabajosCompletos() {
        return trabajoDao.getTrabajosCompletos();
    }

    public LiveData<List<entidadTrabajo>> getTrabajosActivosPorCliente(int idCliente) {
        return trabajoDao.getTrabajosActivosPorCliente(idCliente);
    }

    public void actualizarTrabajo(entidadTrabajo trabajo) {
        AppDatabase.databaseWriteExecutor.execute(()->trabajoDao.actualizarTrabajo(trabajo));
        //trabajoDao.actualizarTrabajo(trabajo);
    }

    public LiveData<List<ReporteTrabajoConInfo>> getTrabajosPendientesDePruebaConInfo() {
        return trabajoDao.obtenerTrabajosPendientesDePruebaConInfo();
    }

    public void actualizarTrabajosEntregados(String fechaHoy) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            trabajoDao.actualizarTrabajosEntregados(fechaHoy);
        });
    }

    public LiveData<List<ReporteTrabajoConInfo>> obtenerTrabajosTerminadosconInfo() {
        return trabajoDao.obtenerTrabajosTerminadosconInfo();
    }
    public LiveData<List<ReporteTrabajoConInfo>> obtenerTrabajosEntregadosconInfo() {
        return trabajoDao.obtenerTrabajosEntregadosconInfo();
    }
}
