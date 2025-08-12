package com.example.app_sstr.main.aplicacion_sstr.cliente.presentation;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.app_sstr.main.aplicacion_sstr.cliente.domain.entidadCliente;
import com.example.app_sstr.main.aplicacion_sstr.POJOs.clienteConTrabajo;
import com.example.app_sstr.main.aplicacion_sstr.cliente.data.ClienteRepository;

import java.util.List;

public class ClienteViewModel extends AndroidViewModel {
    private final ClienteRepository repository;
    private final LiveData<List<clienteConTrabajo>> clientes;

    public ClienteViewModel(@NonNull Application application) {
        super(application);
        repository = new ClienteRepository(application);
        clientes = repository.getClientesConTrabajo();
    }

    public LiveData<List<clienteConTrabajo>> getClientes() {
        return clientes;
    }

    public void insert(entidadCliente cliente) {
        repository.insert(cliente);
    }

    public void update(entidadCliente cliente) {
        repository.update(cliente);
    }

    public void delete(entidadCliente cliente) {
        repository.delete(cliente);
    }
    public LiveData<entidadCliente> getClientePorNombreYApellido(String nombres, String apellidos) {
        Log.d("ClienteViewModel", "getClientePorNombreYApellido llamado con nombres: $nombres, apellidos: $apellidos"+ nombres + apellidos);
        return repository.getClientePorNombreYApellido(nombres, apellidos);
    }
    public LiveData<Integer> getIdClientePorNombreYApellido(String nombres, String apellidos) {
        return repository.getIdClientePorNombreYApellido(nombres, apellidos);
    }
    public LiveData<entidadCliente> getClientePorId(int id) {
        return repository.getClientePorId(id);
    }
    public LiveData<List<clienteConTrabajo>> obtenerClienteConTrabajos(String nombre, String apellido) {
        return repository.obtenerClienteConTrabajos(nombre, apellido);
    }
}
