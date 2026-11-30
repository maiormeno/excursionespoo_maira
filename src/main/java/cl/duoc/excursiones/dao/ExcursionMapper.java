package cl.duoc.excursiones.dao;

import cl.duoc.excursiones.model.Excursion;
import cl.duoc.excursiones.model.Kayak;
import cl.duoc.excursiones.model.Trekking;

import java.sql.ResultSet;
import java.sql.SQLException;

public final class ExcursionMapper {

    private ExcursionMapper () {

    }

    public static Excursion mapear(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String tipo = rs.getString("tipo");
        String codigo = rs.getString("codigo");
        int participantes = rs.getInt("participantes");
        double distanciaKm = rs.getDouble("distancia_km");

        Excursion excursion;

        if (Trekking.TIPO.equals(tipo)) {
            double desnivelMetros = rs.getDouble("desnivel_metros");
            boolean guiaBilingue = rs.getBoolean("guia_bilingue");
            boolean seguroIncluido = rs.getBoolean("seguro_incluido");

            excursion = new Trekking(codigo, participantes, distanciaKm, desnivelMetros, guiaBilingue, seguroIncluido);

        } else if (Kayak.TIPO.equals(tipo)) {
            double duracionHoras = rs.getDouble("duracion_horas");

            excursion = new Kayak(codigo, participantes, distanciaKm, duracionHoras);
        } else {
            throw new SQLException("Tipo de excusion no valido");
        }

        return excursion;
    }

}
