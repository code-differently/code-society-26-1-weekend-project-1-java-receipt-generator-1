package org.codedifferently;

import java.util.Random;

public class ItemPrice {

    public double mainBudget(Random random) {
        double price = random.nextDouble() * 20 + 5;
        return Math.round(price * 100.0) / 100.0;



    }

}
