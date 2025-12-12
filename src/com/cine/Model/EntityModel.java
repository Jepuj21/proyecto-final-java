package com.cine.Model;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import com.cine.util.DatabaseConnection;

public abstract class EntityModel implements Cloneable {
    private String _objecName;
    private String _PKcolumn;
    private String _SearchExpresion;
    private String _FKcolumn;
    private String _ORDColumn;
    private String _DateColumn;
    private short _RECTop;

    private Connection oConn = null;
    private HashMap<String, Integer> ColIndexs = null;

    private PreparedStatement prepstmPK = null;
    private PreparedStatement prepstmSearch = null;
    private PreparedStatement prepstmDateRange = null;
    private PreparedStatement prepstmSearchFK = null;
    private PreparedStatement prepstmDef = null;
    private PreparedStatement prepstmMAX = null;
    private PreparedStatement prepstmFull = null;

    private Statement rawstm = null;
    private ArrayList<Statement> AllStm = null;

    protected String ActionMessage;

    public EntityModel(String objName, String pkcol, String shexp) {
        this._objecName = objName;
        this._PKcolumn = pkcol;
        this._SearchExpresion = shexp;
        this._FKcolumn = "";
        this._DateColumn = "";
        this._RECTop = 10;
        this._ORDColumn = "2,1";
        initEntity();
    }

    public EntityModel(String objName, String pkcol, String shexp, String fkcol, String ordcol) {
        this._objecName = objName;
        this._PKcolumn = pkcol;
        this._SearchExpresion = shexp;
        this._FKcolumn = fkcol;
        this._RECTop = 10;
        this._ORDColumn = "2,1";
        if (ordcol != "")
            this._ORDColumn = ordcol;
        initEntity();
    }

    public EntityModel(String objName, String pkcol, String shexp, String fkcol, String ordcol, String dtecol) {
        this._objecName = objName;
        this._PKcolumn = pkcol;
        this._SearchExpresion = shexp;
        this._FKcolumn = fkcol;
        this._RECTop = 10;
        this._ORDColumn = "2,1";
        if (ordcol != "")
            this._ORDColumn = ordcol;
        this._DateColumn = dtecol;
        initEntity();
    }

    private void initEntity() {
        AllStm = new ArrayList<Statement>();
        try {
            oConn = DatabaseConnection.getConnection();
            if (oConn != null) {
                String sqlDef = "SELECT * FROM " + _objecName + " ORDER BY " + _ORDColumn + " LIMIT 0," + _RECTop;
                prepstmDef = oConn.prepareStatement(sqlDef);
                AllStm.add(prepstmDef);
                
                String sqlPK = "SELECT * FROM " + _objecName + " WHERE " + _PKcolumn + " = ?";
                prepstmPK = oConn.prepareStatement(sqlPK);
                AllStm.add(prepstmPK);
                
                String sqlSearch = "SELECT * FROM " + _objecName + " WHERE " + _SearchExpresion + " LIKE ?";
                prepstmSearch = oConn.prepareStatement(sqlSearch);
                AllStm.add(prepstmSearch);
                
                if (!_DateColumn.isEmpty()) {
                    String sqlDateRange = "SELECT * FROM " + _objecName + " WHERE " + _DateColumn + " BETWEEN ? AND ?";
                    prepstmDateRange = oConn.prepareStatement(sqlDateRange);
                    AllStm.add(prepstmDateRange);
                }
                
                if (!_FKcolumn.isEmpty()) {
                    String sqlFK = "SELECT * FROM " + _objecName + " WHERE " + _SearchExpresion + " LIKE ? AND " + _FKcolumn + " = ?";
                    prepstmSearchFK = oConn.prepareStatement(sqlFK);
                    AllStm.add(prepstmSearchFK);
                }
                
                String sqlMAX = "SELECT MAX(" + _PKcolumn + ") FROM " + _objecName;
                prepstmMAX = oConn.prepareStatement(sqlMAX);
                AllStm.add(prepstmMAX);
                
                String sqlFull = "SELECT * FROM " + _objecName;
                prepstmFull = oConn.prepareStatement(sqlFull);
                AllStm.add(prepstmFull);
                
                rawstm = oConn.createStatement();
                AllStm.add(rawstm);
                
                ActionMessage = "Conexión establecida correctamente.";
            } else {
                ActionMessage = "Error: No se pudo establecer conexión con la base de datos.";
            }
        } catch (SQLException e) {
            ActionMessage = "Error al inicializar la entidad: " + e.getMessage();
        }
    }

    protected ResultSet Find() {
        ResultSet rSet = null;
        try {
            if (prepstmDef == null) {
                ActionMessage = "Error: Conexión a la base de datos no disponible. Verifica la configuración en DatabaseConnection.java";
                return null;
            }
            rSet = prepstmDef.executeQuery();
        } catch (SQLException e) {
            ActionMessage = e.getMessage();
        }
        return rSet;
    }

    protected ResultSet Find(boolean idFull) {
        ResultSet rSet = null;
        try {
            if (prepstmFull == null) {
                ActionMessage = "Error: Conexión a la base de datos no disponible.";
                return null;
            }
            rSet = prepstmFull.executeQuery();
        } catch (SQLException e) {
            ActionMessage = e.getMessage();
        }
        return rSet;
    }

    protected ResultSet Find(Object pkval) {
        ResultSet rSet = null;
        try {
            if (prepstmPK == null) {
                ActionMessage = "Error: Conexión a la base de datos no disponible.";
                return null;
            }
            prepstmPK.setObject(1, pkval);
            rSet = prepstmPK.executeQuery();
        } catch (SQLException e) {
            ActionMessage = e.getMessage();
        }
        return rSet;
    }

    protected ResultSet Find(Date dtein, Date dteout) {
        ResultSet rSet = null;
        try {
            if (prepstmDateRange == null) {
                ActionMessage = "Error: Conexión a la base de datos no disponible.";
                return null;
            }
            java.sql.Date sqldt1 = new java.sql.Date(dtein.getTime());
            java.sql.Date sqldt2 = new java.sql.Date(dteout.getTime());
            prepstmDateRange.setDate(1, sqldt1);
            prepstmDateRange.setDate(2, sqldt2);
            rSet = prepstmDateRange.executeQuery();
        } catch (SQLException e) {
            ActionMessage = e.getMessage();
        }
        return rSet;
    }

    protected ResultSet Find(String search) {
        ResultSet rSet = null;
        try {
            if (prepstmSearch == null) {
                ActionMessage = "Error: Conexión a la base de datos no disponible.";
                return null;
            }
            prepstmSearch.setString(1, "%" + search + "%");
            rSet = prepstmSearch.executeQuery();
        } catch (SQLException e) {
            ActionMessage = e.getMessage();
        }
        return rSet;
    }

    protected ResultSet Find(String Search, Object fkcval) {
        ResultSet rSet = null;
        try {
            if (prepstmSearchFK == null) {
                ActionMessage = "Error: Conexión a la base de datos no disponible.";
                return null;
            }
            prepstmSearchFK.setString(1, Search);
            prepstmSearchFK.setObject(2, fkcval);
            rSet = prepstmSearchFK.executeQuery();
        } catch (SQLException e) {
            ActionMessage = e.getMessage();
        }
        return rSet;
    }

    protected ResultSet Find(String strsql, boolean rawsql) {
        if (!rawsql)
            return null;
        ResultSet rSet = null;
        try {
            if (rawstm == null) {
                ActionMessage = "Error: Conexión a la base de datos no disponible.";
                return null;
            }
            rSet = rawstm.executeQuery(strsql);
        } catch (SQLException e) {
            ActionMessage = e.getMessage();
        }
        return rSet;
    }

    protected boolean Put(HashMap<String, String> putdatos) {
        boolean blnresult = false;
        String ssql = prepareUpdate(putdatos);
        try {
            rawstm.execute(ssql);
            blnresult = true;
        } catch (SQLException e) {
            ActionMessage = e.getMessage();
        }
        return blnresult;
    }

    private String prepareUpdate(HashMap<String, String> putdatos) {
        StringBuilder sb = new StringBuilder("UPDATE " + _objecName + "\n SET ");
        char separe = ' ';
        for (Map.Entry<String, String> one : putdatos.entrySet()) {
            if (one.getKey().compareToIgnoreCase(_PKcolumn) != 0) {
                sb.append("\n" + separe + one.getKey() + "=" + getSQLValue(one.getKey(), one.getValue()));
                separe = ',';
            }
        }
        sb.append("\n WHERE " + _PKcolumn + " = " + getSQLValue(_PKcolumn, putdatos.get(_PKcolumn)));
        return sb.toString();
    }

    private String prepareInsert(HashMap<String, String> adddatos) {
        StringBuilder sb = new StringBuilder("INSERT INTO " + _objecName + " (");
        StringBuilder SValue = new StringBuilder(" VALUES (");
        char separe = ' ';
        for (Map.Entry<String, String> one : adddatos.entrySet()) {
            sb.append("\n" + separe + one.getKey());
            SValue.append("\n" + separe + getSQLValue(one.getKey(), one.getValue()));
            separe = ',';
        }
        sb.append(") \n" + SValue.toString() + ")");
        return sb.toString();
    }

    private String getSQLValue(String k, String v) {
        if (isColNumeric(ColIndexs.get(k)))
            return v;
        else
            return "'" + v + "'";
    }

    private void prepareMetaIndex() throws SQLException {
        ColIndexs = new HashMap<String, Integer>();
    }

    private boolean isColNumeric(int ctype) {
        boolean yrst = false;
        switch (ctype) {
            case Types.DECIMAL:
            case Types.INTEGER:
            case Types.BIGINT:
            case Types.FLOAT:
            case Types.SMALLINT:
            case Types.NUMERIC:
            case Types.BIT:
            case Types.BOOLEAN:
                yrst = true;
                break;
        }
        return yrst;
    }

    protected long getMaxID() {
        long ymax = -1;
        try {
            ResultSet rmax = prepstmMAX.executeQuery();
            rmax.next();
            ymax = rmax.getInt(1);
            rmax.close();
        } catch (SQLException e) {
            ActionMessage = e.getMessage();
        }
        return ymax;
    }

    public void close() {
        try {
            if (AllStm != null) {
                for (Statement stm : AllStm) {
                    if (stm != null && !stm.isClosed())
                        stm.close();
                }
            }
            if (oConn != null)
                oConn.close();
        } catch (SQLException e) {
            ActionMessage = e.getMessage();
        } catch (Exception ex) {
            ActionMessage = ex.getMessage();
        }
    }

    public String getMessage() {
        return ActionMessage;
    }
}