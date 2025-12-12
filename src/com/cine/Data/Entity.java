package com.cine.Data;

import java.time.LocalDate;

public class Entity {

    public static class entity{
        public static LocalDate getcurrentData(){
            LocalDate today = LocalDate.now();
            return today;
        }
    }
}
