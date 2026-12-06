package sept19;

class Main {
    int calculate() {
       return 10 + 20;
   }

   public static void main(String[] args) {
       Main m = new Main();
       int y = 10;
       int x = m.calculate();//calling x value 30
       System.out.println(x);//30
       System.out.println(y + x);//10 + 30 = 40
       System.out.println(x * 2);// 60
   }
}
