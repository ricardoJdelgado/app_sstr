package com.example.app_sstr.main.aplicacion_sstr.user.presentation;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.app_sstr.main.aplicacion_sstr.user.domain.entidadUser;
import com.example.app_sstr.main.aplicacion_sstr.POJOs.userConTrabajador;
import com.example.app_sstr.main.aplicacion_sstr.user.data.UsersRepository;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Consumer;

public class UsersViewModel extends AndroidViewModel {
    private final UsersRepository repository;
    private final LiveData<List<userConTrabajador>> users;

    public UsersViewModel(@NotNull Application application) {
        super(application);
        repository = new UsersRepository(application);
        users = repository.getUsuariosConCliente();
    }
     public void insert(entidadUser user) {

        repository.insert(user);
     }
     public void update(entidadUser user) {

        repository.update(user);
     }
     public void delete(entidadUser user) {

        repository.delete(user);
     }
    public void validarCredenciales(String usuario, String contrasena, Consumer<Boolean> callback) {
        repository.validarCredencialesAsync(usuario, contrasena, callback);
    }

    public void prepararBD() {
        repository.prepararBD();
    }
}
