package com.cine.Model;

import com.cine.Data.Entity;
import java.sql.ResultSet;
import java.util.ArrayList;

// Interface ORM base
public interface iORMObject {
    ArrayList<? extends Entity> getAll();
}

