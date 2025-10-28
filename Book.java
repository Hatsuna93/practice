public class Book extends TanggibleAsset.java
private String isbon;
public Book(String name,int price,String color,String isbon){
super(name,price,color);
this.isbon = isbon;
}

public String getIsbon(){return this.isbon;}
}
