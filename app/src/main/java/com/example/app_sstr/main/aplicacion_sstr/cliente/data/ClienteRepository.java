package com.example.app_sstr.main.aplicacion_sstr.cliente.data;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.app_sstr.main.aplicacion_sstr.AppDatabase;
import com.example.app_sstr.main.aplicacion_sstr.cliente.domain.entidadCliente;
import com.example.app_sstr.main.aplicacion_sstr.POJOs.clienteConTrabajo;

import java.util.List;
import java.util.concurrent.Executors;

public class ClienteRepository {
    private final clienteDAO clienteDao;
    private final LiveData<List<clienteConTrabajo>> clientesConTrabajo;

    public ClienteRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        clienteDao = db.clienteDAO();
        clientesConTrabajo = clienteDao.getclienteConTrabajo();
    }

    public LiveData<List<clienteConTrabajo>> getClientesConTrabajo() {
        return clientesConTrabajo;
    }

    public void insert(entidadCliente cliente) {
        Executors.newSingleThreadExecutor().execute(() -> clienteDao.insertCliente(cliente));
    }

    public void update(entidadCliente cliente) {
        Executors.newSingleThreadExecutor().execute(() -> clienteDao.updateCliente(cliente));
    }

    public void delete(entidadCliente cliente) {
        Executors.newSingleThreadExecutor().execute(() -> clienteDao.deleteCliente(cliente));
    }
    public LiveData<entidadCliente> getClientePorNombreYApellido(String nombres, String apellidos) {
        return clienteDao.getClientePorNombreYApellido(nombres, apellidos);
    }

    public LiveData<Integer> getIdClientePorNombreYApellido(String nombres, String apellidos) {
        return clienteDao.getIdClientePorNombreYApellido(nombres, apellidos);
    }
    public LiveData<entidadCliente> getClientePorId(int id) {
        return clienteDao.getClientePorId(id);
    }

    public LiveData<List<clienteConTrabajo>> obtenerClienteConTrabajos(String nombre, String apellido) {
        return clienteDao.obtenerClienteConTrabajos(nombre, apellido);
    }
}
