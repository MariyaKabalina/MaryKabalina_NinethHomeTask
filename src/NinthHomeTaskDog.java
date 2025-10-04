public class NinthHomeTaskDog extends NinthHomeTaskAnimal {
    @Override
    public void voice() {
        System.out.println("Bow bow");
    }

    @Override
    public void eat(String food) {
        if (food.equalsIgnoreCase("Meat")) {
            System.out.println("Bow bow, I like it!");
        } else {
            System.out.println("Grrr, don't like " + food);
        }
    }
}
