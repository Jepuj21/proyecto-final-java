package com.cine.Model;

import com.cine.Data.Film;
import java.sql.ResultSet;
import java.util.ArrayList;

// Modelo ORM para gestionar películas
public class FilmModel extends EntityModel {

    public FilmModel() {
        super("film", "film_id", "title", "title");
    }

    // Obtiene todas las películas
    public ArrayList<Film> getAll() {
        return mapResultSet(findAll());
    }

    // Busca película por ID
    public ArrayList<Film> getById(short id) {
        return mapResultSet(findById(id));
    }

    // Busca películas por título
    public ArrayList<Film> getByTitle(String title) {
        return mapResultSet(findByText(title));
    }

    // Mapea ResultSet a lista de películas
    private ArrayList<Film> mapResultSet(ResultSet rs) {
        ArrayList<Film> list = new ArrayList<>();
        try {
            if (rs == null) return list;
            while (rs.next()) {
                Film film = new Film(
                    rs.getShort("film_id"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getShort("release_year"),
                    rs.getShort("language_id"),
                    rs.getShort("rental_duration"),
                    rs.getDouble("rental_rate"),
                    rs.getShort("length"),
                    rs.getDouble("replacement_cost"),
                    rs.getString("rating"),
                    rs.getDate("last_update")
                );
                list.add(film);
            }
            rs.close();
        } catch (Exception e) {
            message = e.getMessage();
        }
        return list;
    }
}
