package Game.Engine;

public class ItemStack {

    private ItemType type;
    private int amount;

    public ItemStack(ItemType type, int amount) {
        this.type = type;
        this.amount = amount;
    }

    public ItemType getType() { return type; }
    public int getAmount() { return amount; }

    public void add(int amt) {
        amount += amt;
    }
}
