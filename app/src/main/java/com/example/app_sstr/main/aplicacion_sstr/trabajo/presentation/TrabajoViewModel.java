package com.example.app_sstr.main.aplicacion_sstr.trabajo.presentation;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.app_sstr.main.aplicacion_sstr.trabajo.domain.entidadTrabajo;
import com.example.app_sstr.main.aplicacion_sstr.POJOs.ReporteTrabajoConInfo;
import com.example.app_sstr.main.aplicacion_sstr.POJOs.trabajoCompleto;
import com.example.app_sstr.main.aplicacion_sstr.trabajo.data.TrabajoRepository;

import java.util.List;

public class TrabajoViewModel extends AndroidViewModel {
    private final TrabajoRepository repository;
    private final LiveData<List<trabajoCompleto>> trabajos;

    private final LiveData<List<ReporteTrabajoConInfo>> trabajosPendientesDePrueba;
    private final LiveData<List<ReporteTrabajoConInfo>> trabajosTerminadosconInfo;
    private final LiveData<List<ReporteTrabajoConInfo>> trabajosEntregadosconInfo;

    public TrabajoViewModel(@NonNull Application application) {
        super(application);
        repository = new TrabajoRepository(application);
        trabajos = repository.getTrabajosCompletos();
        trabajosPendientesDePrueba = repository.getTrabajosPendientesDePruebaConInfo();
        trabajosTerminadosconInfo = repository.obtenerTrabajosTerminadosconInfo();
        trabajosEntregadosconInfo = repository.obtenerTrabajosEntregadosconInfo();
    }

    public LiveData<List<trabajoCompleto>> getTrabajos() {
        return trabajos;
    }

    public void insert(entidadTrabajo trabajo) {
        repository.insert(trabajo);
    }

    public LiveData<List<entidadTrabajo>> getTrabajosActivosPorCliente(int idCliente) {
        return repository.getTrabajosActivosPorCliente(idCliente);
    }

    public void actualizarTrabajo(entidadTrabajo trabajo) {
        repository.actualizarTrabajo(trabajo);
    }

    public LiveData<List<ReporteTrabajoConInfo>> getTrabajosPendientesDePrueba() {
        return trabajosPendientesDePrueba;
    }

    public void actualizarTrabajosEntregados(String fechaHoy) {
        repository.actualizarTrabajosEntregados(fechaHoy);
    }

    public LiveData<List<ReporteTrabajoConInfo>> obtenerTrabajosTerminadosconInfo() {
        return trabajosTerminadosconInfo;
    }

    public LiveData<List<ReporteTrabajoConInfo>> obtenerTrabajosEntregadosconInfo() {
        return trabajosEntregadosconInfo;
    }
}
