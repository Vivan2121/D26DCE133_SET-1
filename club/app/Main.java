package club.app;

import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {
    public static void main(String[] args) {
        Membership[] members = new Membership[4];

        members[0] = new BasicMembership("Asha", 3);
        members[1] = new BasicMembership("Ravi");
        members[2] = new PremiumMembership("Meera", 6);
        members[3] = new PremiumMembership("Karan", 12);

        for (Membership member : members) {
            System.out.println("Created: " + member.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException exception) {
            System.out.println("Rejected: " + exception.getMessage());
        }

        handleFreeze(members[2], 20, false);
        handleFreeze(members[2], 15, false);
        handleFreeze(members[3], 30);
        handleFreeze(members[0], 10);

        double total = 0;
        for (Membership member : members) {
            total += member.totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.printf("Total fees: Rs. %.2f%n", total);
    }

    private static void handleFreeze(Membership member, int days) {
        handleFreeze(member, days, true);
    }

    private static void handleFreeze(Membership member, int days, boolean showMessage) {
        if (!(member instanceof Freezable)) {
            if (showMessage) {
                System.out.println(member.getName() + ": freezing not available for " + member.type());
            }
            return;
        }

        Freezable freezable = (Freezable) member;
        try {
            freezable.freeze(days);
            if (showMessage) {
                System.out.println(member.getName() + ": frozen " + days + " day(s)");
            }
        } catch (FreezeLimitException exception) {
            if (showMessage) {
                System.out.println(member.getName() + ": " + exception.getMessage());
            }
        }
    }
}