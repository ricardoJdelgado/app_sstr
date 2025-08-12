package com.example.app_sstr.main.aplicacion_sstr;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.app_sstr.main.aplicacion_sstr.cliente.data.clienteDAO;
import com.example.app_sstr.main.aplicacion_sstr.tipo.data.tipoDAO;
import com.example.app_sstr.main.aplicacion_sstr.trabajador.data.trabajadorDAO;
import com.example.app_sstr.main.aplicacion_sstr.trabajo.data.trabajoDAO;
import com.example.app_sstr.main.aplicacion_sstr.user.data.usersDAO;
import com.example.app_sstr.main.aplicacion_sstr.cliente.domain.entidadCliente;
import com.example.app_sstr.main.aplicacion_sstr.tipo.domain.entidadTipo;
import com.example.app_sstr.main.aplicacion_sstr.trabajador.domain.entidadTrabajador;
import com.example.app_sstr.main.aplicacion_sstr.trabajo.domain.entidadTrabajo;
import com.example.app_sstr.main.aplicacion_sstr.user.domain.entidadUser;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {
        entidadCliente.class,
        entidadTrabajador.class,
        entidadTipo.class,
        entidadTrabajo.class,
        entidadUser.class
},version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract clienteDAO clienteDAO();
    public abstract trabajadorDAO trabajadorDAO();
    public abstract tipoDAO tipoDAO();
    public abstract trabajoDAO trabajoDAO();
    public abstract usersDAO usersDAO();

    private static volatile AppDatabase INSTANCE;

    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "sastreria_db")
                            .addCallback(prepopulateCallback(context)) // si quieres prellenar tipos
                            .fallbackToDestructiveMigration()
                            .build();
                    Log.d("AppDatabase", "Cargando Esquema a la BD");
                }
                Log.d("AppDatabase", "Se creo la BD");

            }
        }
        return INSTANCE;
    }
    /*public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    Log.d("AppDatabase", "Creando la BD");
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "db_sastreria")
                            .addCallback(prepopulateCallback)
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }*/

    private static RoomDatabase.Callback prepopulateCallback(Context context) {
        return new RoomDatabase.Callback() {
            @Override
            public void onOpen(@NonNull SupportSQLiteDatabase db) {
                super.onCreate(db);
                Executors.newSingleThreadExecutor().execute(() -> {
                    AppDatabase database = getInstance(context);
                    tipoDAO tipoDao = database.tipoDAO();
                    if (tipoDao.countTipos() == 0) {
                        tipoDao.insertAllTipos(List.of(
                                new entidadTipo("Terno", "Terno completo de 2 piezas (pantalon o falda)", 330),
                                new entidadTipo("Saco", "Saco a medida", 200),
                                new entidadTipo("Pantalón", "Pantalón a medida", 120),
                                new entidadTipo("Chaleco", "Chaleco a medida", 100),
                                new entidadTipo("Falda", "Falda a medida", 80),
                                new entidadTipo("Traje", "Traje a medida", 250),
                                new entidadTipo("Sacon", "Sacon a medida", 150),
                                new entidadTipo("Bleizer", "Bleizer a medida", 200),
                                new entidadTipo("Jumper", "Jumper a medida", 150),
                                new entidadTipo("Otro", "Otro", 0)
                        ));
                    }
                    trabajadorDAO trabajadorDao = database.trabajadorDAO();
                    if(trabajadorDao.countTrabajadores() == 0){
                        trabajadorDao.insertAll(List.of(
                                new entidadTrabajador("Benedicto Delgado Gaspar","984681214","Maestro")));
                    }
                    usersDAO usersDao = database.usersDAO();
                    if(usersDao.countUsers() == 0){
                        usersDao.insertAll(List.of(
                                new entidadUser("admin","admin","admin",1)));
                    }
                });
            }
        };
    }

}
