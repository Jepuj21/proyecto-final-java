package com.cine.Data;

import java.sql.Date;

public class Store extends Entity {
    public byte ID;
    public short ManagerStaffID;
    public short AddressID;
    public Date LastUpdate;

    public Store() {
    }

    public Store(byte id, short managerStaffId, short addressId, Date lastUpdate) {
        this.ID = id;
        this.ManagerStaffID = managerStaffId;
        this.AddressID = addressId;
        this.LastUpdate = lastUpdate;
    }
}
