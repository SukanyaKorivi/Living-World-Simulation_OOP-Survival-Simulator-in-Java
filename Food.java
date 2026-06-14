class Food {
    private String name;
    private int nutrition;
    private Position position;

    public Food(String name,int nutrition,Position position) {
        this.nutrition = nutrition;
        this.name=name;
        this.position=position;
    }

    public String getName(){
     return name;}

    public int getNutrition() {
        return nutrition;
    }

  public void consume() {
    nutrition = 0;
}
   public Position getPosition(){return position;}
}