public class NinthHomeTaskMain {
    public static void main(String[] args) {
        // 1
        Circle circle = new Circle();
        circle.drow();
        circle.erase();

        //2
        Square square = new Square();
        square.drow();
        square.erase();

        //3
        Triangle triangle = new Triangle();
        triangle.drow();
        triangle.erase();

        //4
        System.out.println(NinthHomeTaskPerson.NAME);

        //5
        NinthHomeTaskDog dog = new NinthHomeTaskDog();
        dog.eat("meat");
        dog.voice();
        dog.eat("grass");

        //6
        NinthHomeTaskTiger tiger = new NinthHomeTaskTiger();
        tiger.eat("GRASS");
        tiger.voice();
        tiger.eat("MEAT");

        //7
        NinthHomeTaskRabbit rabbit = new NinthHomeTaskRabbit();
        rabbit.eat("Grass");
        rabbit.voice();
        rabbit.eat("Meat");
    }
}
