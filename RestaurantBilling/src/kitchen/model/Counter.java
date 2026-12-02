package kitchen.model;
public abstract class Counter implements Runnable {
    protected String name;
    protected String[] items;
    protected DaySales sales;
    private int bills = 0;
    private int rejected = 0;
    private int amount = 0;
    public Counter(String name, String[] items, DaySales sales) {
        this.name = name;
        this.items = items;
        this.sales = sales;
    }
    public abstract int extraCharge();
    public void run() {
        for (String item : items) {
            try {
                int price = Menu.price(item) + extraCharge();
                Thread.sleep(50);
                int billNo = sales.issueBill(price);
                bills++;
                amount = amount + price;
                System.out.println(
                String.format("B%02d", billNo) + " " +
                name + " " + item + " Rs. " + price
                );
             }
             catch (ItemUnavailableException e) {
                rejected++;
                System.out.println(name + " rejected: " + e.getMessage());
            }
            catch (InterruptedException e) {
                System.out.println(e.getMessage());
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
    public String getName() {
        return name;
    }
    public int getBills() {
        return bills;
    }
    public int getRejected() {
        return rejected;
    }
    public int getAmount() {
        return amount;
    }
}