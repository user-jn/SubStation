SubStation
Next Stop: Freshness

SubStation is a Java command-line point-of-sale application for a sandwich shop. I built it for my Year Up United Java Academy capstone and gave it a subway station theme, with ASCII train artwork, a route map and colored menus.
What it does
- Customize 4, 8 or 12-inch sandwiches with your choice of bread, meat, cheese, toppings, extra portions, sauces and sides. Choose whether to have each sandwich toasted.
- Add drinks and chips, with or without a sandwich.
- View items in the order they were added, along with their prices and the order total.
- Review, confirm or cancel an order at checkout.
- Save confirmed orders as itemized text receipts.
  How to run
  You'll need Java 17 (or a compatible newer JDK) and Maven.
  git clone https://github.com/user-jn/SubStation.git
  cd SubStation
  mvn compile
  java -cp target/classes com.substation.Main
  You can also open the project in IntelliJ IDEA, select JDK 17 and run src/main/java/com/substation/Main.java.
  Using SubStation
  Start a new order at Central Station. Platform 01 is the main ordering menu, with the Sandwich Workshop, Refreshment Car and Snack Car. The Ticket Gate is where you review and check out. Green signals indicate success, yellow messages are station notices and red signals indicate errors.

Each sandwich is customized separately. You can order just a drink or chips, but checkout requires at least one item. Confirmed orders are saved in receipts/ using the filename format yyyyMMdd-HHmmss.txt. Canceled orders don't create receipts.
How I built it
I used enums for bread, sandwich sizes, drink sizes and topping categories so that the available choices and size-based prices are defined in one place. Sandwich, Drink and Chips extend Product, which implements PricedItem. This lets me store different products in one list without losing their individual pricing behavior.

Main handles input and navigation, MenuCatalog holds ingredient and product selections, SubStationTheme handles the console appearance and ReceiptWriter saves orders using BufferedWriter.

## A piece of code I like

One of my favorite parts of the project is the topping price calculation in `Topping.java`.

```java
public double getPrice(SandwichSize size) {

    return switch (type) {

        case MEAT -> size.getMeatPrice()
                + (extraQuantity * size.getExtraMeatPrice());

        case CHEESE -> size.getCheesePrice()
                + (extraQuantity * size.getExtraCheesePrice());

        case REGULAR, SAUCE, SIDE -> 0.00;
    };
}
```

I like how this method connects two different enums to solve a pricing problem without having to hardcode prices throughout the application. The topping determines its category, while the sandwich size provides the pricing information.

If I ever need to change the price of meat or cheese, I can make that change in `SandwichSize.java` without rewriting the calculation itself. It was a good example of how organizing code properly can make a program easier to maintain.

Using SubStation
Start a new order at Central Station. Platform 01 is the main ordering menu, where you can visit the Sandwich Workshop, Refreshment Car or Snack Car. Once you're done, head to the Ticket Gate to review and confirm your order.

Each sandwich is customized separately. A customer can order just a drink or chips, but an empty order cannot be checked out. Confirmed orders are saved in the receipts/ folder using the filename format yyyyMMdd-HHmmss.txt. Canceled orders do not generate a receipt.
How I built it
I used enums for bread, sandwich sizes, drink sizes and topping categories to keep the available choices and size-based prices in one place.

Sandwich, Drink and Chips extend Product, which implements the PricedItem interface. This allows me to keep different products in one List<PricedItem> while each product handles its own pricing. Each sandwich has its own list of toppings.

I used Streams to calculate order totals and filter toppings by category. Main handles customer input, MenuCatalog holds the available selections, SubStationTheme handles the console appearance, and ReceiptWriter saves orders using BufferedWriter.
UML class diagram

[View the full-size diagram](SubStation-UML-v6.png)
Tools
Java 17, Maven, IntelliJ IDEA, Git and GitHub.

## Bonus Feature — Express Line

SubStation includes two customizable signature sandwiches:

- **BLT Express** — 8-inch white bread, bacon, cheddar, lettuce, tomato, ranch, and toasted.
- **Philly Limited** — 8-inch white bread, steak, American cheese, peppers, mayo, and toasted.

Both sandwiches start at $10.50. Customers can add or remove toppings, modify extra portions, and change their toasted preference. Prices are dynamically recalculated based on customization.

The signature sandwiches demonstrate inheritance by extending the existing `Sandwich` class and reusing its pricing and customization logic.
