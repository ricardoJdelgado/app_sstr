package com.example.app_sstr.main.aplicacion_sstr.tipo.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.app_sstr.main.aplicacion_sstr.user.data.usersDAO;
import com.example.app_sstr.main.aplicacion_sstr.tipo.domain.entidadTipo;

import java.util.List;

@Dao
public interface tipoDAO extends usersDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertTipo(entidadTipo tipo);

    @Query("SELECT * FROM tipo ORDER BY prenda ASC")
    LiveData<List<entidadTipo>> getAllTipos();

    @Query("SELECT * FROM tipo WHERE id_tipo = :id")
    LiveData<entidadTipo> getTipoById(int id);

    @Query("SELECT * FROM tipo ORDER BY prenda ASC")
    List<entidadTipo> obtenerTodos();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAllTipos(List<entidadTipo> tipos);

    @Query("SELECT COUNT(*) FROM tipo")
    int countTipos();

    @Query("SELECT * FROM tipo WHERE prenda =  :prenda")
    LiveData<entidadTipo> getTipoByPrenda(String prenda);
}
