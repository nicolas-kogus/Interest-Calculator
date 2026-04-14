package model.entities;

public class BrazilInterestService implements InterestService{
    private Double interestRate;

    public BrazilInterestService() {}

    public BrazilInterestService(Double interestRate) {
        this.interestRate = interestRate;
    }

    @Override
    public Double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }

    @Override
    public Double payment(double amount, int months) {
        return amount * Math.pow(1.0 + interestRate / 100.0, months);
    }
}
