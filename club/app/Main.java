package club.app;
import club.model.*;

public class Main {
    public static void main(String[] args) {
        Membership[] memberships = new Membership[4];

        memberships[0] = new BasicMembership("Asha", 3);
        memberships[1] = new BasicMembership("Ravi");
        memberships[2] = new PremiumMembership("Meera", 6);
        memberships[3] = new PremiumMembership("Karan", 12);

        for (Membership membership : memberships) {
            System.out.println("Created: " + membership.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } 
        catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        requestFreeze(memberships[2], 20);
        requestFreeze(memberships[2], 15);
        requestFreeze(memberships[3], 30);
        requestFreeze(memberships[0], 10);

        System.out.println("Memberships created: " + Membership.getCreated());

        double total = 0;
        for (Membership membership : memberships) {
            total += membership.totalFee();
        }
        System.out.printf("Total fees: Rs. %.2f%n", total);
    }

    private static void requestFreeze(Membership membership, int days) {
        if (membership instanceof Freezable) {
            Freezable freezable = (Freezable) membership;
            try {
                freezable.freeze(days);
                System.out.println(membership.getName() + ": frozen "
                        + freezable.getFrozenDays() + " day(s)");
            } 
            catch (FreezeLimitException e) {
                System.out.println(membership.getName() + ": " + e.getMessage());
            }
        } 
        else {
            System.out.println(membership.getName() + ": freezing not available for " + membership.type());
        }
    }
}
