import java.util.Scanner;
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        World world = new World();

        System.out.println("Enter number of humans:");
        int count = sc.nextInt();
        sc.nextLine();

        while (count > 0) {

            System.out.println("Enter name:");
            String name = sc.nextLine();

            System.out.println("Enter hunger:");
            int hunger = sc.nextInt();
            sc.nextLine();

            System.out.println("enter position");
            int x=sc.nextInt();
            sc.nextLine();
 
            int y=sc.nextInt();
            sc.nextLine();

            world.addHuman(new Human(name, hunger,new Position(x,y)));

            count--;
        }

        System.out.println("Enter number of food items:");
        int count1 = sc.nextInt();
        sc.nextLine();

        while (count1 > 0) {

            System.out.println("Enter name of food item:");
            String name = sc.nextLine();

            System.out.println("Enter nutrients:");
            int nutrients = sc.nextInt();
            sc.nextLine();

            System.out.println("enter position");
            int x=sc.nextInt();
            sc.nextLine();
 
            int y=sc.nextInt();
            sc.nextLine();

            world.addFood(new Food(name, nutrients,new Position(x,y)));

            count1--;
        }

    while(!world.getHumans().isEmpty()){
        world.update();}
    }
}