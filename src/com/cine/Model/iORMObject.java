package com.cine.Model;

import com.cine.Data.Entity;
import java.sql.ResultSet;
import java.util.ArrayList;

public interface iORMObject {
    void Mapping(ResultSet rSet);
    ArrayList<? extends Entity> Get();
    ArrayList<? extends Entity> Get(Object id);
    ArrayList<? extends Entity> Get(String Search);
}
