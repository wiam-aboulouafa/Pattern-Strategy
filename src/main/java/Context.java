public class Context {
    private Strategy strategy =new DefaultStrategyImpl();
    int score = 0;
    public void applyStrategy() {
        ++score;
        System.out.println("*****************");
        strategy.perform();

        System.out.println("*****************");

        if (score >=3){
            strategy= new StrategyImpl3();
        }
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }
}