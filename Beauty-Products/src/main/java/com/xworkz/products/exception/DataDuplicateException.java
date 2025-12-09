package com.xworkz.products.exception;

import com.xworkz.products.DBConst;

public class DataDuplicateException extends Exception{
        public DataDuplicateException(String msg){
            super(msg);
        }
}
