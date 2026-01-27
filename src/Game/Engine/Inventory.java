package Game.Engine;

import java.util.HashMap;
import java.util.Map;

public class Inventory {

    private Map<ItemType, ItemStack> items = new HashMap<>();

    public void add(ItemStack stack) {
        items.merge(
                stack.getType(),
                stack,
                (oldStack, newStack) -> {
                    oldStack.add(newStack.getAmount());
                    return oldStack;
                }
        );
    }

    public int getCount(ItemType type) {
        return items.getOrDefault(type, new ItemStack(type, 0)).getAmount();
    }

    public Map<ItemType, ItemStack> getItems() {
        return items;
    }
}
