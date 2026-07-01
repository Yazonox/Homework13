
public class Main {
    public static void main(String[] args) {

        System.out.println("Домашняя работа 13");

        Product apple = new Product(1, "Яблоки", 150, "Фрукты");
        System.out.println(apple);
        Product apple1 = new Product(1, "Яблоки (Краснодар)", 250, "Фрукты");
        System.out.println(apple1);

        Boolean ObjEquals = apple.equals(apple1);
        System.out.println(ObjEquals);

        Product cheese = new Product(3, "Сыр Российский", 400, "Молочная продукция");
        System.out.println(cheese);
        Product pears = new Product(2, "Груши", 350, "Фрукты");
        System.out.println(pears);

        Boolean ObjEquals1 = pears.equals(cheese);
        System.out.println(ObjEquals1);

        Order alexey = new Order("Алексей Петров", new Product[]{pears, apple, apple1});
        System.out.println(alexey);
        Order natalya = new Order("Наталья Лазарева", new Product[]{pears, apple, cheese});
        System.out.println(natalya);
        Order maxim = new Order("Максим Орешкин", new Product[]{pears, apple, apple1});
        System.out.println(maxim);
        Order olga = new Order("Ольга Андреева", new Product[]{cheese, apple, pears});
        System.out.println(olga);


        System.out.println( "Сравнение корзин Алексея и Максима: " + alexey.equals(maxim));
        System.out.println("Сравнение корзин Натальи и Ольги: " + natalya.equals(olga));


    }
}