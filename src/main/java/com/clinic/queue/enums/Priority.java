package com.clinic.queue.enums;

public enum Priority {
    EMERGENCY(1),
    SENIOR_OR_DISABLED(2),
    NORMAL(3);

    private final int rank;

    Priority(int rank) {
        this.rank = rank;
    }

    public int getRank() {
        return rank;
    }
}