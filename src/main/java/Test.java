import java.util.Scanner;

public class Test {
    public static void main(String[] args) throws Exception {
        Context context = new Context();
        Scanner scanner = new Scanner(System.in);
        while (true){
            System.out.print("Quelle strategy ?");
            String strategyName = scanner.nextLine();
            Class strategyClass= Class.forName(strategyName);
            Strategy strategy = (Strategy) strategyClass.newInstance();
            context.setStrategy(strategy);
            context.applyStrategy();
        }
    }
}
