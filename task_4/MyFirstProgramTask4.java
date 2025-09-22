import myfirstpackage.*;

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