package com.example.app_sstr.main.aplicacion_sstr.user.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.example.app_sstr.main.aplicacion_sstr.POJOs.userConTrabajador;
import com.example.app_sstr.main.aplicacion_sstr.user.domain.entidadUser;

import java.util.List;

@Dao
public interface usersDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE) // Reemplaza si hay conflicto de ID
    void insertUser(entidadUser user);
    @Update
    void updateUser(entidadUser user);
    @Delete void deleteUser(entidadUser user);
    @Transaction
    @Query("SELECT * FROM users")
    LiveData<List<userConTrabajador>> getUsersConClienteLive();

    @Query("SELECT COUNT(*) FROM users")
    int countUsers();
    @Query("SELECT * FROM users WHERE usuario = :usuario AND contraseña = :contrasena")
    int countUsuariosValidos(String usuario, String contrasena);
    @Insert (onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<entidadUser> lista);

    @Query("SELECT 1 FROM users LIMIT 1")
    int prepararBD();  // Puede devolver cualquier cosa, aquí 1
}
