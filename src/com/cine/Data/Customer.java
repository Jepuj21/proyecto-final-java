package com.cine.Data;

import java.sql.Date;

public class Customer extends Entity {
    public int ID;
    public int StoreID;
    public String FirstName;
    public String LastName;
    public String Email;
    public short AddressID;
    public boolean Active;
    public Date CreateDate;
    public Date LastUpdate;

    public Customer() {
    }

    public Customer(int id, int storeId, String firstName, String lastName, String email,
                   short addressId, boolean active, Date createDate, Date lastUpdate) {
        this.ID = id;
        this.StoreID = storeId;
        this.FirstName = firstName;
        this.LastName = lastName;
        this.Email = email;
        this.AddressID = addressId;
        this.Active = active;
        this.CreateDate = createDate;
        this.LastUpdate = lastUpdate;
    }
}
