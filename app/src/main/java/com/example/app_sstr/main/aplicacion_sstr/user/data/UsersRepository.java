package com.example.app_sstr.main.aplicacion_sstr.user.data;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import java.util.function.Consumer;
import androidx.lifecycle.LiveData;

import com.example.app_sstr.main.aplicacion_sstr.AppDatabase;
import com.example.app_sstr.main.aplicacion_sstr.user.domain.entidadUser;
import com.example.app_sstr.main.aplicacion_sstr.POJOs.userConTrabajador;

import java.util.List;
import java.util.concurrent.Executors;

public class UsersRepository {
    private final usersDAO userDao;

    public UsersRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application); // tu clase RoomDatabase
        userDao = db.usersDAO();
    }

    public void insert(entidadUser user) {
        Executors.newSingleThreadExecutor().execute(() -> userDao.insertUser(user));
    }
    public void update(entidadUser user) {
        Executors.newSingleThreadExecutor().execute(() -> userDao.updateUser(user));
    }
    public void delete(entidadUser user) {
        Executors.newSingleThreadExecutor().execute(() -> userDao.deleteUser(user));
    }
    public LiveData<List<userConTrabajador>> getUsuariosConCliente() {
        return userDao.getUsersConClienteLive();
    }

    public void validarCredencialesAsync(String usuario, String contrasena, Consumer<Boolean> callback) {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            int count = userDao.countUsuariosValidos(usuario, contrasena);
            boolean esValido = count > 0;
            new Handler(Looper.getMainLooper()).post(() -> callback.accept(esValido));
        });
    }
    public void prepararBD() {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            try {
                userDao.prepararBD();
            } catch (Exception ignored) {
                Log.d("Repo", "DB aún vacía o sin datos");
            }
        });
    }
}
