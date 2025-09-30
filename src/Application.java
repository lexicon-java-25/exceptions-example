public class Application {

    public Application() {
        run();
    }


    public void run(){

        Calculator c = new Calculator();

        System.out.println( c.divideNumbers(0,0));

        try {
            int balance = c.subtractNumbers(5,1);
        } catch (NegativeBalanceException e) {
            e.printStackTrace();
        }


        System.out.println(c.readFromFile());

        System.out.println(c.readFromFileWithTryByResource());


    }
}
