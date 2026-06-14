class Human{

String name;
int hunger;
private boolean alive = true;
private static final int STARVATION_LIMIT = 100;
private Position position;

public Human(String name,int hunger,Position position){
 
this.name=name;
this.hunger=hunger;
this.position=position;
}

public void update(){
   if (!alive) {
    return;
}
     hunger++;
     if(hunger>=STARVATION_LIMIT)
     {alive=false;
     System.out.println(name + " died of starvation.");
     }
}

public String getName() {
    return name;}

public int getHunger() {
    return hunger;
}

public Position getPosition() {
    return position;
}


public boolean isAlive(){
    return alive;
}

public void eat(Food food) {

    hunger -= food.getNutrition();

    if (hunger < 0) {
        hunger = 0;
    }
System.out.println(name + " ate " +food.getName() +". Hunger = " +hunger);
}


public void move(int dx, int dy) {
    position.move(dx, dy);
}

@Override
public String toString() {
    return "Human{name='" + name + "', hunger=" + hunger + ", alive=" +
            alive +", position= "+position+" }";
}

public void moveToward(Position target) {

    int dx = 0;
    int dy = 0;

    if (position.getX() < target.getX()) {
        dx = 1;
    } else if (position.getX() > target.getX()) {
        dx = -1;
    }

    if (position.getY() < target.getY()) {
        dy = 1;
    } else if (position.getY() > target.getY()) {
        dy = -1;
    }

    position.move(dx, dy);
}

}