package com.blocktech.client;

/** Immutable, bounded state for one maintainable device component. */
public record MaintenancePartState(int condition, int level) {
    public MaintenancePartState {
        condition = Math.max(0, Math.min(100, condition));
        level = Math.max(0, Math.min(5, level));
    }

    public static MaintenancePartState pristine() {
        return new MaintenancePartState(100, 0);
    }

    public boolean needsRepair() {
        return condition < 100;
    }

    public boolean canUpgrade() {
        return level < 5 && condition > 0;
    }

    public MaintenancePartState wear(int amount) {
        return new MaintenancePartState(condition - Math.max(0, amount), level);
    }

    public MaintenancePartState repair() {
        return new MaintenancePartState(100, level);
    }

    public MaintenancePartState upgrade() {
        return canUpgrade() ? new MaintenancePartState(condition, level + 1) : this;
    }
}
