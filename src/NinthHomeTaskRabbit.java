public class NinthHomeTaskRabbit extends NinthHomeTaskAnimal {
    @Override
    public void voice() {
        System.out.println("frr-fr");
    }

    @Override
    public void eat(String food) {
        if (food.equalsIgnoreCase("Grass")) {
            System.out.println("Frr-fr, I like it!");
        } else {
            System.out.println("I don't like" + food + " =(");
        }
    }
}
