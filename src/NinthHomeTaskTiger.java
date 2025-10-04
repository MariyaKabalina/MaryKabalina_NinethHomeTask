public class NinthHomeTaskTiger extends NinthHomeTaskAnimal {
    @Override
    public void voice() {
        System.out.println("Arrrrrr!");
    }

    @Override
    public void eat(String food) {
        if (food.equalsIgnoreCase("Meat")) {
            System.out.println("I like it, mew");
        } else {
            System.out.println("ARRRR! I'm tiger? I don't eat... " + food);
        }
    }
}
