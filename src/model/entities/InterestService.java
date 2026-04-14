package model.entities;

public interface InterestService {
    Double getInterestRate();
    Double payment(double amount, int months);
}
