package com.cine.Model;

import com.cine.Data.Language;
import java.sql.ResultSet;
import java.util.ArrayList;

// Modelo ORM para gestionar idiomas
public class LanguageModel extends EntityModel {

    public LanguageModel() {
        super("language", "language_id", "name", "name");
    }

    // Obtiene todos los idiomas
    public ArrayList<Language> getAll() {
        return mapResultSet(findAll());
    }

    // Busca idioma por ID
    public ArrayList<Language> getById(byte id) {
        return mapResultSet(findById(id));
    }

    // Busca idiomas por nombre
    public ArrayList<Language> getByName(String name) {
        return mapResultSet(findByText(name));
    }

    // Mapea ResultSet a lista de idiomas
    private ArrayList<Language> mapResultSet(ResultSet rs) {
        ArrayList<Language> list = new ArrayList<>();
        try {
            if (rs == null) return list;
            while (rs.next()) {
                Language language = new Language(
                    rs.getByte("language_id"),
                    rs.getString("name"),
                    rs.getDate("last_update")
                );
                list.add(language);
            }
            rs.close();
        } catch (Exception e) {
            message = e.getMessage();
        }
        return list;
    }
}
