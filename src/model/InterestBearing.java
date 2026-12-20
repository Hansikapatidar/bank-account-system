package model;

/** Interface: implemented by accounts that earn interest. */
public interface InterestBearing {
    double calculateInterest();

    void addInterest();
}
