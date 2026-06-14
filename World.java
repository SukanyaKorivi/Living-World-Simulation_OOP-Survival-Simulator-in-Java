import java.util.Random;
import java.util.List;
import java.util.ArrayList;

class World {

    private List<Human> humans = new ArrayList<>();
    private int tick;
    private List<Food> food = new ArrayList<>();
 

    public void addHuman(Human human) {
        humans.add(human);
    }

   public Food findNearestFood(Human human){
         if(food.isEmpty()) {
        return null;
    }

   	Position p1 = human.getPosition();
   	int minimum=p1.distanceTo(food.get(0).getPosition());
   	Food nearfood=food.get(0);
   
   	for(int i=0;i<food.size();i++){
         	Position p2 = food.get(i).getPosition();
   	 	int foodposition = p1.distanceTo(p2);
   	 	minimum=  Math.min(minimum,foodposition);
         
         	if(minimum == foodposition){
                 	nearfood=food.get(i) ;
                }
        
        }

 
  	return nearfood;
   }

  private void spawnFood() {

    Random random = new Random();

    int randomX = random.nextInt(10);
    int randomY = random.nextInt(10);

    Food foods = new Food(
        "Divine Fruit",
        20,
        new Position(randomX, randomY)
    );

    food.add(foods);

    System.out.println(
        "Creator blessed the world with food at "
        + foods.getPosition()
    );
}
    
    public void addFood(Food item) {
        food.add(item);
    }
    

    public List getHumans(){return humans;}

    public void update() {

        	tick++;
        	System.out.println("\n=== Tick " + tick + " ===");
 
	        for (Human human : humans) {
            		human.update();
            		System.out.println(human);
            		
			if(human.getHunger() > 80){
                                if(food.isEmpty()){
                                      System.out.println("No food in this world!"+human.getName()+" is Starving");}
           	 		
                                Food nearest = findNearestFood(human);
            			if(nearest != null){
                                        human.moveToward(nearest.getPosition());
            			        if(human.getPosition().samePosition(nearest.getPosition())){
                                           human.eat(nearest);
                                           nearest.consume();}}
                          }

                 }
    		 humans.removeIf(human -> !human.isAlive());  
      		 for (Food item : food) {
            
			if(item.getNutrition() <= 0){
				System.out.println(item.getName()+" is not found in this world");
			}
           		 System.out.println("Food item = "+item.getName()+" , nutrition = "+item.getNutrition()+" , position = "+item.getPosition());
    		}
    
    		food.removeIf(item -> item.getNutrition() <= 0);  
if (tick % 20 == 0) {

spawnFood();
}
}


    
}