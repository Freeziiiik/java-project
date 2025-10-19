public class Car {
    private int id;
    private String mark;
    private String model;
    private int year;
    private String color;
    private int price;
    private String number;

    public Car(int id, String mark, String model, int year, String color, int price, String number){
        this.id = id;
        this.mark = mark;
        this.model = model;
        this.year = year;
        this.color = color;
        this.price = price;
        this.number = number;

    }

    public int getid(){
        return id;
    }
    public void setid(int id){
        this.id = id;
    }


    public String getmark(){
        return mark;
    }
    public void setmark(String mark){
        this.mark = mark;
    }
    

    public String getmodel(){
        return model;
    }
    public void setmodel(String model){
        this.model = model;
    }


    public int getyear(){
        return year;
    }
    public void setyear(int year){
        this.year = year;
    }


    public String getcolor(){
        return color;
    }
    public void setcolor(String color){
        this.color = color;
    }


    public int getprice(){
        return price;
    }
    public void setprice(int price){
        this.price = price;
    }


    public String getnumber(){
        return number;
    }
    public void setnumber(String number){
        this.number = number;
    }


}