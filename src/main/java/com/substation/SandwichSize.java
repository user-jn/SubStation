package com.substation;

//using enums for single source of truth

public enum SandwichSize {

//    sandwich sizes and their pricing
    FOUR(4, 5.50, 1.00, 0.50, 0.75, 0.30),
    EIGHT(8, 7.00, 2.00, 1.00, 1.50, 0.60),
    TWELVE(12, 8.50, 3.00, 1.50, 2.25, 0.90);

//    properties associated with each sandwich size
    private final int inches;
    private final double basePrice;
    private final double meatPrice;
    private final double extraMeatPrice;
    private final double cheesePrice;
    private final double extraCheesePrice;

    // constructor

    SandwichSize(int inches,
                 double basePrice,
                 double meatPrice,
                 double extraMeatPrice,
                 double cheesePrice,
                 double extraCheesePrice) {

        this.inches = inches;
        this.basePrice = basePrice;
        this.meatPrice = meatPrice;
        this.extraMeatPrice = extraMeatPrice;
        this.cheesePrice = cheesePrice;
        this.extraCheesePrice = extraCheesePrice;
    }

//       getters allow other classes to retrieve the prices without directly accessing or modifying the fields.

//        return sandwich length
        public int getInches() {
            return inches;
        }

//        return base sandwich price
        public double getBasePrice() {
            return basePrice;
        }

//        return premium meat price
        public double getMeatPrice() {
            return meatPrice;
        }

//        return additional meat price
        public double getExtraMeatPrice() {
            return extraMeatPrice;
        }

//        return premium cheese price
        public double getCheesePrice() {
            return cheesePrice;
        }

//        return additional cheese price
        public double getExtraCheesePrice() {
            return extraCheesePrice;
        }



    }


