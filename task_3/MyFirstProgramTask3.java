class MyFirstClass {
    public static void main(String[] s) {
        if (s.length != 2) {
            System.out.println("Ошибка: нужно ровно два числа!");
            return;
        }
        
        int firstNum = Integer.parseInt(s[0]);
        int secondNum = Integer.parseInt(s[1]);
            
        MySecondClass o = new MySecondClass(firstNum, secondNum);
    
        System.out.println(o.min());
        
        for (int i = 1; i <= 8; i++) {
            for (int j = 1; j <= 8; j++) {
                o.setX(i);
                o.setY(j);  
                System.out.print(o.min()); 
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}



class MySecondClass {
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

