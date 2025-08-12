package com.example.app_sstr.main.aplicacion_sstr.cliente.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.example.app_sstr.main.aplicacion_sstr.POJOs.clienteConTrabajo;
import com.example.app_sstr.main.aplicacion_sstr.cliente.domain.entidadCliente;


import java.util.List;

@Dao
public interface clienteDAO {

    @Transaction // Room ejecuta esto en una transacción para consistencia
    @Query("SELECT * FROM cliente")
    LiveData<List<clienteConTrabajo>> getclienteConTrabajo();

    @Transaction
    @Query("SELECT * FROM cliente WHERE id_cliente = :idCliente")
    LiveData<clienteConTrabajo> getclienteConTrabajoById(int idCliente);

    //para traer todo el nombre y apelldo del cliente
    @Query("SELECT * FROM cliente WHERE LOWER(nombres) = LOWER(:nombres) AND LOWER(apellidos) = LOWER(:apellidos) LIMIT 1")
    LiveData<entidadCliente> getClientePorNombreYApellido(String nombres, String apellidos);

    @Insert(onConflict = OnConflictStrategy.REPLACE) // Reemplaza si hay conflicto de ID
    void insertCliente(entidadCliente cliente);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAllClientes(List<entidadCliente> clientes);

    @Update
    void updateCliente(entidadCliente cliente);

    @Delete
    void deleteCliente(entidadCliente cliente);

    @Query("SELECT id_cliente FROM cliente WHERE nombres = :nombres AND apellidos = :apellidos LIMIT 1")
    LiveData<Integer> getIdClientePorNombreYApellido(String nombres, String apellidos);

    @Query("SELECT * FROM cliente WHERE id_cliente = :id")
    LiveData<entidadCliente> getClientePorId(int id);

    @Transaction
    @Query("SELECT * FROM cliente WHERE nombres LIKE '%' || :nombre || '%' AND apellidos LIKE '%' || :apellido || '%'")
    LiveData<List<clienteConTrabajo>> obtenerClienteConTrabajos(String nombre, String apellido);

}
