package com.cine.Data;

import java.sql.Date;

public class Rental extends Entity {
    public int ID;
    public Date RentalDate;
    public int InventoryID;
    public int CustomerID;
    public Date ReturnDate;
    public int StaffID;
    public Date LastUpdate;

    public Rental() {
    }

    public Rental(int id, Date rentalDate, int inventoryId, int customerId,
                  Date returnDate, int staffId, Date lastUpdate) {
        this.ID = id;
        this.RentalDate = rentalDate;
        this.InventoryID = inventoryId;
        this.CustomerID = customerId;
        this.ReturnDate = returnDate;
        this.StaffID = staffId;
        this.LastUpdate = lastUpdate;
    }
}
