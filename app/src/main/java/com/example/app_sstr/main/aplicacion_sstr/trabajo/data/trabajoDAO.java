package com.example.app_sstr.main.aplicacion_sstr.trabajo.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.example.app_sstr.main.aplicacion_sstr.POJOs.ReporteTrabajoConInfo;
import com.example.app_sstr.main.aplicacion_sstr.POJOs.trabajoCompleto;
import com.example.app_sstr.main.aplicacion_sstr.POJOs.trabajoConTipo;
import com.example.app_sstr.main.aplicacion_sstr.trabajo.domain.entidadTrabajo;

import java.util.List;

@Dao
public interface trabajoDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertTrabajo(entidadTrabajo trabajo);

    //obtener todos los trabajos
    @Query("SELECT * FROM trabajos ORDER BY fecha_registro DESC")
    LiveData<List<entidadTrabajo>> getAllTrabajos();

    //trabajos por cliete
    @Query("SELECT * FROM trabajos WHERE id_cliente = :idCliente")
    LiveData<List<entidadTrabajo>> getTrabajosPorCliente(int idCliente);

    @Update
    void actualizarTrabajo(entidadTrabajo trabajo);

    @Query("DELETE FROM trabajos WHERE id_trabajo = :id")
    void deleteTrabajoById(int id);

    @Transaction
    @Query("SELECT * FROM trabajos")
    LiveData<List<trabajoConTipo>> getTrabajosConTipo();

    //trabajo completo cliente + trabajo + tipo + trabajador
    @Transaction
    @Query("SELECT * FROM trabajos")
    LiveData<List<trabajoCompleto>> getTrabajosCompletos();

    @Query("SELECT * FROM trabajos WHERE id_cliente = :idCliente AND (estado = 'Pendiente de prueba' OR estado = 'En trabajo')")
    LiveData<List<entidadTrabajo>> getTrabajosActivosPorCliente(int idCliente);

    @Transaction
    @Query("SELECT * FROM trabajos WHERE estado = 'Pendiente de prueba'")
    LiveData<List<ReporteTrabajoConInfo>> obtenerTrabajosPendientesDePruebaConInfo();

    @Query("UPDATE trabajos SET estado = 'Entregado' WHERE estado = 'Terminado' AND fecha_entrega < :fechaHoy")
    void actualizarTrabajosEntregados(String fechaHoy);

    @Transaction
    @Query("SELECT * FROM trabajos WHERE estado = 'Terminado'")
    LiveData<List<ReporteTrabajoConInfo>> obtenerTrabajosTerminadosconInfo();

    @Transaction
    @Query("SELECT * FROM trabajos WHERE estado = 'Entregado'")
    LiveData<List<ReporteTrabajoConInfo>> obtenerTrabajosEntregadosconInfo();

}
