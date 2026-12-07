package sdams.model;

public class Equipment {

    private final String equipmentId;
    private final String name;
    private final String category;
    private final int quantity;
    private final String condition;
    private final String location;

    public Equipment(String equipmentId, String name, String category,
                     int quantity, String condition, String location) {
        this.equipmentId = equipmentId;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.condition = condition;
        this.location = location;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCondition() {
        return condition;
    }

    public String getLocation() {
        return location;
    }

    public String toFileLine() {
        return String.join("|", equipmentId, name, category,
                String.valueOf(quantity), condition, location);
    }
}