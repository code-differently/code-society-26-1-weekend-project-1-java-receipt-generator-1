package org.codedifferently;

import java.util.Random;

public class ReceiptGenerator {

    public int mainBudget(Random random) {
        return random.nextInt(9000) + 1000;
    }



}
