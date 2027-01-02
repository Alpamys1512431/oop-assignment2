//composition
public class Battery {
    private final int capacityMAh;
    private int level;

    public Battery(int capacityMAh) {
        if (capacityMAh <= 0) {
            throw new IllegalArgumentException("capacityMAh must be positive");
        }
        this.capacityMAh = capacityMAh;
        this.level = 100;
    }

    public int getLevel() {
        return level;
    }

    public String describe(){
        return capacityMAh + " mAh, " + level + "%";
    }

    public void checkPercent(int percent){
        if(percent <= 0 || percent > 100){
            throw new IllegalArgumentException("percent must be between 1 and 100");
        }
    }
    public boolean drain(int percent){
        checkPercent(percent);
        if (percent > level) {
            return false;
        }
        level -= percent;
        return true;
    }

    public void charge(int percent){
        checkPercent(percent);
        level += percent;
        if(level > 100){
            level = 100;
        }
    }
}
