// SubscriptionSystem.java


interface SubscriptionPlan {
    double getBasePrice();
    String getDuration();
}

interface Benefit {
    String getDescription();
}

interface DiscountPolicy {
    double applyDiscount(double basePrice);
}

interface RenewalPolicy {
    String getRenewalType();
}



interface SubscriptionFactory {
    SubscriptionPlan createPlan();
    Benefit createBenefit();
    DiscountPolicy createDiscountPolicy();
    RenewalPolicy createRenewalPolicy();
}


class MonthlyPlan implements SubscriptionPlan {
    @Override
    public double getBasePrice() {
        return 15.0;
    }

    @Override
    public String getDuration() {
        return "30 days";
    }
}

class MonthlyBenefit implements Benefit {
    @Override
    public String getDescription() {
        return "Access to standard content";
    }
}

class MonthlyDiscountPolicy implements DiscountPolicy {
    @Override
    public double applyDiscount(double basePrice) {
        return basePrice * 0.95; // 5% discount
    }
}

class MonthlyRenewalPolicy implements RenewalPolicy {
    @Override
    public String getRenewalType() {
        return "Automatic monthly renewal";
    }
}

class MonthlySubscriptionFactory implements SubscriptionFactory {
    @Override
    public SubscriptionPlan createPlan() {
        return new MonthlyPlan();
    }

    @Override
    public Benefit createBenefit() {
        return new MonthlyBenefit();
    }

    @Override
    public DiscountPolicy createDiscountPolicy() {
        return new MonthlyDiscountPolicy();
    }

    @Override
    public RenewalPolicy createRenewalPolicy() {
        return new MonthlyRenewalPolicy();
    }
}



class AnnualPlan implements SubscriptionPlan {
    @Override
    public double getBasePrice() {
        return 150.0;
    }

    @Override
    public String getDuration() {
        return "365 days";
    }
}

class AnnualBenefit implements Benefit {
    @Override
    public String getDescription() {
        return "Access to premium content + priority support";
    }
}

class AnnualDiscountPolicy implements DiscountPolicy {
    @Override
    public double applyDiscount(double basePrice) {
        return basePrice * 0.85; // 15% discount
    }
}

class AnnualRenewalPolicy implements RenewalPolicy {
    @Override
    public String getRenewalType() {
        return "Automatic yearly renewal";
    }
}

class AnnualSubscriptionFactory implements SubscriptionFactory {
    @Override
    public SubscriptionPlan createPlan() {
        return new AnnualPlan();
    }

    @Override
    public Benefit createBenefit() {
        return new AnnualBenefit();
    }

    @Override
    public DiscountPolicy createDiscountPolicy() {
        return new AnnualDiscountPolicy();
    }

    @Override
    public RenewalPolicy createRenewalPolicy() {
        return new AnnualRenewalPolicy();
    }
}



class LifetimePlan implements SubscriptionPlan {
    @Override
    public double getBasePrice() {
        return 500.0;
    }

    @Override
    public String getDuration() {
        return "Lifetime access";
    }
}

class LifetimeBenefit implements Benefit {
    @Override
    public String getDescription() {
        return "Unlimited premium access + VIP support";
    }
}

class LifetimeDiscountPolicy implements DiscountPolicy {
    @Override
    public double applyDiscount(double basePrice) {
        return basePrice * 0.75; // 25% discount
    }
}

class LifetimeRenewalPolicy implements RenewalPolicy {
    @Override
    public String getRenewalType() {
        return "No renewal required";
    }
}

class LifetimeSubscriptionFactory implements SubscriptionFactory {
    @Override
    public SubscriptionPlan createPlan() {
        return new LifetimePlan();
    }

    @Override
    public Benefit createBenefit() {
        return new LifetimeBenefit();
    }

    @Override
    public DiscountPolicy createDiscountPolicy() {
        return new LifetimeDiscountPolicy();
    }

    @Override
    public RenewalPolicy createRenewalPolicy() {
        return new LifetimeRenewalPolicy();
    }
}


public class SubscriptionSystem {

    public static void main(String[] args) {

        SubscriptionFactory factory;

        // ==========================
        // CHANGE THE FACTORY HERE
        // ==========================
        // Options: MonthlySubscriptionFactory, AnnualSubscriptionFactory, LifetimeSubscriptionFactory
        factory = new MonthlySubscriptionFactory();
        // factory = new AnnualSubscriptionFactory();
        // factory = new LifetimeSubscriptionFactory();

        SubscriptionPlan plan = factory.createPlan();
        Benefit benefit = factory.createBenefit();
        DiscountPolicy discount = factory.createDiscountPolicy();
        RenewalPolicy renewal = factory.createRenewalPolicy();

        double finalPrice = discount.applyDiscount(plan.getBasePrice());

        System.out.println("=== SUBSCRIPTION DETAILS ===");
        System.out.println("Duration: " + plan.getDuration());
        System.out.println("Base price: $" + plan.getBasePrice());
        System.out.println("Final price after discount: $" + finalPrice);
        System.out.println("Benefits: " + benefit.getDescription());
        System.out.println("Renewal: " + renewal.getRenewalType());
    }
}