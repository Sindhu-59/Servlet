package com.xworkz.books;

public enum DBConst {

    URL("jdbc:mysql://localhost:3306/bookstore"),
   Username("root"),
   secret("Sindhu@478");
   private String property;

   DBConst(String property){
       this.property=property;
       System.out.println("running db const");
   }

    public String getProperty() {
        return property;
    }
}
