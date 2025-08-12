package com.example.app_sstr.main.aplicacion_sstr.trabajador.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.app_sstr.main.aplicacion_sstr.trabajador.domain.entidadTrabajador;

import java.util.List;

@Dao
public interface trabajadorDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertTrabajador(entidadTrabajador trabajador);

    @Update
    void updateTrabajador(entidadTrabajador trabajador);

    @Query("SELECT * FROM trabajador ORDER BY nombre ASC")
    LiveData<List<entidadTrabajador>> getAllTrabajadores();

    @Query("SELECT * FROM trabajador WHERE id_trabajador = :id")
    LiveData<entidadTrabajador> getTrabajadorById(int id);

    @Delete
    void deleteTrabajador(entidadTrabajador trabajador);
    @Query("SELECT COUNT(*) FROM trabajador")
    int countTrabajadores();

    @Insert (onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<entidadTrabajador> lista);

}
