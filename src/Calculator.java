import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Calculator {

    public int addNumbers(int a, int b){
        return a + b;
    }

    public int subtractNumbers(int a, int b) throws NegativeBalanceException{
        if(b < a){
            throw new NegativeBalanceException("du får inte ha negativ nalans");
        }
        return a - b;
    }



    public double divideNumbers(int a, int b){

        try{
            return a / b;
        } catch(ArithmeticException e){
            System.out.println(" du får inte dela med 0");

            e.printStackTrace();
        } catch (Exception e){
            System.out.println("nåt gick snett");
            e.printStackTrace();
        }

       return 0;
    }

    public String readFromFile() {

        File file = new File("./src/text.txt");
        Scanner sc = null;
        String s = "";
        try {
            sc = new Scanner(file);

            while(sc.hasNextLine()){
                s += sc.nextLine();
            }
        } catch (FileNotFoundException e) {
            System.out.println("file not found");
        } catch (NullPointerException e){
            System.out.println("no scanner defined");
            e.printStackTrace();
        }
        finally {
            if(sc != null){
                sc.close();
            }

        }


        return s;
    }

    public String readFromFileWithTryByResource() {

        File file = new File("./src/text.txt");
        String s = "";
        try(Scanner sc = new Scanner(file)){

            while(sc.hasNextLine()){


                s += sc.nextLine();
            }
        } catch (IOException e){
            System.out.println("File not found");
            e.printStackTrace();
        }

        return s;
    }
}
