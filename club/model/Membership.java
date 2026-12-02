package club.model;

public abstract class Membership {
    private static int created = 0;

    private final String id;
    private final String name;
    private final int months;

    protected Membership(String name, int months) {
        if (months < 1 || months > 24) {
            throw new InvalidDurationException(months);
        }

        created++;
        this.id = String.format("FC%03d", created);
        this.name = name;
        this.months = months;
    }

    protected Membership(String name) {
        this(name, 1);
    }

    public final String getId() {
        return id;
    }

    public final String getName() {
        return name;
    }

    public final int getMonths() {
        return months;
    }

    public abstract String type();

    protected abstract double monthlyFee();

    public double totalFee() {
        return monthlyFee() * months;
    }

    public String receipt() {
        return String.format("%s %s %s %d month(s) Rs. %.2f",
                id, name, type(), months, totalFee());
    }

    public static int getCreated() {
        return created;
    }
}
