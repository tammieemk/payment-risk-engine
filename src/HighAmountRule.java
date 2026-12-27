public class HAR implements RiskRule {
    private double threshold;

public HAR(double threshold){
    this.threshold= threshold;
}

    @Override
    public boolean isFlagged(Transaction transaction) {
        if(transaction.getAmount()>threshold){
            return true;

        } else
            return false;
    }

    @Override
    public String getRuleName(){
        return "High Amount Rule";
    }
}
