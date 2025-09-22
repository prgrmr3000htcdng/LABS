package myfirstpackage;

public class MySecondClass {
    private int x;
    private int y;
    public MySecondClass(int a, int b) { // констактор инициализации объекта 
        x = a;
        y = b;
    } 
    public int getX() {// методы получения значений 
        return x;
    }
    public int getY() {
        return y;
    }
    public void setX(int a) { //мет модификации значений
        x = a;
    }
    public void setY(int b) {
        y = b;
    }

    public int min() { // метод для нахождения минимума 
        return x < y ? x : y;
        }
    }

